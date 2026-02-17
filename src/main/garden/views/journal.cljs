(ns garden.views.journal
  (:require [re-frame.core :as rf]
            [reagent.core :as r]
            [garden.subs.journal :as jsubs]
            [garden.routes :as routes]))

;; === Journal Reflection Form ===

(defn- reflection-prompts []
  ["What did I learn today that surprised me?"
   "What was challenging? How did I handle it?"
   "What English word or phrase made me smile?"
   "How am I feeling about my IELTS preparation?"
   "What do I want to explore more tomorrow?"
   "What connection did I make between English and Spanish?"
   "What strategy worked well for me today?"])

(defn- journal-form []
  (let [initial-prompt (rand-nth (reflection-prompts))]
    (fn []
      (let [draft @(rf/subscribe [::jsubs/journal-draft])
            prompt (or (:prompt draft) initial-prompt)]
    [:div.card.mb-md
     [:h3 {:style {:margin 0 :font-size "1rem" :color "#4a7c59"}} "New Reflection"]
     [:p.text-muted {:style {:font-size "0.85rem" :margin "8px 0"}} prompt]
     [:textarea.writing-area
      {:style {:min-height "100px"}
       :placeholder "Write your thoughts here..."
       :value (or (:text draft) "")
       :on-change #(rf/dispatch [:journal/update-draft :text (.. % -target -value)])}]
     ;; Mood selector
     [:div {:style {:display "flex" :gap "8px" :margin-top "12px" :align-items "center"}}
      [:span {:style {:font-size "0.85rem" :color "#5a5a5a"}} "Mood:"]
      (for [mood [{:emoji "\uD83C\uDF1F" :label "Great"} {:emoji "\uD83D\uDE0A" :label "Good"}
                  {:emoji "\uD83E\uDD14" :label "Thinking"} {:emoji "\uD83D\uDE24" :label "Frustrated"}
                  {:emoji "\uD83D\uDCAA" :label "Determined"}]]
        ^{:key (:label mood)}
        [:button {:style {:padding "6px 10px" :border-radius "20px" :border "2px solid"
                          :border-color (if (= (:mood draft) (:label mood)) "#4a7c59" "#d4c9b0")
                          :background (if (= (:mood draft) (:label mood)) "#f0f8f0" "#fff")
                          :cursor "pointer" :font-size "1.2rem"}
                  :on-click #(rf/dispatch [:journal/update-draft :mood (:label mood)])}
         (:emoji mood)])]
     ;; Skill tag
     [:div {:style {:display "flex" :gap "6px" :margin-top "12px" :flex-wrap "wrap"}}
      [:span {:style {:font-size "0.85rem" :color "#5a5a5a" :align-self "center"}} "About:"]
      (for [skill [{:id :reading :label "Reading" :color "#4a7c59"}
                   {:id :listening :label "Listening" :color "#d4a017"}
                   {:id :writing :label "Writing" :color "#d4829c"}
                   {:id :speaking :label "Speaking" :color "#9b72b0"}
                   {:id :general :label "General" :color "#8b6914"}]]
        ^{:key (:id skill)}
        [:button {:style {:padding "4px 12px" :border-radius "16px" :border "2px solid"
                          :border-color (if (= (:skill draft) (:id skill)) (:color skill) "#d4c9b0")
                          :background (if (= (:skill draft) (:id skill))
                                        (str (:color skill) "15") "#fff")
                          :cursor "pointer" :font-size "0.8rem" :font-weight "600"
                          :color (:color skill)}
                  :on-click #(rf/dispatch [:journal/update-draft :skill (:id skill)])}
         (:label skill)])]
     [:button.btn.btn--primary.mt-md
      {:disabled (empty? (or (:text draft) ""))
       :on-click (fn []
                   (rf/dispatch [:journal/add-entry
                                 {:text (:text draft)
                                  :prompt prompt
                                  :mood (or (:mood draft) "Good")
                                  :skill (or (:skill draft) :general)}])
                   (rf/dispatch [:journal/clear-draft])
                   (rf/dispatch [:ui/show-toast "Reflection saved! +10 XP" :info]))}
      "Save Reflection"]]))))

;; === Journal Entries List ===

(defn- entry-card [entry]
  (let [date-str (when (:created-at entry)
                   (-> (js/Date. (:created-at entry))
                       (.toLocaleDateString "en-GB" #js {:day "numeric" :month "short"})))]
    [:div.card.mb-sm {:style {:position "relative"}}
     [:div {:style {:display "flex" :justify-content "space-between" :align-items "center"
                    :margin-bottom "8px"}}
      [:div {:style {:display "flex" :gap "8px" :align-items "center"}}
       (when (:mood entry)
         [:span {:style {:font-size "1.2rem"}}
          (case (:mood entry)
            "Great" "\uD83C\uDF1F" "Good" "\uD83D\uDE0A" "Thinking" "\uD83E\uDD14"
            "Frustrated" "\uD83D\uDE24" "Determined" "\uD83D\uDCAA" "\uD83D\uDE0A")])
       (when (:skill entry)
         [:span {:style {:font-size "0.75rem" :padding "2px 8px" :border-radius "10px"
                         :background "#f4e9d1" :color "#8b6914"}}
          (name (:skill entry))])]
      [:span.text-muted {:style {:font-size "0.75rem"}} date-str]]
     (when (:prompt entry)
       [:p {:style {:font-size "0.8rem" :color "#9b72b0" :font-style "italic" :margin "0 0 8px 0"}}
        (:prompt entry)])
     [:p {:style {:margin 0 :line-height "1.6" :font-size "0.9rem" :white-space "pre-line"}}
      (:text entry)]]))

;; === Wonder Wall Form & List ===

(defn- wonder-form []
  (let [draft @(rf/subscribe [::jsubs/journal-draft])]
    [:div.card.mb-md
     [:h3 {:style {:margin 0 :font-size "1rem" :color "#9b72b0"}} "\uD83D\uDCA1 New Discovery"]
     [:p.text-muted {:style {:font-size "0.85rem" :margin "8px 0"}}
      "Found an interesting word, phrase, or idea? Pin it here!"]
     [:input {:type "text"
              :placeholder "Word, phrase, or concept..."
              :style {:width "100%" :padding "10px 12px" :border "2px solid #d4c9b0"
                      :border-radius "8px" :font-size "0.9rem" :box-sizing "border-box"
                      :margin-bottom "8px"}
              :value (or (:wonder-title draft) "")
              :on-change #(rf/dispatch [:journal/update-draft :wonder-title (.. % -target -value)])}]
     [:textarea.writing-area
      {:style {:min-height "60px"}
       :placeholder "Why is it interesting? What does it mean?"
       :value (or (:wonder-note draft) "")
       :on-change #(rf/dispatch [:journal/update-draft :wonder-note (.. % -target -value)])}]
     [:button.btn.btn--primary.mt-sm
      {:disabled (empty? (or (:wonder-title draft) ""))
       :on-click (fn []
                   (rf/dispatch [:journal/add-wonder
                                 {:title (:wonder-title draft)
                                  :note (:wonder-note draft)}])
                   (rf/dispatch [:journal/update-draft :wonder-title ""])
                   (rf/dispatch [:journal/update-draft :wonder-note ""])
                   (rf/dispatch [:ui/show-toast "Discovery pinned! +5 XP" :info]))}
      "Pin to Wall"]]))

(defn- wonder-card [wonder]
  (let [date-str (when (:created-at wonder)
                   (-> (js/Date. (:created-at wonder))
                       (.toLocaleDateString "en-GB" #js {:day "numeric" :month "short"})))]
    [:div {:style {:padding "12px" :background "#f8f4ff" :border-radius "12px"
                   :border-left "4px solid #9b72b0" :margin-bottom "8px"}}
     [:div {:style {:display "flex" :justify-content "space-between"}}
      [:strong {:style {:color "#9b72b0"}} (str "\uD83D\uDCA1 " (:title wonder))]
      [:span.text-muted {:style {:font-size "0.75rem"}} date-str]]
     (when (not-empty (:note wonder))
       [:p {:style {:margin "6px 0 0 0" :font-size "0.85rem" :line-height "1.5"}}
        (:note wonder)])]))

;; === Main Journal View ===

(defn journal-view []
  (let [entries @(rf/subscribe [::jsubs/entries])
        wonders @(rf/subscribe [::jsubs/wonder-wall])
        draft @(rf/subscribe [::jsubs/journal-draft])]
    (let [tab (or (:tab draft) :journal)]
      [:div
       ;; Tab switcher
       [:div {:style {:display "flex" :gap "0" :margin-bottom "16px" :border-radius "12px"
                      :overflow "hidden" :border "2px solid #d4c9b0"}}
        [:button {:style {:flex 1 :padding "10px" :border "none" :cursor "pointer"
                          :font-weight "600" :font-size "0.9rem"
                          :background (if (= tab :journal) "#4a7c59" "#fff")
                          :color (if (= tab :journal) "#fff" "#5a5a5a")}
                  :on-click #(rf/dispatch [:journal/update-draft :tab :journal])}
         (str "\uD83D\uDCD3 Journal (" (count entries) ")")]
        [:button {:style {:flex 1 :padding "10px" :border "none" :cursor "pointer"
                          :font-weight "600" :font-size "0.9rem"
                          :background (if (= tab :wonder) "#9b72b0" "#fff")
                          :color (if (= tab :wonder) "#fff" "#5a5a5a")}
                  :on-click #(rf/dispatch [:journal/update-draft :tab :wonder])}
         (str "\uD83D\uDCA1 Wonder Wall (" (count wonders) ")")]]

       (case tab
         :journal
         [:div
          [journal-form]
          (if (empty? entries)
            [:div.card {:style {:text-align "center" :color "#8a8a7a"}}
             [:p {:style {:font-size "2rem" :margin-bottom "8px"}} "\uD83C\uDF31"]
             [:p "Your journal is empty."]
             [:p {:style {:font-size "0.85rem"}} "Write a reflection to plant a seed of learning!"]]
            (for [entry entries]
              ^{:key (:id entry)}
              [entry-card entry]))]

         :wonder
         [:div
          [wonder-form]
          (if (empty? wonders)
            [:div.card {:style {:text-align "center" :color "#8a8a7a"}}
             [:p {:style {:font-size "2rem" :margin-bottom "8px"}} "\uD83D\uDCA1"]
             [:p "Your wonder wall is empty."]
             [:p {:style {:font-size "0.85rem"}} "Pin interesting words and ideas you discover!"]]
            (for [wonder wonders]
              ^{:key (:id wonder)}
              [wonder-card wonder]))])])))
