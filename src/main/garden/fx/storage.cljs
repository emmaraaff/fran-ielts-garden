(ns garden.fx.storage
  (:require [re-frame.core :as rf]
            [cljs.reader :as reader]))

(def storage-key "fran-ielts-garden")

;; Keys from app-db to persist
(def persisted-keys
  [:user :benchmark :skill-profiles :gamification :garden
   :journal :session-history :content-seen])

(defn save-to-storage! [db]
  (try
    (let [data (select-keys db persisted-keys)
          ;; Convert sets to vectors for JSON serialization (nil-safe)
          data (update data :content-seen #(vec (or % [])))
          data (update-in data [:gamification :badges] #(vec (or % [])))]
      (.setItem js/localStorage storage-key (pr-str data)))
    (catch :default e
      (js/console.warn "Failed to save to localStorage:" e))))

(defn load-from-storage []
  (try
    (when-let [raw (.getItem js/localStorage storage-key)]
      (let [data (reader/read-string raw)]
        ;; Convert vectors back to sets
        (-> data
            (update :content-seen set)
            (update-in [:gamification :badges] set))))
    (catch :default e
      (js/console.warn "Failed to load from localStorage:" e)
      nil)))

;; Re-frame interceptor that persists state after every event
(def persist-interceptor
  (rf/after
   (fn [db]
     (save-to-storage! db))))

;; Coeffect handler to inject stored data at init
(rf/reg-cofx
 :local-storage
 (fn [cofx _]
   (assoc cofx :stored-data (load-from-storage))))
