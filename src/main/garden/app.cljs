(ns garden.app
  (:require [reagent.dom :as rdom]
            [re-frame.core :as rf]
            ;; Events
            [garden.events.core]
            [garden.events.benchmark]
            [garden.events.practice]
            [garden.events.reading]
            [garden.events.listening]
            [garden.events.writing]
            [garden.events.speaking]
            [garden.events.gamification]
            [garden.events.journal]
            ;; Subscriptions
            [garden.subs.core]
            [garden.subs.benchmark]
            [garden.subs.practice]
            [garden.subs.journal]
            ;; Effects
            [garden.fx.storage]
            [garden.fx.speech]
            [garden.fx.audio]
            [garden.fx.timer]
            ;; Views
            [garden.views.shell :as shell]
            [garden.routes :as routes]))

(defn mount-root []
  (rf/clear-subscription-cache!)
  (let [root-el (.getElementById js/document "app")]
    (rdom/unmount-component-at-node root-el)
    (rdom/render [shell/app-shell] root-el)))

(defn register-service-worker []
  (when (exists? js/navigator.serviceWorker)
    (-> js/navigator
        .-serviceWorker
        (.register "/sw.js")
        (.then #(js/console.log "Service worker registered"))
        (.catch #(js/console.warn "Service worker registration failed:" %)))))

(defn ^:export init []
  (rf/dispatch-sync [:app/initialize])
  (routes/init-routing!)
  (mount-root)
  (register-service-worker)
  ;; Check streak and wilting on app open
  (rf/dispatch [:gamification/check-streak])
  (rf/dispatch [:gamification/recalculate-wilting])
  (rf/dispatch [:gamification/update-garden-health]))
