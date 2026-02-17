(ns garden.events.journal
  (:require [re-frame.core :as rf]
            [garden.fx.storage :as storage]
            [garden.config :as config]))

;; Add a journal reflection entry
(rf/reg-event-db
 :journal/add-entry
 [storage/persist-interceptor]
 (fn [db [_ entry]]
   (let [now (.toISOString (js/Date.))
         new-entry (assoc entry :id (str "j-" (.getTime (js/Date.)) "-" (rand-int 10000))
                                :created-at now)]
     (-> db
         (update-in [:journal :entries] conj new-entry)
         (update-in [:gamification :total-xp] + (:journal-entry config/xp-awards))))))

;; Add a wonder wall discovery
(rf/reg-event-db
 :journal/add-wonder
 [storage/persist-interceptor]
 (fn [db [_ wonder]]
   (let [now (.toISOString (js/Date.))
         new-wonder (assoc wonder :id (str "w-" (.getTime (js/Date.)) "-" (rand-int 10000))
                                  :created-at now)]
     (-> db
         (update-in [:journal :wonder-wall] conj new-wonder)
         (update-in [:gamification :total-xp] + (:wonder-wall-entry config/xp-awards))))))

;; Delete a journal entry
(rf/reg-event-db
 :journal/delete-entry
 [storage/persist-interceptor]
 (fn [db [_ entry-id]]
   (update-in db [:journal :entries]
              (fn [entries] (vec (remove #(= (:id %) entry-id) entries))))))

;; Delete a wonder wall entry
(rf/reg-event-db
 :journal/delete-wonder
 [storage/persist-interceptor]
 (fn [db [_ wonder-id]]
   (update-in db [:journal :wonder-wall]
              (fn [wonders] (vec (remove #(= (:id %) wonder-id) wonders))))))

;; Update draft text for journal form
(rf/reg-event-db
 :journal/update-draft
 (fn [db [_ field value]]
   (assoc-in db [:ui :journal-draft field] value)))

;; Clear draft
(rf/reg-event-db
 :journal/clear-draft
 (fn [db _]
   (assoc-in db [:ui :journal-draft] nil)))
