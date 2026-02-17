(ns garden.config)

(def version "0.2.0")

(def app-name "Fran's IELTS Garden")

;; Plant growth stages and XP thresholds
(def growth-stages
  [{:stage :seed      :min-xp 0    :label "Seed"}
   {:stage :sprout    :min-xp 100  :label "Sprout"}
   {:stage :growing   :min-xp 350  :label "Growing"}
   {:stage :flowering :min-xp 800  :label "Flowering"}
   {:stage :blooming  :min-xp 1500 :label "Blooming"}])

;; XP awards for different actions
(def xp-awards
  {:question-correct   10
   :question-attempted  3
   :session-completed  25
   :perfect-session    50
   :streak-bonus       15
   :self-assessment    20
   :journal-entry      10
   :wonder-wall-entry   5})

;; Level thresholds (total XP -> level)
(def level-thresholds
  [{:level 1  :min-xp 0     :name "Seedling"}
   {:level 2  :min-xp 200   :name "Sprout"}
   {:level 3  :min-xp 500   :name "Sapling"}
   {:level 4  :min-xp 1000  :name "Young Plant"}
   {:level 5  :min-xp 1800  :name "Growing Strong"}
   {:level 6  :min-xp 3000  :name "Flourishing"}
   {:level 7  :min-xp 4500  :name "Blossoming"}
   {:level 8  :min-xp 6500  :name "Garden Expert"}
   {:level 9  :min-xp 9000  :name "Master Gardener"}
   {:level 10 :min-xp 12000 :name "IELTS Champion"}])

;; Wilting rules - encourages balanced practice
(def wilting-rules
  {:wilt-start-days 3       ; days without practice before health decreases
   :wilt-rate-per-day 0.1   ; 10% health loss per day beyond threshold
   :min-health 0.3})        ; plants never fully die

;; IELTS band score mapping for benchmark
(def band-score-ranges
  ;; percentage correct -> approximate IELTS band
  [{:min-pct 0   :band 4.0}
   {:min-pct 25  :band 4.5}
   {:min-pct 35  :band 5.0}
   {:min-pct 45  :band 5.5}
   {:min-pct 55  :band 6.0}
   {:min-pct 65  :band 6.5}
   {:min-pct 75  :band 7.0}
   {:min-pct 85  :band 7.5}
   {:min-pct 92  :band 8.0}
   {:min-pct 97  :band 8.5}])

;; Skills metadata
(def skills
  {:reading   {:label "Reading"   :icon "\uD83C\uDF3F" :color "#4a7c59"}
   :listening {:label "Listening" :icon "\uD83C\uDF3B" :color "#d4a017"}
   :writing   {:label "Writing"   :icon "\uD83C\uDF3A" :color "#d4829c"}
   :speaking  {:label "Speaking"  :icon "\uD83C\uDF38" :color "#9b72b0"}})

;; Navigation items - bottom nav shows first 5, journal/settings via garden dashboard
(def nav-items
  [{:id :garden    :label "Garden"  :icon "\uD83C\uDF31"}
   {:id :reading   :label "Read"    :icon "\uD83C\uDF3F"}
   {:id :listening :label "Listen"  :icon "\uD83C\uDF3B"}
   {:id :writing   :label "Write"   :icon "\uD83C\uDF3A"}
   {:id :speaking  :label "Speak"   :icon "\uD83C\uDF38"}])

;; Extra nav - accessible from garden dashboard
(def extra-nav
  [{:id :journal   :label "Journal" :icon "\uD83D\uDCD3"}
   {:id :settings  :label "Settings" :icon "\u2699\uFE0F"}])
