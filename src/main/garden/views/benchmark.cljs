(ns garden.views.benchmark
  (:require [re-frame.core :as rf]
            [clojure.string :as str]
            [garden.routes :as routes]
            [garden.subs.benchmark :as bsubs]
            [garden.subs.core :as csubs]
            [garden.content.benchmark :as content]
            [garden.config :as config]))

;; === Shared Components ===

(defn section-badge [section]
  [:span.question-card__section
   {:class (str "question-card__section--" (name section))}
   (name section)])

(defn progress-indicator []
  (let [progress @(rf/subscribe [::bsubs/benchmark-progress])
        section @(rf/subscribe [::bsubs/current-section])]
    [:div
     [:div.progress-bar
      [:div.progress-bar__fill {:style {:width (str (* 100 progress) "%")}}]]
     [:div {:style {:display "flex" :justify-content "space-between"
                    :margin-top "8px" :font-size "0.75rem" :color "#5a5a5a"}}
      (for [s content/sections]
        ^{:key s}
        [:span {:style {:font-weight (if (= s section) "700" "400")
                        :color (if (= s section) (:color (get config/skills s)) "#8a8a7a")}}
         (name s)])]]))

;; === Reading Section ===

(defn reading-question-view [question answers spanish-hints?]
  (let [selected (get answers (:id question))]
    [:div.question-card.slide-enter {:style {:margin-bottom "16px"}}
     [:p.question-card__text (:text question)]
     (case (:type question)
       :multiple-choice
       [:ul.options-list
        (for [[idx opt] (map-indexed vector (:options question))]
          ^{:key idx}
          [:li
           [:button.option-btn
            {:class (when (= selected idx) "option-btn--selected")
             :on-click #(rf/dispatch [:benchmark/answer (:id question) idx])}
            [:span.option-btn__letter (nth ["A" "B" "C" "D"] idx)]
            [:span opt]]])]

       :true-false-not-given
       [:ul.options-list
        (for [opt [:true :false :not-given]]
          ^{:key opt}
          [:li
           [:button.option-btn
            {:class (when (= selected opt) "option-btn--selected")
             :on-click #(rf/dispatch [:benchmark/answer (:id question) opt])}
            [:span.option-btn__letter
             (case opt :true "T" :false "F" :not-given "NG")]
            [:span (case opt :true "True" :false "False" :not-given "Not Given")]]])]

       nil)
     (when (and spanish-hints? (:spanish-hint question))
       [:div.spanish-hint (:spanish-hint question)])]))

(defn reading-section []
  (let [content (content/get-section-content :reading)
        answers @(rf/subscribe [::bsubs/answers])
        hints? @(rf/subscribe [::csubs/spanish-hints?])
        q-idx @(rf/subscribe [::bsubs/current-question-idx])
        all-questions (vec (mapcat (fn [passage]
                                     (map #(assoc % :passage-text (:passage passage)
                                                    :passage-title (:title passage))
                                          (:questions passage)))
                                   content))
        current-q (get all-questions q-idx)]
    [:div
     [section-badge :reading]
     [:h3.mb-md "Reading Comprehension"]
     (when current-q
       [:div
        [:div.reading-passage
         [:p (:passage-text current-q)]]
        [reading-question-view current-q answers hints?]
        [:div {:style {:display "flex" :justify-content "space-between" :margin-top "16px"}}
         [:span.text-muted (str "Question " (inc q-idx) " of " (count all-questions))]
         (if (< (inc q-idx) (count all-questions))
           [:button.btn.btn--primary
            {:on-click #(rf/dispatch [:benchmark/next-question])
             :disabled (nil? (get answers (:id current-q)))}
            "Next"]
           [:button.btn.btn--primary
            {:on-click #(rf/dispatch [:benchmark/next-section])
             :disabled (nil? (get answers (:id current-q)))}
            "Continue to Listening"])]])]))

;; === Listening Section ===

(defn listening-section []
  (let [content (content/get-section-content :listening)
        answers @(rf/subscribe [::bsubs/answers])
        hints? @(rf/subscribe [::csubs/spanish-hints?])
        q-idx @(rf/subscribe [::bsubs/current-question-idx])
        all-items (vec (mapcat (fn [item]
                                 (map #(assoc % :transcript (:transcript item)
                                                :context (:context item ""))
                                      (:questions item)))
                               content))
        current-q (get all-items q-idx)]
    [:div
     [section-badge :listening]
     [:h3.mb-md "Listening Comprehension"]
     (when current-q
       [:div
        [:div.listening-controls
         [:button.play-btn
          {:on-click #(rf/dispatch [:listening/speak-transcript (:transcript current-q)])}
          "\u25B6"]
         [:div.speed-selector
          (for [speed [{:label "Slow" :rate 0.7}
                       {:label "Normal" :rate 1.0}
                       {:label "Fast" :rate 1.3}]]
            ^{:key (:label speed)}
            [:button.speed-btn
             {:on-click #(rf/dispatch [:listening/speak-transcript-at-rate (:transcript current-q) (:rate speed)])}
             (:label speed)])]]
        [:p.text-muted.mb-md "Listen to the audio, then answer the question below."]
        [reading-question-view current-q answers hints?]
        [:div {:style {:display "flex" :justify-content "space-between" :margin-top "16px"}}
         [:span.text-muted (str "Question " (inc q-idx) " of " (count all-items))]
         (if (< (inc q-idx) (count all-items))
           [:button.btn.btn--primary
            {:on-click #(rf/dispatch [:benchmark/next-question])
             :disabled (nil? (get answers (:id current-q)))}
            "Next"]
           [:button.btn.btn--primary
            {:on-click #(rf/dispatch [:benchmark/next-section])
             :disabled (nil? (get answers (:id current-q)))}
            "Continue to Writing"])]])]))

;; === Writing Section ===

(defn writing-section []
  (let [prompts (content/get-section-content :writing)
        draft @(rf/subscribe [::bsubs/writing-draft])
        assessment @(rf/subscribe [::bsubs/writing-assessment])
        q-idx @(rf/subscribe [::bsubs/current-question-idx])
        word-count (if (empty? draft) 0 (count (.split (.trim draft) #"\s+")))]
    [:div
     [section-badge :writing]
     [:h3.mb-md "Writing"]
     (if (zero? q-idx)
       ;; Writing prompt
       [:div
        [:div.question-card
         [:p.question-card__text (:prompt (first prompts))]
         (when-let [vocab (:key-vocab (first prompts))]
           [:div.mt-md
            [:strong {:style {:font-size "0.8rem"}} "Key vocabulary: "]
            [:span.text-muted {:style {:font-size "0.8rem"}} (str/join ", " vocab)]])]
        [:textarea.writing-area.mt-md
         {:value draft
          :placeholder "Write your response here..."
          :on-change #(rf/dispatch [:benchmark/update-writing-draft (.. % -target -value)])}]
        [:div.word-count (str word-count " words")]
        [:button.btn.btn--primary.mt-md
         {:on-click #(rf/dispatch [:benchmark/next-question])
          :disabled (< word-count 20)}
         "Continue to Self-Assessment"]]
       ;; Self-assessment
       [:div
        [:div.question-card
         [:h4 "Rate your writing"]
         [:p.text-muted {:style {:font-size "0.8rem" :margin-bottom "16px"}}
          "Be honest - this helps set the right difficulty level for your practice!"]
         [:div.assessment-rubric
          (for [[criterion label desc] [[:task-achievement "Task Achievement"
                                         "Did you fully address the prompt?"]
                                        [:coherence "Coherence & Cohesion"
                                         "Are your ideas well-organized with linking words?"]
                                        [:lexical-resource "Vocabulary Range"
                                         "Did you use varied, precise vocabulary?"]
                                        [:grammar "Grammar Accuracy"
                                         "Are your sentences grammatically correct?"]]]
            ^{:key criterion}
            [:div.rubric-item
             [:div.rubric-item__label label]
             [:div.rubric-item__desc desc]
             [:input.rubric-slider
              {:type "range" :min 3 :max 9 :step 0.5
               :value (get assessment criterion 5)
               :on-change #(rf/dispatch [:benchmark/update-assessment :writing criterion
                                         (js/parseFloat (.. % -target -value))])}]
             [:div.rubric-item__value (str "Band " (get assessment criterion 5))]])]]
        [:button.btn.btn--primary.btn--large.mt-lg
         {:on-click #(rf/dispatch [:benchmark/next-section])}
         "Continue to Speaking"]])]))

;; === Speaking Section ===

(defn speaking-section []
  (let [prompts (content/get-section-content :speaking)
        recording-state @(rf/subscribe [::bsubs/recording-state])
        recording-url @(rf/subscribe [::bsubs/recording-url])
        assessment @(rf/subscribe [::bsubs/speaking-assessment])
        q-idx @(rf/subscribe [::bsubs/current-question-idx])]
    [:div
     [section-badge :speaking]
     [:h3.mb-md "Speaking"]
     (if (zero? q-idx)
       ;; Speaking prompts
       [:div
        (let [part2 (first (filter #(= 2 (:part %)) prompts))]
          [:div.question-card
           [:h4 "Part 2: Individual Long Turn"]
           [:p.text-muted.mb-md "You have 1 minute to prepare, then speak for 1-2 minutes."]
           [:div {:style {:background "#f4e9d1" :padding "16px" :border-radius "12px"
                          :white-space "pre-line" :line-height "1.8"}}
            (:cue-card part2)]])
        [:div.mt-lg {:style {:text-align "center"}}
         (case recording-state
           :idle
           [:button.record-btn
            {:on-click #(do (rf/dispatch [:benchmark/set-recording-state :recording])
                            (rf/dispatch [:speaking/start-recording]))}
            [:div.record-btn__icon]]
           :recording
           [:button.record-btn.record-btn--recording
            {:on-click #(do (rf/dispatch [:benchmark/set-recording-state :stopping])
                            (rf/dispatch [:speaking/stop-recording]))}
            [:div.record-btn__icon]]
           :recorded
           [:div
            [:p {:style {:color "#4a7c59" :font-weight "600"}} "Recording saved!"]
            (when recording-url
              [:button.btn.btn--secondary.mt-sm
               {:on-click #(rf/dispatch [:speaking/play-recording recording-url])}
               "\u25B6 Play back"])]
           ;; Default/stopping
           [:p.text-muted "Processing..."])
         [:p.text-muted.mt-sm
          (case recording-state
            :idle "Tap to start recording"
            :recording "Tap to stop"
            "")]]
        [:button.btn.btn--primary.btn--large.mt-lg
         {:on-click #(rf/dispatch [:benchmark/next-question])}
         "Continue to Self-Assessment"]]
       ;; Self-assessment for speaking
       [:div
        [:div.question-card
         [:h4 "Rate your speaking"]
         [:p.text-muted {:style {:font-size "0.8rem" :margin-bottom "16px"}}
          "Think about your recording. How did you do?"]
         [:div.assessment-rubric
          (for [[criterion label desc] [[:fluency "Fluency & Coherence"
                                         "Did you speak smoothly without too many pauses?"]
                                        [:lexical-resource "Vocabulary Range"
                                         "Did you use varied and precise words?"]
                                        [:grammar "Grammar Accuracy"
                                         "Were your sentences grammatically correct?"]
                                        [:pronunciation "Pronunciation"
                                         "Would a native speaker understand you easily?"]]]
            ^{:key criterion}
            [:div.rubric-item
             [:div.rubric-item__label label]
             [:div.rubric-item__desc desc]
             [:input.rubric-slider
              {:type "range" :min 3 :max 9 :step 0.5
               :value (get assessment criterion 5)
               :on-change #(rf/dispatch [:benchmark/update-assessment :speaking criterion
                                         (js/parseFloat (.. % -target -value))])}]
             [:div.rubric-item__value (str "Band " (get assessment criterion 5))]])]]
        [:button.btn.btn--primary.btn--large.mt-lg
         {:on-click #(rf/dispatch [:benchmark/next-section])}
         "See My Results"]])]))

;; === Results Section ===

(defn results-section []
  (let [section-scores @(rf/subscribe [::bsubs/section-scores])
        overall @(rf/subscribe [::bsubs/overall-score])]
    [:div.session-complete
     [:div.session-complete__icon "\uD83C\uDF31"]
     [:h2.session-complete__title "Your Garden is Planted!"]
     [:div.session-complete__xp (str "Overall Band: " overall)]
     [:div.session-complete__stats
      (for [[skill score] section-scores]
        ^{:key skill}
        [:div.session-stat
         [:div {:style {:font-size "1.5rem"}} (get-in config/skills [skill :icon])]
         [:div.session-stat__value (str score)]
         [:div.session-stat__label (get-in config/skills [skill :label])]])]
     [:p.text-muted.mb-lg
      "Your garden reflects your current level. Practice regularly to help every plant bloom!"]
     [:button.btn.btn--primary.btn--large
      {:on-click #(routes/navigate! :garden)}
      "Enter My Garden"]]))

;; === Main Benchmark View ===

(defn benchmark-prompt []
  [:div.benchmark-view
   [:div.benchmark-welcome
    [:div.benchmark-welcome__icon "\uD83C\uDF31"]
    [:h2.benchmark-welcome__title "Welcome to Your Garden!"]
    [:p.benchmark-welcome__desc
     "Before we plant your garden, let's see where you are with your English. "
     "This short quiz covers Reading, Listening, Writing, and Speaking. "
     "Your results will shape your garden - strong skills grow tall, "
     "and areas to improve start as seeds ready to bloom!"]
    [:button.btn.btn--primary.btn--large.mt-lg
     {:on-click #(rf/dispatch [:benchmark/start])}
     "\uD83C\uDF3F Start the Benchmark Quiz"]
    [:button.btn.btn--secondary.btn--large.mt-md
     {:on-click (fn []
                  (rf/dispatch [:benchmark/skip-for-now])
                  (routes/navigate! :garden))}
     "Skip for now"]
    [:p.text-muted.mt-md
     {:style {:font-size "0.8rem"}}
     "The quiz takes about 10-15 minutes"]]])

(defn benchmark-view []
  (let [state @(rf/subscribe [::bsubs/benchmark-state])
        section @(rf/subscribe [::bsubs/current-section])]
    [:div.benchmark-view
     (case state
       :not-started
       [benchmark-prompt]

       :in-progress
       [:div
        [progress-indicator]
        [:div.mt-lg
         (case section
           :reading   [reading-section]
           :listening [listening-section]
           :writing   [writing-section]
           :speaking  [speaking-section]
           [reading-section])]]

       :completed
       [results-section]

       :skipped
       [results-section]

       ;; Default
       [benchmark-prompt])]))
