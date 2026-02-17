(ns garden.content.badges)

(def badges
  [{:id :first-seed
    :name "First Seed"
    :description "Complete the benchmark quiz"
    :icon "\uD83C\uDF31"
    :category :milestone}

   {:id :first-session
    :name "First Steps"
    :description "Complete your first practice session"
    :icon "\uD83D\uDC63"
    :category :milestone}

   {:id :first-bloom
    :name "First Bloom"
    :description "Reach 'flowering' stage in any skill"
    :icon "\uD83C\uDF38"
    :category :growth}

   {:id :balanced-garden
    :name "Balanced Garden"
    :description "All plants at 'growing' stage or above"
    :icon "\u2696\uFE0F"
    :category :growth}

   {:id :full-bloom
    :name "Full Bloom"
    :description "Reach 'blooming' stage in any skill"
    :icon "\uD83C\uDF3A"
    :category :growth}

   {:id :streak-3
    :name "Growing Habit"
    :description "Practice 3 days in a row"
    :icon "\uD83D\uDD25"
    :category :streak}

   {:id :streak-7
    :name "Week Warrior"
    :description "Practice 7 days in a row"
    :icon "\uD83D\uDCAA"
    :category :streak}

   {:id :streak-14
    :name "Fortnight Focus"
    :description "Practice 14 days in a row"
    :icon "\u26A1"
    :category :streak}

   {:id :streak-30
    :name "Monthly Gardener"
    :description "Practice 30 days in a row"
    :icon "\uD83C\uDFC6"
    :category :streak}

   {:id :perfect-session
    :name "Perfect Score"
    :description "Get every question right in a session"
    :icon "\uD83C\uDF1F"
    :category :achievement}

   {:id :ten-sessions
    :name "Dedicated Learner"
    :description "Complete 10 practice sessions"
    :icon "\uD83D\uDCDA"
    :category :milestone}

   {:id :fifty-sessions
    :name "Practice Makes Perfect"
    :description "Complete 50 practice sessions"
    :icon "\uD83C\uDF93"
    :category :milestone}

   {:id :all-skills
    :name "Well-Rounded"
    :description "Practice all 4 skills at least once"
    :icon "\uD83C\uDF0D"
    :category :achievement}

   {:id :xp-500
    :name "Rising Star"
    :description "Earn 500 total XP"
    :icon "\u2B50"
    :category :milestone}

   {:id :xp-2000
    :name "Shining Bright"
    :description "Earn 2000 total XP"
    :icon "\uD83C\uDF1F"
    :category :milestone}])

(defn check-badge-conditions
  "Check which badges should be awarded given current app state.
   Returns set of newly earned badge IDs."
  [db]
  (let [earned (get-in db [:gamification :badges] #{})
        total-xp (get-in db [:gamification :total-xp] 0)
        streak (get-in db [:gamification :streak :current] 0)
        plants (get-in db [:garden :plants])
        profiles (:skill-profiles db)
        total-sessions (reduce + (map #(:sessions-completed % 0) (vals profiles)))
        benchmark-done? (get-in db [:user :benchmark-completed?])
        skills-practiced (count (filter #(pos? (:sessions-completed % 0)) (vals profiles)))
        any-flowering? (some #(#{:flowering :blooming} (:stage %)) (vals plants))
        any-blooming? (some #(= :blooming (:stage %)) (vals plants))
        all-growing? (and (= 4 (count plants))
                          (every? #(#{:growing :flowering :blooming} (:stage %)) (vals plants)))
        had-perfect? (get-in db [:gamification :had-perfect-session?])
        conditions {:first-seed benchmark-done?
                    :perfect-session had-perfect?
                    :first-session (pos? total-sessions)
                    :first-bloom any-flowering?
                    :balanced-garden all-growing?
                    :full-bloom any-blooming?
                    :streak-3 (>= streak 3)
                    :streak-7 (>= streak 7)
                    :streak-14 (>= streak 14)
                    :streak-30 (>= streak 30)
                    :ten-sessions (>= total-sessions 10)
                    :fifty-sessions (>= total-sessions 50)
                    :all-skills (>= skills-practiced 4)
                    :xp-500 (>= total-xp 500)
                    :xp-2000 (>= total-xp 2000)}]
    ;; Return only newly earned badges
    (set (filter #(and (get conditions %) (not (contains? earned %)))
                 (keys conditions)))))
