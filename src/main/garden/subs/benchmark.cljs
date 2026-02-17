(ns garden.subs.benchmark
  (:require [re-frame.core :as rf]
            [garden.content.benchmark :as content]))

(rf/reg-sub
 ::benchmark
 (fn [db _]
   (:benchmark db)))

(rf/reg-sub
 ::benchmark-state
 :<- [::benchmark]
 (fn [benchmark _]
   (:state benchmark)))

(rf/reg-sub
 ::current-section
 :<- [::benchmark]
 (fn [benchmark _]
   (:current-section benchmark)))

(rf/reg-sub
 ::current-question-idx
 :<- [::benchmark]
 (fn [benchmark _]
   (:current-question-idx benchmark)))

(rf/reg-sub
 ::answers
 :<- [::benchmark]
 (fn [benchmark _]
   (:answers benchmark)))

(rf/reg-sub
 ::section-scores
 :<- [::benchmark]
 (fn [benchmark _]
   (:section-scores benchmark)))

(rf/reg-sub
 ::overall-score
 :<- [::benchmark]
 (fn [benchmark _]
   (:overall-score benchmark)))

(rf/reg-sub
 ::writing-draft
 :<- [::benchmark]
 (fn [benchmark _]
   (:writing-draft benchmark "")))

(rf/reg-sub
 ::writing-assessment
 :<- [::benchmark]
 (fn [benchmark _]
   (:writing-assessment benchmark)))

(rf/reg-sub
 ::speaking-assessment
 :<- [::benchmark]
 (fn [benchmark _]
   (:speaking-assessment benchmark)))

(rf/reg-sub
 ::recording-state
 :<- [::benchmark]
 (fn [benchmark _]
   (:recording-state benchmark :idle)))

(rf/reg-sub
 ::recording-url
 :<- [::benchmark]
 (fn [benchmark _]
   (:recording-url benchmark)))

(rf/reg-sub
 ::benchmark-progress
 :<- [::current-section]
 (fn [section _]
   (let [idx (.indexOf content/sections section)]
     (/ (max idx 0) (count content/sections)))))
