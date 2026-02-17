(ns garden.util.scoring
  (:require [garden.config :as config]))

(defn percentage-to-band
  "Convert a percentage score (0-100) to an approximate IELTS band score."
  [pct]
  (let [matching (filter #(<= (:min-pct %) pct) config/band-score-ranges)]
    (if (seq matching)
      (:band (last matching))
      4.0)))

(defn raw-to-band
  "Convert raw score (correct/total) to IELTS band."
  [correct total]
  (if (zero? total)
    4.0
    (percentage-to-band (* 100 (/ correct total)))))

(defn self-assessment-to-band
  "Convert self-assessment scores (map of criteria -> 1-9) to average band."
  [assessment]
  (if (empty? assessment)
    5.0
    (let [scores (vals assessment)
          avg (/ (reduce + scores) (count scores))]
      ;; Round to nearest 0.5
      (/ (Math/round (* avg 2)) 2.0))))

(defn calculate-overall-band
  "Calculate overall IELTS band from section scores (average, rounded to nearest 0.5)."
  [section-scores]
  (if (empty? section-scores)
    0
    (let [scores (vals section-scores)
          avg (/ (reduce + scores) (count scores))]
      (/ (Math/round (* avg 2)) 2.0))))

(defn band-to-growth-stage
  "Map a band score to an initial garden growth stage."
  [band]
  (cond
    (>= band 7.5) :flowering
    (>= band 6.5) :growing
    (>= band 5.5) :sprout
    :else :seed))

(defn xp-for-stage
  "Get the XP value for a growth stage (for initializing after benchmark)."
  [stage]
  (let [stage-info (first (filter #(= (:stage %) stage) config/growth-stages))]
    (:min-xp stage-info 0)))
