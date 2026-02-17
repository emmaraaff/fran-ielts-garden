(ns garden.events.writing
  (:require [re-frame.core :as rf]
            [garden.util.content :as content-util]
            [garden.content.writing :as writing-content]))

;; Start writing practice
(rf/reg-event-fx
 :writing/start-practice
 (fn [{:keys [db]} _]
   (let [all-prompts writing-content/prompts
         seen (:content-seen db)
         selected (content-util/select-exercises all-prompts seen :intermediate 1)
         selected (if (empty? selected)
                    (content-util/pick-random 1 all-prompts)
                    selected)
         ;; For writing, the "questions" are the prompts themselves
         questions (vec selected)]
     {:dispatch [:practice/start-session {:skill :writing
                                          :questions questions
                                          :time-limit-ms (* 40 60 1000)}]})))
