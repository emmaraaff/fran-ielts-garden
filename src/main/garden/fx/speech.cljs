(ns garden.fx.speech
  (:require [re-frame.core :as rf]))

(defonce ^:private cached-voices (atom nil))

(defn speech-synthesis-available? []
  (exists? js/window.speechSynthesis))

(defn speech-recognition-available? []
  (or (exists? js/window.SpeechRecognition)
      (exists? js/window.webkitSpeechRecognition)))

;; Pre-load voices when they become available
(when (speech-synthesis-available?)
  (let [synth js/window.speechSynthesis
        load-voices #(reset! cached-voices (vec (.getVoices synth)))]
    (load-voices)
    (when (.-onvoiceschanged synth)
      (set! (.-onvoiceschanged synth) load-voices))))

(defn speak!
  "Use SpeechSynthesis to speak text. Options: rate (0.5-2), pitch (0-2), voice-lang."
  [{:keys [text rate pitch voice-lang on-end on-error]
    :or {rate 1.0 pitch 1.0 voice-lang "en-US"}}]
  (when (speech-synthesis-available?)
    (let [synth js/window.speechSynthesis
          utterance (js/SpeechSynthesisUtterance. text)
          ;; Use cached voices, falling back to direct call
          lang-prefix (subs voice-lang 0 2)
          voices (or (seq @cached-voices) (.getVoices synth))
          matching-voice (first (filter #(and (.-lang %)
                                              (.startsWith (.-lang %) lang-prefix))
                                        voices))]
      (when matching-voice
        (set! (.-voice utterance) matching-voice))
      (set! (.-rate utterance) rate)
      (set! (.-pitch utterance) pitch)
      (set! (.-lang utterance) voice-lang)
      (when on-end
        (set! (.-onend utterance) on-end))
      (when on-error
        (set! (.-onerror utterance) on-error))
      (.cancel synth)
      (.speak synth utterance))))

(defn stop-speaking! []
  (when (speech-synthesis-available?)
    (.cancel js/window.speechSynthesis)))

;; Re-frame effect handlers
(rf/reg-fx
 :speech/speak
 (fn [{:keys [text rate on-end] :as opts}]
   (speak! opts)))

(rf/reg-fx
 :speech/stop
 (fn [_]
   (stop-speaking!)))
