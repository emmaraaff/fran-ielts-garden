(ns garden.util.time)

(defn format-ms
  "Format milliseconds as mm:ss string."
  [ms]
  (let [total-seconds (max 0 (Math/floor (/ ms 1000)))
        minutes (Math/floor (/ total-seconds 60))
        seconds (mod total-seconds 60)]
    (str (when (< minutes 10) "0") minutes
         ":"
         (when (< seconds 10) "0") seconds)))

(defn today-date-str
  "Get today's date as YYYY-MM-DD string."
  []
  (let [d (js/Date.)]
    (str (.getFullYear d)
         "-"
         (let [m (inc (.getMonth d))]
           (if (< m 10) (str "0" m) (str m)))
         "-"
         (let [day (.getDate d)]
           (if (< day 10) (str "0" day) (str day))))))

(defn days-between
  "Calculate days between two YYYY-MM-DD date strings."
  [date1 date2]
  (let [d1 (.getTime (js/Date. date1))
        d2 (.getTime (js/Date. date2))]
    (Math/abs (Math/floor (/ (- d2 d1) 86400000)))))

(defn consecutive-day?
  "Check if date2 is exactly one day after date1 (YYYY-MM-DD strings)."
  [date1 date2]
  (= 1 (days-between date1 date2)))
