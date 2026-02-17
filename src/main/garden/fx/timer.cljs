(ns garden.fx.timer
  (:require [re-frame.core :as rf]))

(defonce ^:private active-timers (atom {}))

(rf/reg-fx
 :timer/start
 (fn [{:keys [id interval-ms dispatch-event]}]
   ;; Clear existing timer with same id
   (when-let [existing (get @active-timers id)]
     (js/clearInterval existing))
   (let [timer-id (js/setInterval
                   #(rf/dispatch dispatch-event)
                   interval-ms)]
     (swap! active-timers assoc id timer-id))))

(rf/reg-fx
 :timer/stop
 (fn [{:keys [id]}]
   (when-let [timer-id (get @active-timers id)]
     (js/clearInterval timer-id)
     (swap! active-timers dissoc id))))

(rf/reg-fx
 :timer/stop-all
 (fn [_]
   (doseq [[_ timer-id] @active-timers]
     (js/clearInterval timer-id))
   (reset! active-timers {})))
