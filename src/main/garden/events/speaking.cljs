(ns garden.events.speaking
  (:require [re-frame.core :as rf]
            [garden.util.content :as content-util]
            [garden.content.speaking :as speaking-content]))

;; Start recording (works for both benchmark and practice)
(rf/reg-event-fx
 :speaking/start-recording
 (fn [_ _]
   {:audio/start-recording {:on-complete [:speaking/recording-complete]
                            :on-error [:speaking/recording-error]}}))

;; Stop recording
(rf/reg-event-fx
 :speaking/stop-recording
 (fn [_ _]
   {:audio/stop-recording nil}))

;; Recording complete - store URL
(rf/reg-event-db
 :speaking/recording-complete
 (fn [db [_ url]]
   (if (:active-session db)
     (-> db
         (assoc-in [:active-session :recording-url] url)
         (assoc-in [:active-session :recording-state] :recorded))
     ;; Benchmark mode
     (-> db
         (assoc-in [:benchmark :recording-url] url)
         (assoc-in [:benchmark :recording-state] :recorded)))))

;; Play back recording
(rf/reg-event-fx
 :speaking/play-recording
 (fn [_ [_ url]]
   {:audio/play {:url url}}))

;; Update recording state in practice session
(rf/reg-event-db
 :practice/update-recording-state
 (fn [db [_ state]]
   (if (:active-session db)
     (assoc-in db [:active-session :recording-state] state)
     (assoc-in db [:benchmark :recording-state] state))))

;; Recording error
(rf/reg-event-fx
 :speaking/recording-error
 (fn [{:keys [db]} [_ error]]
   {:db (if (:active-session db)
          (assoc-in db [:active-session :recording-state] :idle)
          (assoc-in db [:benchmark :recording-state] :idle))
    :dispatch [:ui/show-toast (str "Microphone: " error) :info]}))

;; Start speaking practice
(rf/reg-event-fx
 :speaking/start-practice
 (fn [{:keys [db]} _]
   (let [all-topics speaking-content/topics
         seen (:content-seen db)
         selected (content-util/select-exercises all-topics seen :intermediate 2)
         selected (if (empty? selected)
                    (content-util/pick-random 2 all-topics)
                    selected)]
     {:dispatch [:practice/start-session {:skill :speaking
                                          :questions (vec selected)
                                          :time-limit-ms nil}]})))
