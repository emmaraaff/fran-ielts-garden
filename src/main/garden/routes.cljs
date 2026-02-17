(ns garden.routes
  (:require [re-frame.core :as rf]))

(def routes
  {"garden"    :garden
   "benchmark" :benchmark
   "reading"   :reading
   "listening" :listening
   "writing"   :writing
   "speaking"  :speaking
   "journal"   :journal
   "settings"  :settings})

(defn- get-hash []
  (let [hash (.-hash js/location)]
    (if (and hash (> (count hash) 2))
      (subs hash 2)  ; remove "#/"
      "garden")))

(defn- on-hash-change []
  (let [route-key (get-hash)
        panel (get routes route-key :garden)]
    (rf/dispatch [:navigate panel])))

(defn init-routing! []
  (.addEventListener js/window "hashchange" on-hash-change)
  (on-hash-change))

(defn navigate! [panel]
  (let [route-name (or (some (fn [[k v]] (when (= v panel) k)) routes)
                       "garden")]
    (set! (.-hash js/location) (str "/" route-name))))
