(ns garden.dev
  (:require [garden.app :as app]))

;; Dev entry point - app initialization happens via garden.app/init
;; This namespace is for dev-only utilities and debugging

(defn ^:dev/after-load on-reload []
  (app/mount-root))
