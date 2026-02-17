(ns garden.subs.journal
  (:require [re-frame.core :as rf]))

(rf/reg-sub
 ::journal
 (fn [db _]
   (:journal db)))

(rf/reg-sub
 ::entries
 :<- [::journal]
 (fn [journal _]
   (reverse (sort-by :created-at (:entries journal)))))

(rf/reg-sub
 ::wonder-wall
 :<- [::journal]
 (fn [journal _]
   (reverse (sort-by :created-at (:wonder-wall journal)))))

(rf/reg-sub
 ::entry-count
 :<- [::journal]
 (fn [journal _]
   (count (:entries journal))))

(rf/reg-sub
 ::wonder-count
 :<- [::journal]
 (fn [journal _]
   (count (:wonder-wall journal))))

(rf/reg-sub
 ::journal-draft
 (fn [db _]
   (get-in db [:ui :journal-draft])))
