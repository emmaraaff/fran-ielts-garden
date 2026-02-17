(ns garden.util.adaptive)

(def difficulty-levels [:intermediate :upper-intermediate :advanced])

(defn next-difficulty
  "Determine the next difficulty level based on recent performance.
   If 2+ correct in a row at current level, suggest level up.
   If 2+ wrong in a row, suggest level down."
  [current-difficulty recent-results]
  (let [current-idx (.indexOf difficulty-levels current-difficulty)
        last-2 (take-last 2 recent-results)]
    (cond
      ;; Not enough data yet
      (< (count last-2) 2) current-difficulty
      ;; 2 correct in a row - level up
      (every? :correct? last-2)
      (let [next-idx (min (dec (count difficulty-levels)) (inc current-idx))]
        (nth difficulty-levels next-idx))
      ;; 2 wrong in a row - level down
      (not-any? :correct? last-2)
      (let [prev-idx (max 0 (dec current-idx))]
        (nth difficulty-levels prev-idx))
      ;; Mixed - stay at current
      :else current-difficulty)))

(defn estimate-band-from-history
  "Estimate IELTS band from session history for a skill."
  [sessions]
  (if (empty? sessions)
    5.0
    (let [recent (take-last 5 sessions)
          avg-pct (/ (reduce + (map #(/ (:correct %) (max 1 (:total %))) recent))
                     (count recent))
          ;; Map percentage to band (rough approximation)
          band (+ 4.0 (* 5.0 avg-pct))]
      ;; Round to nearest 0.5
      (/ (Math/round (* band 2)) 2.0))))
