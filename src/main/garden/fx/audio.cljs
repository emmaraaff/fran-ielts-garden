(ns garden.fx.audio
  (:require [re-frame.core :as rf]))

(defonce ^:private recorder-state (atom nil))

(defn media-recorder-available? []
  (and (exists? js/navigator.mediaDevices) (exists? js/MediaRecorder)))

(defn start-recording!
  "Start recording audio via MediaRecorder API."
  [on-complete on-error]
  (if (media-recorder-available?)
    (-> (.getUserMedia js/navigator.mediaDevices #js {:audio true})
        (.then (fn [stream]
                 (let [chunks (atom [])
                       recorder (js/MediaRecorder. stream)]
                   (set! (.-ondataavailable recorder)
                         (fn [e]
                           (when (.-data e)
                             (swap! chunks conj (.-data e)))))
                   (set! (.-onstop recorder)
                         (fn [_]
                           ;; Stop all tracks
                           (doseq [track (.getTracks stream)]
                             (.stop track))
                           (let [blob (js/Blob. (clj->js @chunks)
                                                #js {:type "audio/webm"})
                                 url (.createObjectURL js/URL blob)]
                             (when on-complete
                               (on-complete {:blob blob :url url})))))
                   (.start recorder)
                   (reset! recorder-state {:recorder recorder :stream stream}))))
        (.catch (fn [err]
                  (when on-error
                    (on-error (str "Microphone access denied: " (.-message err)))))))
    (when on-error
      (on-error "MediaRecorder not available in this browser"))))

(defn stop-recording! []
  (when-let [{:keys [recorder]} @recorder-state]
    (when (= (.-state recorder) "recording")
      (.stop recorder))
    (reset! recorder-state nil)))

(defn play-audio! [url]
  (let [audio (js/Audio. url)]
    (.play audio)
    audio))

;; Re-frame effect handlers
(rf/reg-fx
 :audio/start-recording
 (fn [{:keys [on-complete on-error]}]
   (start-recording!
    (fn [{:keys [blob url]}]
      (rf/dispatch (conj on-complete url)))
    (fn [err]
      (when on-error
        (rf/dispatch (conj on-error err)))))))

(rf/reg-fx
 :audio/stop-recording
 (fn [_]
   (stop-recording!)))

(rf/reg-fx
 :audio/play
 (fn [{:keys [url]}]
   (play-audio! url)))
