(ns garden.views.garden
  (:require [re-frame.core :as rf]
            [garden.subs.core :as subs]
            [garden.config :as config]
            [garden.routes :as routes]
            [garden.views.components.plant :as plant]
            [garden.util.spanish :as spanish]))

(defn- get-time-of-day []
  (let [hour (.getHours (js/Date.))]
    (cond
      (< hour 12) "morning"
      (< hour 18) "afternoon"
      :else "evening")))

(defn- greeting []
  (let [user @(rf/subscribe [::subs/user])
        time-of-day (get-time-of-day)]
    [:div.garden-greeting
     [:h1.garden-greeting__title
      (str "Good " time-of-day ", " (:name user) "!")]
     [:p.garden-greeting__subtitle
      "Tap a plant to start practicing"]]))

(defn- health-banner []
  (let [overall-health @(rf/subscribe [::subs/overall-health])]
    [:div.garden-health
     [:span.garden-health__icon
      (cond
        (>= overall-health 0.8) "\uD83C\uDF3B"
        (>= overall-health 0.5) "\uD83C\uDF3F"
        :else "\uD83C\uDF42")]
     [:div.garden-health__info
      [:div.garden-health__label "Garden Health"]
      [:div.garden-health__bar
       [:div.garden-health__fill
        {:style {:width (str (* 100 overall-health) "%")}}]]]]))

(defn- plant-card [skill]
  (let [plants @(rf/subscribe [::subs/plants])
        plant-data (get plants skill)
        skill-info (get config/skills skill)
        stage (:stage plant-data :seed)
        health (:health plant-data 1.0)]
    [:div.plant-card
     {:class (str "plant-card--" (name skill))
      :on-click #(routes/navigate! skill)}
     [:div.plant-card__illustration
      [plant/plant-svg stage health]]
     [:div.plant-card__name (:label skill-info)]
     [:div.plant-card__stage (name stage)]
     [:div.plant-card__health-bar
      [:div.plant-card__health-fill
       {:style {:width (str (* 100 health) "%")
                :background-color (:color skill-info)}}]]]))

(defn- streak-banner []
  (let [streak @(rf/subscribe [::subs/streak-count])]
    (when (pos? streak)
      [:div.card.text-center {:style {:background "linear-gradient(135deg, #f0a050, #e89030)"
                                       :color "white"}}
       [:div {:style {:font-size "1.5rem"}} "\uD83D\uDD25"]
       [:div {:style {:font-weight "700" :font-size "1.25rem"}}
        (str streak " day streak!")]
       [:div {:style {:font-size "0.875rem" :opacity "0.9"}}
        "Keep it going!"]])))

(defn- daily-spanish-tip []
  (let [hints? @(rf/subscribe [::subs/spanish-hints?])]
    (when hints?
      (let [day-num (quot (.getTime (js/Date.)) (* 1000 60 60 24))
            tip (spanish/get-daily-tip day-num)]
        [:div.card.mb-sm {:style {:border-left "4px solid #9b72b0" :cursor "pointer"}
                          :on-click #(routes/navigate! :settings)}
         [:div {:style {:display "flex" :gap "8px" :align-items "flex-start"}}
          [:span {:style {:font-size "1.2rem"}}
           (case (:type tip) :false-friend "\u26A0\uFE0F" :grammar "\uD83D\uDCDD" :pronunciation "\uD83D\uDD0A" "\uD83D\uDCA1")]
          [:div {:style {:flex 1}}
           [:div {:style {:font-weight "600" :font-size "0.85rem" :color "#9b72b0" :margin-bottom "2px"}}
            (case (:type tip)
              :false-friend "False Friend Alert"
              :grammar "Grammar Tip"
              :pronunciation "Pronunciation Tip"
              "Daily Tip")]
           (case (:type tip)
             :false-friend
             [:div {:style {:font-size "0.85rem"}}
              [:strong (:english (:content tip))]
              " \u2260 "
              [:em (:spanish-looks-like (:content tip))]]
             :grammar
             [:div {:style {:font-size "0.85rem"}}
              [:span {:style {:color "#d4829c" :text-decoration "line-through"}}
               (:spanish-pattern (:content tip))]
              " \u2192 "
              [:span {:style {:color "#4a7c59"}} (:english-correct (:content tip))]]
             :pronunciation
             [:div {:style {:font-size "0.85rem"}}
              [:strong (:phoneme (:content tip))] " " (:sounds-like (:content tip))]
             ;; default
             [:div {:style {:font-size "0.85rem"}} "Check settings for today's tip"])]]]))))

(defn- quick-links []
  [:div {:style {:display "flex" :gap "8px" :margin-bottom "12px"}}
   [:button.btn.btn--secondary
    {:style {:flex 1 :font-size "0.85rem" :min-height "40px"}
     :on-click #(routes/navigate! :journal)}
    "\uD83D\uDCD3 Journal"]
   [:button.btn.btn--secondary
    {:style {:flex 1 :font-size "0.85rem" :min-height "40px"}
     :on-click #(routes/navigate! :settings)}
    "\u2699\uFE0F Settings"]])

(defn garden-dashboard []
  [:div.garden-view
   [greeting]
   [health-banner]
   [streak-banner]
   [daily-spanish-tip]
   [:div.garden-grid
    [plant-card :reading]
    [plant-card :listening]
    [plant-card :writing]
    [plant-card :speaking]]
   [quick-links]])
