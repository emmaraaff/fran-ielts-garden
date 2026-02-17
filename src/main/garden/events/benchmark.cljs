(ns garden.events.benchmark
  (:require [re-frame.core :as rf]
            [garden.fx.storage :as storage]
            [garden.content.benchmark :as content]
            [garden.util.scoring :as scoring]))

;; Start the benchmark quiz
(rf/reg-event-db
 :benchmark/start
 [storage/persist-interceptor]
 (fn [db _]
   (-> db
       (assoc :active-panel :benchmark)
       (assoc :benchmark {:state :in-progress
                          :current-section :reading
                          :current-question-idx 0
                          :answers {}
                          :section-scores {}
                          :overall-score nil
                          :started-at (.toISOString (js/Date.))
                          :completed-at nil
                          :writing-draft ""
                          :recording-url nil
                          :recording-state :idle
                          :writing-assessment {:task-achievement 5
                                               :coherence 5
                                               :lexical-resource 5
                                               :grammar 5}
                          :speaking-assessment {:fluency 5
                                                :lexical-resource 5
                                                :grammar 5
                                                :pronunciation 5}}))))

;; Answer a multiple-choice or T/F/NG question
(rf/reg-event-db
 :benchmark/answer
 [storage/persist-interceptor]
 (fn [db [_ question-id answer]]
   (assoc-in db [:benchmark :answers question-id] answer)))

;; Move to next question within current section
(rf/reg-event-db
 :benchmark/next-question
 [storage/persist-interceptor]
 (fn [db _]
   (update-in db [:benchmark :current-question-idx] inc)))

;; Move to next section
(rf/reg-event-fx
 :benchmark/next-section
 (fn [{:keys [db]} _]
   (let [current (:current-section (:benchmark db))
         sections content/sections
         current-idx (.indexOf sections current)
         next-idx (inc current-idx)]
     (if (< next-idx (count sections))
       {:db (-> db
                (assoc-in [:benchmark :current-section] (nth sections next-idx))
                (assoc-in [:benchmark :current-question-idx] 0))}
       {:dispatch [:benchmark/calculate-results]}))))

;; Update writing draft
(rf/reg-event-db
 :benchmark/update-writing-draft
 (fn [db [_ text]]
   (assoc-in db [:benchmark :writing-draft] text)))

;; Update self-assessment score
(rf/reg-event-db
 :benchmark/update-assessment
 [storage/persist-interceptor]
 (fn [db [_ skill criterion value]]
   (let [key (if (= skill :writing) :writing-assessment :speaking-assessment)]
     (assoc-in db [:benchmark key criterion] value))))

;; Store speaking recording URL
(rf/reg-event-db
 :benchmark/set-recording
 (fn [db [_ url]]
   (-> db
       (assoc-in [:benchmark :recording-url] url)
       (assoc-in [:benchmark :recording-state] :recorded))))

(rf/reg-event-db
 :benchmark/set-recording-state
 (fn [db [_ state]]
   (assoc-in db [:benchmark :recording-state] state)))

;; Calculate final results
(rf/reg-event-db
 :benchmark/calculate-results
 [storage/persist-interceptor]
 (fn [db _]
   (let [answers (get-in db [:benchmark :answers])
         score-section (fn [section]
                         (let [section-content (content/get-section-content section)
                               questions (mapcat :questions section-content)
                               correct (count (filter (fn [q]
                                                        (let [a (get answers (:id q))
                                                              c (:correct q)]
                                                          (= a c)))
                                                      questions))
                               total (count questions)]
                           (scoring/raw-to-band correct total)))
         reading-band (score-section :reading)
         listening-band (score-section :listening)
         writing-band (scoring/self-assessment-to-band (get-in db [:benchmark :writing-assessment]))
         speaking-band (scoring/self-assessment-to-band (get-in db [:benchmark :speaking-assessment]))
         section-scores {:reading reading-band
                         :listening listening-band
                         :writing writing-band
                         :speaking speaking-band}
         overall (scoring/calculate-overall-band section-scores)]
     (-> db
         (assoc-in [:benchmark :state] :completed)
         (assoc-in [:benchmark :section-scores] section-scores)
         (assoc-in [:benchmark :overall-score] overall)
         (assoc-in [:benchmark :completed-at] (.toISOString (js/Date.)))
         (assoc-in [:user :benchmark-completed?] true)
         (assoc-in [:skill-profiles :reading :estimated-band] reading-band)
         (assoc-in [:skill-profiles :listening :estimated-band] listening-band)
         (assoc-in [:skill-profiles :writing :estimated-band] writing-band)
         (assoc-in [:skill-profiles :speaking :estimated-band] speaking-band)
         (assoc-in [:garden :plants :reading :stage] (scoring/band-to-growth-stage reading-band))
         (assoc-in [:garden :plants :listening :stage] (scoring/band-to-growth-stage listening-band))
         (assoc-in [:garden :plants :writing :stage] (scoring/band-to-growth-stage writing-band))
         (assoc-in [:garden :plants :speaking :stage] (scoring/band-to-growth-stage speaking-band))
         (assoc-in [:skill-profiles :reading :total-xp] (scoring/xp-for-stage (scoring/band-to-growth-stage reading-band)))
         (assoc-in [:skill-profiles :listening :total-xp] (scoring/xp-for-stage (scoring/band-to-growth-stage listening-band)))
         (assoc-in [:skill-profiles :writing :total-xp] (scoring/xp-for-stage (scoring/band-to-growth-stage writing-band)))
         (assoc-in [:skill-profiles :speaking :total-xp] (scoring/xp-for-stage (scoring/band-to-growth-stage speaking-band)))))))

;; Reset benchmark so it can be retaken
(rf/reg-event-db
 :benchmark/reset
 [storage/persist-interceptor]
 (fn [db _]
   (-> db
       (assoc-in [:user :benchmark-completed?] false)
       (assoc :benchmark {:state :not-started
                          :current-section nil
                          :current-question-idx 0
                          :answers {}
                          :section-scores {}
                          :overall-score nil
                          :started-at nil
                          :completed-at nil}))))

;; Skip benchmark - set defaults for B1-B2
(rf/reg-event-db
 :benchmark/skip-for-now
 [storage/persist-interceptor]
 (fn [db _]
   (let [default-band 5.5]
     (-> db
         (assoc-in [:user :benchmark-completed?] true)
         (assoc-in [:benchmark :state] :skipped)
         (assoc-in [:skill-profiles :reading :estimated-band] default-band)
         (assoc-in [:skill-profiles :listening :estimated-band] default-band)
         (assoc-in [:skill-profiles :writing :estimated-band] default-band)
         (assoc-in [:skill-profiles :speaking :estimated-band] default-band)
         (assoc-in [:garden :plants :reading :stage] :sprout)
         (assoc-in [:garden :plants :listening :stage] :sprout)
         (assoc-in [:garden :plants :writing :stage] :sprout)
         (assoc-in [:garden :plants :speaking :stage] :sprout)))))
