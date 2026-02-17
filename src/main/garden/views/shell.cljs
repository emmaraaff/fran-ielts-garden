(ns garden.views.shell
  (:require [re-frame.core :as rf]
            [garden.subs.core :as subs]
            [garden.config :as config]
            [garden.routes :as routes]
            [garden.views.garden :as garden-view]
            [garden.views.benchmark :as benchmark-view]
            [garden.views.reading :as reading-view]
            [garden.views.listening :as listening-view]
            [garden.views.writing :as writing-view]
            [garden.views.speaking :as speaking-view]
            [garden.views.journal :as journal-view]
            [garden.views.settings :as settings-view]
            [garden.views.onboarding :as onboarding-view]))

(defn header []
  (let [total-xp @(rf/subscribe [::subs/total-xp])
        streak @(rf/subscribe [::subs/streak-count])
        level-name @(rf/subscribe [::subs/level-name])]
    [:header.app-header {:role "banner"}
     [:div.app-header__title "Fran's IELTS Garden"]
     [:div.app-header__stats
      (when (pos? streak)
        [:div.stat-badge {:aria-label (str streak " day streak")}
         [:span.streak-fire "\uD83D\uDD25"]
         [:span streak]])
      [:div.stat-badge {:aria-label (str total-xp " experience points")}
       [:span "\u2B50"]
       [:span total-xp " XP"]]]]))

(defn bottom-nav []
  (let [active-panel @(rf/subscribe [::subs/active-panel])]
    [:nav.bottom-nav {:role "navigation" :aria-label "Main navigation"}
     (for [{:keys [id label icon]} config/nav-items]
       ^{:key id}
       [:button.nav-item
        {:class (when (= active-panel id) "nav-item--active")
         :on-click #(routes/navigate! id)
         :aria-label label
         :aria-current (when (= active-panel id) "page")}
        [:span.nav-item__icon {:aria-hidden "true"} icon]
        [:span.nav-item__label label]])]))

(defn toast-notification []
  (let [toast @(rf/subscribe [::subs/toast])]
    (when toast
      [:div.toast {:class (str "toast--" (name (:type toast)))
                   :role "status"
                   :aria-live "polite"
                   :ref (fn [el]
                          (when el
                            (js/setTimeout #(rf/dispatch [:ui/clear-toast]) 3000)))}
       (:message toast)])))

(defn modal-overlay []
  (let [modal @(rf/subscribe [::subs/modal])]
    (when modal
      [:div.badge-earned-modal
       {:on-click #(rf/dispatch [:ui/close-modal])
        :role "dialog"
        :aria-modal "true"
        :aria-label (or (:title modal) "Notification")}
       [:div.badge-earned-content
        {:on-click #(.stopPropagation %)}
        [:div.badge-earned-content__icon {:aria-hidden "true"} (:icon modal "\uD83C\uDF1F")]
        [:h2.badge-earned-content__title (:title modal)]
        [:p.badge-earned-content__desc {:style {:white-space "pre-line"}}
         (:description modal)]
        (if (:on-confirm modal)
          ;; Confirmation modal with Cancel / Confirm
          [:div {:style {:display "flex" :gap "8px" :margin-top "8px"}}
           [:button.btn.btn--secondary
            {:on-click #(rf/dispatch [:ui/close-modal])
             :style {:flex 1}}
            "Cancel"]
           [:button.btn.btn--primary
            {:on-click (fn []
                         (rf/dispatch (:on-confirm modal))
                         (rf/dispatch [:ui/close-modal]))
             :auto-focus true
             :style {:flex 1}}
            (or (:confirm-label modal) "Confirm")]]
          ;; Simple notification modal
          [:button.btn.btn--primary
           {:on-click #(rf/dispatch [:ui/close-modal])
            :auto-focus true}
           "Continue"])]])))

(defn main-content []
  (let [panel @(rf/subscribe [::subs/active-panel])
        benchmark-done? @(rf/subscribe [::subs/benchmark-completed?])]
    [:main.app-content {:role "main" :id "main-content"}
     [:div.view-enter
      (if (and (not benchmark-done?) (not= panel :benchmark))
        [benchmark-view/benchmark-prompt]
        (case panel
          :garden    [garden-view/garden-dashboard]
          :benchmark [benchmark-view/benchmark-view]
          :reading   [reading-view/reading-practice-view]
          :listening [listening-view/listening-practice-view]
          :writing   [writing-view/writing-practice-view]
          :speaking  [speaking-view/speaking-practice-view]
          :journal   [journal-view/journal-view]
          :settings  [settings-view/settings-view]
          [garden-view/garden-dashboard]))]]))

(defn app-shell []
  (let [onboarding-done? @(rf/subscribe [::subs/onboarding-completed?])]
    [:div.app-shell
     ;; Skip to main content link for accessibility
     [:a.skip-link {:href "#main-content"} "Skip to main content"]
     [header]
     [main-content]
     [bottom-nav]
     [toast-notification]
     [modal-overlay]
     ;; Onboarding overlay for first-time users
     (when-not onboarding-done?
       [onboarding-view/onboarding-overlay])]))
