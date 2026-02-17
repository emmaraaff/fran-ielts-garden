(ns garden.views.reading
  (:require [re-frame.core :as rf]
            [garden.subs.practice :as psubs]
            [garden.subs.core :as csubs]
            [garden.config :as config]
            [garden.util.spanish :as spanish]
            [garden.routes :as routes]))

(defn- cognate-highlight-passage
  "Highlight Spanish cognates in passage text."
  [text cognates-set show-hints?]
  (if (not show-hints?)
    [:p text]
    (let [words (.split text #"(\s+)")
          cognates-lower (set (map #(.toLowerCase %) cognates-set))]
      [:p
       (for [[idx word] (map-indexed vector words)]
         (let [clean-word (.toLowerCase (.replace word #"[.,;:!?\"']" ""))]
           (if (contains? cognates-lower clean-word)
             ^{:key idx}
             [:span.cognate-highlight {:title (str "Cognate: similar to Spanish")}
              word]
             ^{:key idx}
             [:span word])))])))

(defn- question-view [question answers hints?]
  (let [selected (get answers (:id question))
        answered? (some? selected)]
    [:div.question-card.slide-enter {:style {:margin-bottom "12px"}}
     [:p.question-card__text (:text question)]
     (case (:type question)
       :multiple-choice
       [:ul.options-list
        (for [[idx opt] (map-indexed vector (:options question))]
          ^{:key idx}
          [:li
           [:button.option-btn
            {:class (cond
                      (and answered? (= idx (:correct question)) (= selected idx)) "option-btn--correct"
                      (and answered? (= selected idx) (not= idx (:correct question))) "option-btn--incorrect"
                      (= selected idx) "option-btn--selected"
                      :else "")
             :on-click #(when (not answered?)
                          (rf/dispatch [:practice/answer (:id question) idx]))}
            [:span.option-btn__letter (nth ["A" "B" "C" "D"] idx)]
            [:span opt]]])]

       :true-false-not-given
       [:ul.options-list
        (for [opt [:true :false :not-given]]
          ^{:key opt}
          [:li
           [:button.option-btn
            {:class (cond
                      (and answered? (= opt (:correct question)) (= selected opt)) "option-btn--correct"
                      (and answered? (= selected opt) (not= opt (:correct question))) "option-btn--incorrect"
                      (= selected opt) "option-btn--selected"
                      :else "")
             :on-click #(when (not answered?)
                          (rf/dispatch [:practice/answer (:id question) opt]))}
            [:span.option-btn__letter (case opt :true "T" :false "F" :not-given "NG")]
            [:span (case opt :true "True" :false "False" :not-given "Not Given")]]])]

       nil)
     (when (and answered? (:explanation question))
       [:div {:style {:margin-top "12px" :padding "12px" :background "#f0f8f0"
                      :border-radius "8px" :font-size "0.875rem"}}
        [:strong (if (= selected (:correct question)) "Correct! " "Not quite. ")]
        (:explanation question)])
     (when (and hints? (:spanish-hint question))
       [:div.spanish-hint (:spanish-hint question)])]))

(defn reading-practice-view []
  (let [session @(rf/subscribe [::psubs/active-session])
        progress @(rf/subscribe [::psubs/session-progress])
        current-q @(rf/subscribe [::psubs/current-question])
        answers @(rf/subscribe [::psubs/session-answers])
        hints? @(rf/subscribe [::csubs/spanish-hints?])]
    (if session
      [:div
       [:div.practice-header
        [:span.practice-header__count
         (str "Question " (:current progress) " of " (:total progress))]
        [:button.btn.btn--secondary
         {:on-click #(rf/dispatch [:practice/abandon])
          :style {:font-size "0.8rem" :padding "4px 12px" :min-height "32px"}}
         "Exit"]]
       [:div.progress-bar.mb-md
        [:div.progress-bar__fill {:style {:width (str (* 100 (:pct progress)) "%")}}]]
       (when current-q
         (let [passage-text (:parent-context current-q)]
           [:div
            (when passage-text
              [:div.reading-passage
               [cognate-highlight-passage passage-text
                (set (:cognates current-q))
                hints?]])
            [question-view current-q answers hints?]
            [:div {:style {:display "flex" :justify-content "flex-end" :margin-top "16px"}}
             (let [answered? (some? (get answers (:id current-q)))]
               (if (< (:current progress) (:total progress))
                 [:button.btn.btn--primary
                  {:on-click #(rf/dispatch [:practice/next-question])
                   :disabled (not answered?)}
                  "Next"]
                 [:button.btn.btn--primary
                  {:on-click #(rf/dispatch [:practice/complete-session])
                   :disabled (not answered?)}
                  "Finish"]))]]))
       ]
      ;; No active session - show start screen
      [:div.benchmark-view
       [:div.benchmark-welcome
        [:div.benchmark-welcome__icon "\uD83C\uDF3F"]
        [:h2.benchmark-welcome__title "Reading Garden"]
        [:p.benchmark-welcome__desc
         "Practice your reading comprehension with IELTS-style passages and questions."]
        [:button.btn.btn--primary.btn--large.mt-lg
         {:on-click #(rf/dispatch [:reading/start-practice])}
         "Start Practice"]
        [:button.btn.btn--secondary.btn--large.mt-md
         {:on-click #(routes/navigate! :garden)}
         "Back to Garden"]]])))
