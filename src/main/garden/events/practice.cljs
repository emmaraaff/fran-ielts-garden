(ns garden.events.practice
  (:require [re-frame.core :as rf]
            [garden.fx.storage :as storage]
            [garden.config :as config]
            [garden.util.scoring :as scoring]
            [garden.util.spanish :as spanish]))

;; Start a practice session
(rf/reg-event-fx
 :practice/start-session
 (fn [{:keys [db]} [_ {:keys [skill questions time-limit-ms]}]]
   {:db (-> db
            (assoc :active-session
                   {:skill skill
                    :questions (vec questions)
                    :current-idx 0
                    :answers {}
                    :started-at (.toISOString (js/Date.))
                    :time-limit-ms time-limit-ms
                    :time-remaining-ms time-limit-ms
                    :paused? false
                    :writing-draft ""
                    :recording-url nil
                    :recording-state :idle}))
    :timer/start (when time-limit-ms
                   {:id :practice-timer
                    :interval-ms 1000
                    :dispatch-event [:practice/tick]})}))

;; Timer tick
(rf/reg-event-fx
 :practice/tick
 (fn [{:keys [db]} _]
   (let [remaining (get-in db [:active-session :time-remaining-ms] 0)
         new-remaining (- remaining 1000)]
     (if (pos? new-remaining)
       {:db (assoc-in db [:active-session :time-remaining-ms] new-remaining)}
       {:db (assoc-in db [:active-session :time-remaining-ms] 0)
        :dispatch [:practice/complete-session]
        :timer/stop {:id :practice-timer}}))))

;; Answer a question
(rf/reg-event-db
 :practice/answer
 [storage/persist-interceptor]
 (fn [db [_ question-id answer]]
   (assoc-in db [:active-session :answers question-id] answer)))

;; Next question
(rf/reg-event-db
 :practice/next-question
 (fn [db _]
   (update-in db [:active-session :current-idx] inc)))

;; Previous question
(rf/reg-event-db
 :practice/prev-question
 (fn [db _]
   (update-in db [:active-session :current-idx]
              (fn [idx] (max 0 (dec idx))))))

;; Update writing draft in session
(rf/reg-event-db
 :practice/update-draft
 (fn [db [_ text]]
   (assoc-in db [:active-session :writing-draft] text)))

;; Complete session - calculate score and award XP
(rf/reg-event-fx
 :practice/complete-session
 (fn [{:keys [db]} _]
   (let [session (:active-session db)
         skill (:skill session)
         questions (:questions session)
         answers (:answers session)
         ;; Calculate score
         total (count questions)
         correct (count (filter (fn [q]
                                  (= (get answers (:id q)) (:correct q)))
                                questions))
         pct (if (pos? total) (* 100 (/ correct total)) 0)
         ;; Estimate IELTS band from this session
         estimated-band (scoring/raw-to-band correct total)
         ;; For writing/speaking, questions don't have :correct - just award participation XP
         scored? (contains? #{:reading :listening} skill)
         ;; Calculate XP
         base-xp (if scored?
                    (* correct (:question-correct config/xp-awards))
                    (* total (:question-correct config/xp-awards)))
         attempt-xp (if scored?
                      (* (- total correct) (:question-attempted config/xp-awards))
                      0)
         session-xp (:session-completed config/xp-awards)
         perfect-bonus (if (and scored? (= correct total)) (:perfect-session config/xp-awards) 0)
         total-xp (+ base-xp attempt-xp session-xp perfect-bonus)
         today (.toISOString (js/Date.))
         ;; Build modal description
         skill-label (get-in config/skills [skill :label] "Skill")
         ;; Add a quick Spanish tip after sessions
         tip (case skill
               :writing (let [g (spanish/random-grammar-tip)]
                          (str "\n\n\uD83D\uDCA1 Tip: " (:english-correct g)))
               :speaking (let [p (spanish/random-pronunciation-tip)]
                           (str "\n\n\uD83D\uDD0A Practice: " (:phoneme p) " " (:sounds-like p)))
               (let [ff (rand-nth spanish/false-friends)]
                 (str "\n\n\u26A0\uFE0F " (:english ff) " \u2260 " (:spanish-looks-like ff))))
         modal-desc (if scored?
                      (str correct "/" total " correct"
                           "\nEstimated " skill-label " Band: " estimated-band
                           "\n+" total-xp " XP earned"
                           (when (>= estimated-band 7.0) "\n\uD83C\uDF1F On track for your Band 8 goal!")
                           tip)
                      (str "Practice complete!"
                           "\n+" total-xp " XP earned"
                           "\nKeep practising to grow your " skill-label " plant!"
                           tip))]
     {:db (-> db
              (assoc :active-session nil)
              ;; Award XP
              (update-in [:gamification :total-xp] + total-xp)
              (update-in [:skill-profiles skill :total-xp] + total-xp)
              (update-in [:skill-profiles skill :sessions-completed] inc)
              (assoc-in [:skill-profiles skill :last-practiced] today)
              ;; Store estimated band for this skill
              (assoc-in [:skill-profiles skill :last-band] (when scored? estimated-band))
              ;; Add to session history
              (update :session-history conj
                      {:skill skill
                       :date today
                       :correct correct
                       :total total
                       :band (when scored? estimated-band)
                       :xp-earned total-xp})
              ;; Track perfect sessions for badge
              (assoc-in [:gamification :had-perfect-session?]
                        (or (get-in db [:gamification :had-perfect-session?])
                            (and scored? (= correct total))))
              ;; Mark content as seen
              (update :content-seen into (map :id questions)))
      :timer/stop {:id :practice-timer}
      :dispatch-n [[:gamification/check-plant-growth skill]
                   [:gamification/check-streak]
                   [:gamification/check-badges]
                   [:ui/show-modal {:icon (cond
                                           (and scored? (= correct total)) "\uD83C\uDF1F"
                                           (and scored? (>= estimated-band 7.0)) "\uD83C\uDF89"
                                           :else "\uD83C\uDF3F")
                                    :title (cond
                                             (and scored? (= correct total)) "Perfect!"
                                             (and scored? (>= estimated-band 7.0)) (str "Band " estimated-band "!")
                                             scored? (str "Band " estimated-band)
                                             :else "Session Complete!")
                                    :description modal-desc}]]})))

;; Abandon session
(rf/reg-event-fx
 :practice/abandon
 (fn [{:keys [db]} _]
   {:db (assoc db :active-session nil)
    :timer/stop {:id :practice-timer}}))
