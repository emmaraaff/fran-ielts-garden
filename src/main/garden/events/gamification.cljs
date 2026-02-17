(ns garden.events.gamification
  (:require [re-frame.core :as rf]
            [garden.fx.storage :as storage]
            [garden.config :as config]
            [garden.content.badges :as badges]))

(defn- today-str []
  "Returns today's date as YYYY-MM-DD in local timezone."
  (.toLocaleDateString (js/Date.) "en-CA"))

(defn- calculate-level [total-xp]
  (let [matching (filter #(<= (:min-xp %) total-xp) config/level-thresholds)]
    (:level (last matching) 1)))

(defn- xp-to-stage [xp]
  (let [matching (filter #(<= (:min-xp %) xp) config/growth-stages)]
    (:stage (last matching) :seed)))

;; Check and update plant growth for a skill
(rf/reg-event-db
 :gamification/check-plant-growth
 [storage/persist-interceptor]
 (fn [db [_ skill]]
   (let [skill-xp (get-in db [:skill-profiles skill :total-xp] 0)
         new-stage (xp-to-stage skill-xp)
         total-xp (get-in db [:gamification :total-xp] 0)
         new-level (calculate-level total-xp)]
     (-> db
         (assoc-in [:garden :plants skill :stage] new-stage)
         (assoc-in [:garden :plants skill :health] 1.0)
         (assoc-in [:gamification :level] new-level)))))

;; Check and update streak
(rf/reg-event-db
 :gamification/check-streak
 [storage/persist-interceptor]
 (fn [db _]
   (let [today (today-str)
         last-date (get-in db [:gamification :streak :last-practice-date])
         current (get-in db [:gamification :streak :current] 0)
         longest (get-in db [:gamification :streak :longest] 0)
         new-current (cond
                       (= today last-date) current
                       (nil? last-date) 1
                       :else
                       (let [last-ms (.getTime (js/Date. last-date))
                             today-ms (.getTime (js/Date. today))
                             diff-days (/ (- today-ms last-ms) 86400000)]
                         (if (<= diff-days 1)
                           (inc current)
                           1)))
         new-longest (max longest new-current)]
     (-> db
         (assoc-in [:gamification :streak :current] new-current)
         (assoc-in [:gamification :streak :longest] new-longest)
         (assoc-in [:gamification :streak :last-practice-date] today)))))

;; Recalculate wilting for all plants (called on app open)
(rf/reg-event-db
 :gamification/recalculate-wilting
 [storage/persist-interceptor]
 (fn [db _]
   (let [today-ms (.getTime (js/Date.))
         {:keys [wilt-start-days wilt-rate-per-day min-health]} config/wilting-rules]
     (reduce
      (fn [db skill]
        (let [last-practiced (get-in db [:skill-profiles skill :last-practiced])
              days-since (if last-practiced
                           (/ (- today-ms (.getTime (js/Date. last-practiced))) 86400000)
                           0)
              wilt-days (max 0 (- days-since wilt-start-days))
              health (max min-health (- 1.0 (* wilt-days wilt-rate-per-day)))]
          (assoc-in db [:garden :plants skill :health] health)))
      db
      [:reading :listening :writing :speaking]))))

;; Calculate overall garden health
(rf/reg-event-db
 :gamification/update-garden-health
 [storage/persist-interceptor]
 (fn [db _]
   (let [plants (get-in db [:garden :plants])
         healths (map :health (vals plants))
         avg-health (if (seq healths) (/ (reduce + healths) (count healths)) 1.0)]
     (assoc-in db [:garden :overall-health] avg-health))))

;; Check and award badges (called after session completion)
;; Awards badges silently — newly earned badges are stored and shown on garden dashboard
(rf/reg-event-db
 :gamification/check-badges
 [storage/persist-interceptor]
 (fn [db _]
   (let [new-badges (badges/check-badge-conditions db)]
     (if (seq new-badges)
       (-> db
           (update-in [:gamification :badges] into new-badges)
           (assoc-in [:gamification :newly-earned-badges] new-badges))
       db))))

;; Clear newly-earned-badges flag (called when user dismisses or views them)
(rf/reg-event-db
 :gamification/clear-new-badges
 [storage/persist-interceptor]
 (fn [db _]
   (assoc-in db [:gamification :newly-earned-badges] nil)))
