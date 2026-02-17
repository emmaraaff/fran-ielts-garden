(ns garden.util.content)

(defn filter-by-difficulty
  "Filter content items by difficulty level."
  [items difficulty]
  (filter #(= (:difficulty %) difficulty) items))

(defn exclude-seen
  "Remove items whose IDs are in the seen set."
  [items seen-set]
  (remove #(contains? seen-set (:id %)) items))

(defn pick-random
  "Take n random items from a collection."
  [n coll]
  (let [v (vec coll)]
    (if (<= (count v) n)
      v
      (take n (shuffle v)))))

(defn select-exercises
  "Select n exercises for a practice session, preferring unseen content."
  [all-content seen-set difficulty n]
  (let [by-diff (filter-by-difficulty all-content difficulty)
        unseen (exclude-seen by-diff seen-set)]
    (if (>= (count unseen) n)
      (pick-random n unseen)
      ;; If not enough unseen, mix in some seen content
      (let [unseen-vec (vec unseen)
            remaining (- n (count unseen-vec))
            seen-items (pick-random remaining (exclude-seen by-diff (set (map :id unseen-vec))))]
        (shuffle (into unseen-vec seen-items))))))

(defn flatten-questions
  "Extract all questions from passages/exercises, attaching parent context."
  [items context-key]
  (mapcat (fn [item]
            (map #(assoc % :parent-id (:id item)
                           :parent-context (get item context-key))
                 (:questions item)))
          items))
