(ns garden.events.core
  (:require [re-frame.core :as rf]
            [garden.db :as db]
            [garden.fx.storage :as storage]))

;; Deep merge: preserves nested defaults when stored-data has partial maps
(defn- deep-merge [a b]
  (reduce-kv
   (fn [m k v]
     (if (and (map? v) (map? (get m k)))
       (assoc m k (deep-merge (get m k) v))
       (assoc m k v)))
   a b))

;; Initialize app - deep-merge persisted state into default-db
(rf/reg-event-fx
 :app/initialize
 [(rf/inject-cofx :local-storage)]
 (fn [{:keys [stored-data]} _]
   (let [db (if stored-data
              (deep-merge db/default-db stored-data)
              (assoc db/default-db
                     :user (assoc (:user db/default-db)
                                  :created-at (.toISOString (js/Date.)))))]
     {:db db})))

;; Navigate to a panel (no persistence needed - active-panel is UI state)
(rf/reg-event-db
 :navigate
 (fn [db [_ panel]]
   (assoc db :active-panel panel)))

;; Toggle Spanish hints
(rf/reg-event-db
 :toggle-spanish-hints
 [storage/persist-interceptor]
 (fn [db _]
   (update-in db [:user :spanish-hints?] not)))

;; Show toast notification
(rf/reg-event-db
 :ui/show-toast
 (fn [db [_ message type]]
   (assoc-in db [:ui :toast] {:message message :type (or type :info)})))

;; Clear toast
(rf/reg-event-db
 :ui/clear-toast
 (fn [db _]
   (assoc-in db [:ui :toast] nil)))

;; Show modal
(rf/reg-event-db
 :ui/show-modal
 (fn [db [_ modal-data]]
   (assoc-in db [:ui :modal] modal-data)))

;; Close modal
(rf/reg-event-db
 :ui/close-modal
 (fn [db _]
   (assoc-in db [:ui :modal] nil)))

;; Complete onboarding
(rf/reg-event-db
 :app/complete-onboarding
 [storage/persist-interceptor]
 (fn [db _]
   (assoc-in db [:user :onboarding-completed?] true)))

;; Reset all progress
(rf/reg-event-fx
 :app/reset-all-data
 (fn [_ _]
   (.removeItem js/localStorage "fran-ielts-garden")
   {:db (assoc db/default-db
               :user (assoc (:user db/default-db)
                            :created-at (.toISOString (js/Date.))))}))
