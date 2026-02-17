(ns garden.views.onboarding
  (:require [re-frame.core :as rf]
            [reagent.core :as r]))

(def slides
  [{:icon "\uD83C\uDF31"
    :title "Welcome to Fran's IELTS Garden!"
    :desc "Your English skills are seeds waiting to grow. Practice daily and watch your garden bloom!"}
   {:icon "\uD83C\uDF3F"
    :title "Four Skills, Four Plants"
    :desc "Reading, Listening, Writing, and Speaking - each skill is a plant. Practice them all to keep your garden healthy!"}
   {:icon "\uD83C\uDF38"
    :title "Made for Spanish Speakers"
    :desc "Cognate highlights, false friend warnings, pronunciation tips, and grammar guides designed especially for you."}
   {:icon "\uD83C\uDFAF"
    :title "Track Your Band Score"
    :desc "After each session, see your estimated IELTS band. Your goal: Band 8 across all skills!"}
   {:icon "\uD83D\uDCD3"
    :title "Reflect & Discover"
    :desc "Use the Journal to reflect on your learning, and pin discoveries to the Wonder Wall. Let's start!"}])

(defn onboarding-overlay []
  (let [step (r/atom 0)]
    (fn []
      (let [slide (nth slides @step)
            last? (= @step (dec (count slides)))]
        [:div.onboarding-overlay
         [:div.onboarding-card
          [:div.onboarding-card__icon (:icon slide)]
          [:h2.onboarding-card__title (:title slide)]
          [:p.onboarding-card__desc (:desc slide)]
          ;; Progress dots
          [:div.onboarding-dots
           (for [i (range (count slides))]
             ^{:key i}
             [:div {:class (str "onboarding-dot"
                                (when (= i @step) " onboarding-dot--active"))}])]
          ;; Buttons
          [:div {:style {:display "flex" :gap "8px" :justify-content "center"}}
           (when (pos? @step)
             [:button.btn.btn--secondary
              {:on-click #(swap! step dec)}
              "Back"])
           (if last?
             [:button.btn.btn--primary
              {:on-click #(rf/dispatch [:app/complete-onboarding])}
              "Let's Grow!"]
             [:button.btn.btn--primary
              {:on-click #(swap! step inc)}
              "Next"])]]]))))
