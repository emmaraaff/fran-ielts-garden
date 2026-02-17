(ns garden.views.settings
  (:require [re-frame.core :as rf]
            [clojure.string :as str]
            [garden.subs.core :as subs]
            [garden.config :as config]
            [garden.util.spanish :as spanish]
            [garden.routes :as routes]))

(defn- toggle-row [label description on? on-toggle]
  [:div {:style {:display "flex" :justify-content "space-between" :align-items "center"
                 :padding "12px 0" :border-bottom "1px solid #e8d5b0"}}
   [:div {:style {:flex 1}}
    [:div {:style {:font-weight "600" :font-size "0.95rem"}} label]
    [:div.text-muted {:style {:font-size "0.8rem" :margin-top "2px"}} description]]
   [:button {:style {:width "52px" :height "28px" :border-radius "14px" :border "none"
                     :cursor "pointer" :position "relative" :transition "background 0.2s"
                     :background (if on? "#4a7c59" "#d4c9b0")}
             :on-click on-toggle}
    [:div {:style {:width "22px" :height "22px" :border-radius "11px" :background "white"
                   :position "absolute" :top "3px" :transition "left 0.2s"
                   :left (if on? "27px" "3px")
                   :box-shadow "0 1px 3px rgba(0,0,0,0.2)"}}]]])

(defn- stat-row [label value]
  [:div {:style {:display "flex" :justify-content "space-between" :padding "8px 0"
                 :border-bottom "1px solid #f4e9d1"}}
   [:span.text-muted {:style {:font-size "0.9rem"}} label]
   [:span {:style {:font-weight "600" :font-size "0.9rem"}} value]])

(defn- export-data []
  (let [data (js/localStorage.getItem "fran-ielts-garden")]
    (when data
      (let [blob (js/Blob. #js [data] #js {:type "application/json"})
            url (js/URL.createObjectURL blob)
            a (.createElement js/document "a")]
        (set! (.-href a) url)
        (set! (.-download a) (str "ielts-garden-backup-"
                                   (.toISOString (js/Date.)) ".json"))
        (.click a)
        (js/URL.revokeObjectURL url)))))

(defn- daily-tip-card []
  (let [day-num (quot (.getTime (js/Date.)) (* 1000 60 60 24))
        tip (spanish/get-daily-tip day-num)]
    [:div.card.mb-md {:style {:border-left "4px solid #9b72b0"}}
     [:h3 {:style {:margin "0 0 8px 0" :font-size "1rem" :color "#9b72b0"}}
      "\uD83C\uDF3B Tip of the Day"]
     (case (:type tip)
       :false-friend
       (let [ff (:content tip)]
         [:div
          [:div {:style {:font-size "0.95rem" :margin-bottom "6px"}}
           [:strong (:english ff)] " \u2260 " [:em (:spanish-looks-like ff)]]
          [:div {:style {:font-size "0.85rem" :color "#5a5a5a"}}
           "English \"" (:english ff) "\" means " [:strong (:correct-spanish ff)]
           ". Spanish \"" (:spanish-looks-like ff) "\" means " (:spanish-meaning ff) "."]
          [:div {:style {:font-size "0.85rem" :margin-top "6px" :color "#4a7c59" :font-style "italic"}}
           (:example ff)]])

       :grammar
       (let [gp (:content tip)]
         [:div
          [:div {:style {:font-size "0.95rem" :margin-bottom "6px" :font-weight "600"}} (:area gp)]
          [:div {:style {:font-size "0.85rem" :margin-bottom "4px"}}
           [:span {:style {:color "#d4829c" :text-decoration "line-through"}} (:spanish-pattern gp)]
           " \u2192 "
           [:span {:style {:color "#4a7c59"}} (:english-correct gp)]]
          [:div {:style {:font-size "0.85rem" :color "#5a5a5a"}} (:explanation gp)]])

       :pronunciation
       (let [pg (:content tip)]
         [:div
          [:div {:style {:font-size "0.95rem" :margin-bottom "6px"}}
           [:strong (:phoneme pg)] " " (:sounds-like pg)]
          [:div {:style {:font-size "0.85rem" :color "#d4829c" :margin-bottom "4px"}}
           "\u26A0 " (:spanish-error pg)]
          [:div {:style {:font-size "0.85rem" :color "#4a7c59"}} "\uD83D\uDCA1 " (:tip pg)]
          [:div {:style {:font-size "0.85rem" :margin-top "6px" :color "#5a5a5a"}}
           "Practice: " (str/join ", " (:practice-words pg))]])

       ;; default
       [:div [:p "Check back tomorrow for a new tip!"]])]))

(defn settings-view []
  (let [user @(rf/subscribe [::subs/user])
        hints? @(rf/subscribe [::subs/spanish-hints?])
        total-xp @(rf/subscribe [::subs/total-xp])
        level-name @(rf/subscribe [::subs/level-name])
        streak @(rf/subscribe [::subs/streak-count])
        profiles @(rf/subscribe [::subs/skill-profiles])]
    [:div
     ;; Daily tip
     [daily-tip-card]

     ;; Profile card
     [:div.card.mb-md
      [:h3 {:style {:margin "0 0 12px 0" :font-size "1.1rem"}} "\uD83C\uDF3F " (:name user) "'s Garden"]
      [stat-row "Level" level-name]
      [stat-row "Total XP" (str total-xp)]
      [stat-row "Current Streak" (str streak " days")]
      [stat-row "Target" (str "Band " (:target-band user))]
      (for [[skill profile] profiles]
        ^{:key skill}
        [stat-row (str (get-in config/skills [skill :label]) " Sessions")
         (str (:sessions-completed profile 0))])]

     ;; Settings toggles
     [:div.card.mb-md
      [:h3 {:style {:margin "0 0 8px 0" :font-size "1.1rem"}} "\u2699\uFE0F Settings"]
      [toggle-row "Spanish Hints"
       "Show hints and cognate highlights in Spanish"
       hints?
       #(rf/dispatch [:toggle-spanish-hints])]]

     ;; Data management
     [:div.card.mb-md
      [:h3 {:style {:margin "0 0 12px 0" :font-size "1.1rem"}} "\uD83D\uDCBE Data"]
      [:button.btn.btn--primary {:style {:width "100%" :margin-bottom "8px"}
                                  :on-click export-data}
       "Export Progress (JSON)"]
      [:button.btn.btn--secondary {:style {:width "100%"}
                                    :on-click (fn []
                                                (rf/dispatch [:ui/show-modal
                                                              {:icon "\u26A0\uFE0F"
                                                               :title "Reset All Data?"
                                                               :description "This will erase all progress, journal entries, and settings. This cannot be undone."
                                                               :on-confirm [:app/reset-all-data]
                                                               :confirm-label "Reset Everything"}]))}
       "Reset All Progress"]
      [:p.text-muted {:style {:font-size "0.75rem" :margin-top "8px" :text-align "center"}}
       "Your data is stored locally on this device only."]]

     ;; Retake benchmark
     [:div.card.mb-md
      [:h3 {:style {:margin "0 0 12px 0" :font-size "1.1rem"}} "\uD83C\uDFAF Benchmark"]
      [:button.btn.btn--secondary {:style {:width "100%"}
                                    :on-click (fn []
                                                (rf/dispatch [:benchmark/reset])
                                                (routes/navigate! :benchmark))}
       "Retake Benchmark Quiz"]
      [:p.text-muted {:style {:font-size "0.75rem" :margin-top "8px" :text-align "center"}}
       "Re-assess your level across all four skills."]]

     ;; About
     [:div.card {:style {:text-align "center" :color "#8a8a7a" :font-size "0.8rem"}}
      [:p {:style {:margin "0 0 4px 0" :font-size "1.5rem"}} "\uD83C\uDF3B"]
      [:p {:style {:margin 0}} "Fran's IELTS Garden"]
      [:p {:style {:margin 0}} (str "v" config/version)]
      [:p {:style {:margin "8px 0 0 0"}} "Made with \u2764\uFE0F for Fran's IELTS journey"]]]))
