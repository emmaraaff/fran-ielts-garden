(ns garden.views.speaking
  (:require [re-frame.core :as rf]
            [garden.subs.practice :as psubs]
            [garden.routes :as routes]))

(defn speaking-practice-view []
  (let [session @(rf/subscribe [::psubs/active-session])
        current-q @(rf/subscribe [::psubs/current-question])
        progress @(rf/subscribe [::psubs/session-progress])]
    (if session
      [:div
       [:div.practice-header
        [:span.practice-header__count
         (str "Topic " (:current progress) " of " (:total progress))]
        [:button.btn.btn--secondary
         {:on-click #(rf/dispatch [:practice/abandon])
          :style {:font-size "0.8rem" :padding "4px 12px" :min-height "32px"}}
         "Exit"]]
       [:div.progress-bar.mb-md
        [:div.progress-bar__fill {:style {:width (str (* 100 (:pct progress)) "%")}}]]
       (when current-q
         [:div
          ;; Part 1: Introduction questions
          (when (:part-1 current-q)
            [:div.question-card.mb-md
             [:span.question-card__section.question-card__section--speaking "Part 1"]
             [:h4.mt-sm "Introduction Questions"]
             [:p.text-muted.mb-md {:style {:font-size "0.8rem"}}
              "Answer each question in 2-3 sentences."]
             [:ul {:style {:list-style "none" :padding 0}}
              (for [[idx q] (map-indexed vector (:part-1 current-q))]
                ^{:key idx}
                [:li {:style {:padding "12px" :background (if (even? idx) "#f4e9d1" "#fff")
                              :border-radius "8px" :margin-bottom "8px"
                              :font-size "1rem" :line-height "1.6"}}
                 (:question q)])]])
          ;; Part 2: Cue card
          (when (:part-2 current-q)
            [:div.question-card.mb-md
             [:span.question-card__section.question-card__section--speaking "Part 2"]
             [:h4.mt-sm "Individual Long Turn"]
             [:p.text-muted.mb-md {:style {:font-size "0.8rem"}}
              "Prepare for 1 minute, then speak for 1-2 minutes."]
             [:div {:style {:background "#f4e9d1" :padding "16px" :border-radius "12px"
                            :white-space "pre-line" :line-height "1.8"}}
              (:cue-card (:part-2 current-q))]])
          ;; Part 3: Discussion
          (when (:part-3 current-q)
            [:div.question-card.mb-md
             [:span.question-card__section.question-card__section--speaking "Part 3"]
             [:h4.mt-sm "Discussion"]
             [:p.text-muted.mb-md {:style {:font-size "0.8rem"}}
              "Give detailed answers exploring different perspectives."]
             [:ul {:style {:list-style "none" :padding 0}}
              (for [[idx q] (map-indexed vector (:part-3 current-q))]
                ^{:key idx}
                [:li {:style {:padding "12px" :background (if (even? idx) "#f8f4ff" "#fff")
                              :border-radius "8px" :margin-bottom "8px"
                              :font-size "1rem" :line-height "1.6"}}
                 (:question q)])]])
          ;; Recording controls
          [:div {:style {:text-align "center" :margin-top "24px"}}
           [:p.text-muted.mb-md "Practice speaking aloud - record yourself to hear it back!"]
           (let [rec-state (get session :recording-state :idle)
                 rec-url (get session :recording-url)]
             [:div
              (case rec-state
                :idle
                [:button.record-btn
                 {:on-click #(do (rf/dispatch [:practice/update-recording-state :recording])
                                 (rf/dispatch [:speaking/start-recording]))}
                 [:div.record-btn__icon]]
                :recording
                [:button.record-btn.record-btn--recording
                 {:on-click #(do (rf/dispatch [:practice/update-recording-state :stopping])
                                 (rf/dispatch [:speaking/stop-recording]))}
                 [:div.record-btn__icon]]
                :recorded
                [:div
                 [:p {:style {:color "#4a7c59" :font-weight "600"}} "Recorded!"]
                 (when rec-url
                   [:button.btn.btn--secondary.mt-sm
                    {:on-click #(rf/dispatch [:speaking/play-recording rec-url])}
                    "\u25B6 Play back"])]
                [:p.text-muted "Processing..."])
              [:p.text-muted.mt-sm {:style {:font-size "0.75rem"}}
               (case rec-state :idle "Tap to record" :recording "Tap to stop" "")]])]
          ;; Model answer (collapsible, shown after recording)
          (when (:model-answer-outline current-q)
            [:details.mt-lg
             [:summary {:style {:cursor "pointer" :color "#9b72b0" :font-weight "600"}}
              "Show model answer outline"]
             [:div {:style {:padding "12px" :background "#f8f4ff" :border-radius "8px"
                            :margin-top "8px" :white-space "pre-line" :line-height "1.6"
                            :font-size "0.9rem"}}
              (:model-answer-outline current-q)]])
          ;; Pronunciation tips
          (when-let [pron (:pronunciation-focus current-q)]
            [:details.mt-md
             [:summary {:style {:cursor "pointer" :color "#9b72b0" :font-weight "600"}}
              "Pronunciation tips for Spanish speakers"]
             [:div {:style {:padding "12px" :background "#fff8f0" :border-radius "8px"
                            :margin-top "8px"}}
              (for [{:keys [word phoneme tip]} pron]
                ^{:key word}
                [:div {:style {:margin-bottom "8px" :font-size "0.85rem"}}
                 [:strong word] " " [:span.text-muted phoneme]
                 [:br] tip])]])
          ;; Navigation
          [:div {:style {:display "flex" :justify-content "flex-end" :margin-top "24px"}}
           (if (< (:current progress) (:total progress))
             [:button.btn.btn--primary
              {:on-click #(rf/dispatch [:practice/next-question])}
              "Next Topic"]
             [:button.btn.btn--primary
              {:on-click #(rf/dispatch [:practice/complete-session])}
              "Finish"])]])]
      ;; Start screen
      [:div.benchmark-view
       [:div.benchmark-welcome
        [:div.benchmark-welcome__icon "\uD83C\uDF38"]
        [:h2.benchmark-welcome__title "Speaking Garden"]
        [:p.benchmark-welcome__desc
         "Practice all three parts of the IELTS speaking test. Record yourself and listen back!"]
        [:button.btn.btn--primary.btn--large.mt-lg
         {:on-click #(rf/dispatch [:speaking/start-practice])}
         "Start Practice"]
        [:button.btn.btn--secondary.btn--large.mt-md
         {:on-click #(routes/navigate! :garden)}
         "Back to Garden"]]])))
