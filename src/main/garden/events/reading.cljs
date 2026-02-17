(ns garden.events.reading
  (:require [re-frame.core :as rf]
            [garden.util.content :as content-util]
            [garden.content.reading :as reading-content]))

(rf/reg-event-fx
 :reading/start-practice
 (fn [{:keys [db]} _]
   (let [all-passages reading-content/passages
         seen (:content-seen db)
         selected (content-util/select-exercises all-passages seen :intermediate 3)
         ;; If not enough at intermediate, grab from any difficulty
         selected (if (empty? selected)
                    (content-util/pick-random 3 all-passages)
                    selected)
         questions (content-util/flatten-questions selected :passage)]
     {:dispatch [:practice/start-session {:skill :reading
                                          :questions questions
                                          :time-limit-ms nil}]})))
