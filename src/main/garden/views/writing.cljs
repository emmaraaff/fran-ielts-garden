(ns garden.views.writing
  (:require [re-frame.core :as rf]
            [clojure.string :as str]
            [garden.subs.practice :as psubs]
            [garden.util.time :as time-util]
            [garden.routes :as routes]))

(defn writing-practice-view []
  (let [session @(rf/subscribe [::psubs/active-session])
        current-q @(rf/subscribe [::psubs/current-question])
        draft @(rf/subscribe [::psubs/writing-draft])
        time-remaining @(rf/subscribe [::psubs/time-remaining])
        word-count (if (or (nil? draft) (empty? (.trim (str draft))))
                     0
                     (count (.split (.trim (str draft)) #"\s+")))]
    (if session
      [:div
       [:div.practice-header
        [:span.practice-header__count "Writing Practice"]
        (when time-remaining
          [:span.practice-header__timer (time-util/format-ms time-remaining)])
        [:button.btn.btn--secondary
         {:on-click #(rf/dispatch [:practice/abandon])
          :style {:font-size "0.8rem" :padding "4px 12px" :min-height "32px"}}
         "Exit"]]
       (when current-q
         [:div
          ;; Task type badge
          [:span.question-card__section.question-card__section--writing
           (if (= :task-1 (:task-type current-q)) "Task 1" "Task 2")]
          ;; Prompt
          [:div.question-card.mt-md
           [:p.question-card__text {:style {:white-space "pre-line"}}
            (:prompt current-q)]
           (when (:data-description current-q)
             [:div {:style {:margin-top "12px" :padding "12px" :background "#f4e9d1"
                            :border-radius "8px" :font-size "0.875rem" :white-space "pre-line"}}
              (:data-description current-q)])]
          ;; Key vocabulary
          (when-let [vocab (:key-vocab current-q)]
            [:div.mt-md {:style {:font-size "0.8rem"}}
             [:strong "Key vocabulary: "]
             [:span.text-muted (str/join ", " vocab)]])
          ;; Template scaffold (collapsible)
          (when (:template current-q)
            [:details.mt-md {:style {:font-size "0.85rem"}}
             [:summary {:style {:cursor "pointer" :color "#4a7c59" :font-weight "600"}}
              "Show template scaffold"]
             [:div {:style {:padding "12px" :background "#f0f8f0" :border-radius "8px"
                            :margin-top "8px" :white-space "pre-line" :line-height "1.8"}}
              (:template current-q)]])
          ;; Phrase bank (collapsible)
          (when-let [phrases (:phrase-bank current-q)]
            [:details.mt-md {:style {:font-size "0.85rem"}}
             [:summary {:style {:cursor "pointer" :color "#4a7c59" :font-weight "600"}}
              "Show useful phrases"]
             [:div {:style {:padding "12px" :background "#f8f4ff" :border-radius "8px"
                            :margin-top "8px"}}
              (for [{:keys [category phrases]} phrases]
                ^{:key category}
                [:div {:style {:margin-bottom "8px"}}
                 [:strong {:style {:font-size "0.8rem"}} (str category ": ")]
                 [:span.text-muted (str/join " | " phrases)]])]])
          ;; Writing area
          [:textarea.writing-area.mt-md
           {:value (or draft "")
            :placeholder "Write your response here..."
            :on-change #(rf/dispatch [:practice/update-draft (.. % -target -value)])}]
          [:div {:style {:display "flex" :justify-content "space-between" :margin-top "4px"}}
           [:span.word-count (str word-count " words")]
           [:span.text-muted {:style {:font-size "0.8rem"}}
            (str "Target: " (or (:min-words current-q) 150) "+ words")]]
          ;; Self-assessment after writing
          [:button.btn.btn--primary.btn--large.mt-lg
           {:on-click #(rf/dispatch [:practice/complete-session])}
           "Submit & Finish"]])]
      ;; Start screen
      [:div.benchmark-view
       [:div.benchmark-welcome
        [:div.benchmark-welcome__icon "\uD83C\uDF3A"]
        [:h2.benchmark-welcome__title "Writing Garden"]
        [:p.benchmark-welcome__desc
         "Practice IELTS writing tasks with templates, phrase banks, and self-assessment."]
        [:button.btn.btn--primary.btn--large.mt-lg
         {:on-click #(rf/dispatch [:writing/start-practice])}
         "Start Practice"]
        [:button.btn.btn--secondary.btn--large.mt-md
         {:on-click #(routes/navigate! :garden)}
         "Back to Garden"]]])))
