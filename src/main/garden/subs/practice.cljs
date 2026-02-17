(ns garden.subs.practice
  (:require [re-frame.core :as rf]))

(rf/reg-sub
 ::active-session
 (fn [db _]
   (:active-session db)))

(rf/reg-sub
 ::session-active?
 :<- [::active-session]
 (fn [session _]
   (some? session)))

(rf/reg-sub
 ::current-question
 :<- [::active-session]
 (fn [session _]
   (when session
     (get (:questions session) (:current-idx session)))))

(rf/reg-sub
 ::session-answers
 :<- [::active-session]
 (fn [session _]
   (:answers session {})))

(rf/reg-sub
 ::session-progress
 :<- [::active-session]
 (fn [session _]
   (when session
     {:current (inc (:current-idx session))
      :total (count (:questions session))
      :pct (/ (inc (:current-idx session)) (max 1 (count (:questions session))))})))

(rf/reg-sub
 ::time-remaining
 :<- [::active-session]
 (fn [session _]
   (:time-remaining-ms session)))

(rf/reg-sub
 ::writing-draft
 :<- [::active-session]
 (fn [session _]
   (:writing-draft session "")))

(rf/reg-sub
 ::session-skill
 :<- [::active-session]
 (fn [session _]
   (:skill session)))
