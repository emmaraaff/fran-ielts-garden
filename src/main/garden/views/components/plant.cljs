(ns garden.views.components.plant)

(def stage-svg-paths
  {:seed      "/images/plants/seed.svg"
   :sprout    "/images/plants/sprout.svg"
   :growing   "/images/plants/growing.svg"
   :flowering "/images/plants/flowering.svg"
   :blooming  "/images/plants/blooming.svg"})

(defn plant-svg
  "Renders a plant at the given growth stage with health-based visual effects."
  [stage health]
  (let [svg-path (get stage-svg-paths stage "/images/plants/seed.svg")
        wilting? (< health 0.5)]
    [:img.plant-svg
     {:src svg-path
      :alt (str (name stage) " plant")
      :class (if wilting? "plant-svg--wilting" "plant-svg--healthy")
      :style {:filter (when (< health 0.8)
                        (str "saturate(" (+ 0.3 (* 0.7 health)) ")"))}}]))
