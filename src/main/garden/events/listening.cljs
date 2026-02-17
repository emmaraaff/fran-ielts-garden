(ns garden.events.listening
  (:require [re-frame.core :as rf]
            [garden.util.content :as content-util]
            [garden.content.listening :as listening-content]))

;; Speak a transcript using TTS
(rf/reg-event-fx
 :listening/speak-transcript
 (fn [_ [_ text]]
   {:speech/speak {:text text :rate 1.0}}))

;; Speak at a specific rate
(rf/reg-event-fx
 :listening/speak-transcript-at-rate
 (fn [_ [_ text rate]]
   {:speech/speak {:text text :rate rate}}))

;; Stop speaking
(rf/reg-event-fx
 :listening/stop
 (fn [_ _]
   {:speech/stop nil}))

;; Start listening practice
(rf/reg-event-fx
 :listening/start-practice
 (fn [{:keys [db]} _]
   (let [all-exercises listening-content/exercises
         seen (:content-seen db)
         selected (content-util/select-exercises all-exercises seen :intermediate 3)
         selected (if (empty? selected)
                    (content-util/pick-random 3 all-exercises)
                    selected)
         questions (content-util/flatten-questions selected :transcript)]
     {:dispatch [:practice/start-session {:skill :listening
                                          :questions questions
                                          :time-limit-ms nil}]})))
