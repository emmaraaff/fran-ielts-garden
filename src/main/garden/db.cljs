(ns garden.db)

(def default-db
  {:active-panel :garden

   :user
   {:name "Fran"
    :l1 :spanish
    :target-band 8.0
    :spanish-hints? true
    :created-at nil
    :benchmark-completed? false
    :onboarding-completed? false}

   :benchmark
   {:state :not-started
    :current-section nil
    :current-question-idx 0
    :answers {}
    :section-scores {}
    :overall-score nil
    :started-at nil
    :completed-at nil}

   :skill-profiles
   {:reading   {:estimated-band 0 :sessions-completed 0 :total-xp 0 :last-practiced nil}
    :listening {:estimated-band 0 :sessions-completed 0 :total-xp 0 :last-practiced nil}
    :writing   {:estimated-band 0 :sessions-completed 0 :total-xp 0 :last-practiced nil}
    :speaking  {:estimated-band 0 :sessions-completed 0 :total-xp 0 :last-practiced nil}}

   :active-session nil

   :gamification
   {:total-xp 0
    :level 1
    :streak {:current 0
             :longest 0
             :last-practice-date nil}
    :badges #{}
    :xp-history []}

   :garden
   {:plants
    {:reading   {:stage :seed :health 1.0 :xp-to-next 100}
     :listening {:stage :seed :health 1.0 :xp-to-next 100}
     :writing   {:stage :seed :health 1.0 :xp-to-next 100}
     :speaking  {:stage :seed :health 1.0 :xp-to-next 100}}
    :overall-health 1.0}

   :journal
   {:entries []
    :wonder-wall []}

   :session-history []
   :content-seen #{}

   :ui
   {:loading? false
    :modal nil
    :toast nil}})
