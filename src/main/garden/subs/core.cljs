(ns garden.subs.core
  (:require [re-frame.core :as rf]
            [garden.config :as config]))

(rf/reg-sub
 ::active-panel
 (fn [db _]
   (:active-panel db)))

(rf/reg-sub
 ::user
 (fn [db _]
   (:user db)))

(rf/reg-sub
 ::spanish-hints?
 (fn [db _]
   (get-in db [:user :spanish-hints?])))

(rf/reg-sub
 ::benchmark-completed?
 (fn [db _]
   (get-in db [:user :benchmark-completed?])))

(rf/reg-sub
 ::gamification
 (fn [db _]
   (:gamification db)))

(rf/reg-sub
 ::total-xp
 :<- [::gamification]
 (fn [gamification _]
   (:total-xp gamification)))

(rf/reg-sub
 ::current-level
 :<- [::gamification]
 (fn [gamification _]
   (:level gamification)))

(rf/reg-sub
 ::level-name
 :<- [::current-level]
 (fn [level _]
   (let [level-info (last (filter #(<= (:level %) level) config/level-thresholds))]
     (:name level-info "Seedling"))))

(rf/reg-sub
 ::streak
 :<- [::gamification]
 (fn [gamification _]
   (:streak gamification)))

(rf/reg-sub
 ::streak-count
 :<- [::streak]
 (fn [streak _]
   (:current streak 0)))

(rf/reg-sub
 ::badges
 :<- [::gamification]
 (fn [gamification _]
   (:badges gamification)))

(rf/reg-sub
 ::garden
 (fn [db _]
   (:garden db)))

(rf/reg-sub
 ::plants
 :<- [::garden]
 (fn [garden _]
   (:plants garden)))

(rf/reg-sub
 ::overall-health
 :<- [::garden]
 (fn [garden _]
   (:overall-health garden)))

(rf/reg-sub
 ::skill-profiles
 (fn [db _]
   (:skill-profiles db)))

(rf/reg-sub
 ::onboarding-completed?
 (fn [db _]
   (get-in db [:user :onboarding-completed?])))

(rf/reg-sub
 ::session-history
 (fn [db _]
   (:session-history db)))

(rf/reg-sub
 ::toast
 (fn [db _]
   (get-in db [:ui :toast])))

(rf/reg-sub
 ::modal
 (fn [db _]
   (get-in db [:ui :modal])))
