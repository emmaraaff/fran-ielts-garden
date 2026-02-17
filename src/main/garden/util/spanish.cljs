(ns garden.util.spanish)

;; Common English-Spanish cognates (words that look/sound similar)
(def cognates
  #{"important" "animal" "culture" "museum" "natural" "environment"
    "technology" "education" "transport" "information" "tradition"
    "community" "economy" "university" "hospital" "restaurant"
    "problem" "solution" "situation" "population" "organization"
    "significant" "essential" "fundamental" "professional" "international"
    "urban" "rural" "industrial" "commercial" "residential"
    "energy" "structure" "architecture" "temperature" "atmosphere"
    "participate" "communicate" "investigate" "demonstrate" "contribute"
    "approximately" "consequently" "essentially" "particularly" "considerably"})

;; False friends - words that look similar but mean different things
(def false-friends
  [{:english "actually" :spanish-looks-like "actualmente"
    :spanish-meaning "currently/nowadays" :correct-spanish "en realidad/de hecho"
    :example "I actually enjoy studying English. (= de hecho me gusta)"
    :quiz-sentence "I ___ prefer tea to coffee." :quiz-answer "actually" :quiz-trap "actualmente"}
   {:english "eventually" :spanish-looks-like "eventualmente"
    :spanish-meaning "occasionally" :correct-spanish "finalmente/con el tiempo"
    :example "She eventually passed the IELTS. (= finalmente aprobo)"
    :quiz-sentence "She ___ got the job after many interviews." :quiz-answer "eventually" :quiz-trap "eventualmente"}
   {:english "sensible" :spanish-looks-like "sensible"
    :spanish-meaning "sensitive" :correct-spanish "sensato/razonable"
    :example "It's sensible to prepare well. (= es sensato prepararse bien)"
    :quiz-sentence "It's ___ to bring an umbrella today." :quiz-answer "sensible" :quiz-trap "sensitive"}
   {:english "fabric" :spanish-looks-like "fabrica"
    :spanish-meaning "factory" :correct-spanish "tela/tejido"
    :example "The fabric is made of cotton. (= la tela es de algodon)"
    :quiz-sentence "The ___ of this shirt is very soft." :quiz-answer "fabric" :quiz-trap "factory"}
   {:english "attend" :spanish-looks-like "atender"
    :spanish-meaning "to serve/help" :correct-spanish "asistir a"
    :example "I attend classes every day. (= asisto a clases)"
    :quiz-sentence "I need to ___ a meeting at 3pm." :quiz-answer "attend" :quiz-trap "assist"}
   {:english "assist" :spanish-looks-like "asistir"
    :spanish-meaning "to attend" :correct-spanish "ayudar"
    :example "Can you assist me? (= puedes ayudarme?)"
    :quiz-sentence "Can you ___ me with this heavy box?" :quiz-answer "assist" :quiz-trap "attend"}
   {:english "embarrassed" :spanish-looks-like "embarazada"
    :spanish-meaning "pregnant" :correct-spanish "avergonzado/a"
    :example "I felt embarrassed. (= me senti avergonzada)"
    :quiz-sentence "She felt ___ when she forgot his name." :quiz-answer "embarrassed" :quiz-trap "pregnant"}
   {:english "success" :spanish-looks-like "suceso"
    :spanish-meaning "event/occurrence" :correct-spanish "exito"
    :example "Hard work leads to success. (= el trabajo duro lleva al exito)"
    :quiz-sentence "Her business was a great ___." :quiz-answer "success" :quiz-trap "event"}
   {:english "library" :spanish-looks-like "libreria"
    :spanish-meaning "bookshop" :correct-spanish "biblioteca"
    :example "I study at the library. (= estudio en la biblioteca)"
    :quiz-sentence "I borrowed three books from the ___." :quiz-answer "library" :quiz-trap "bookshop"}
   {:english "realize" :spanish-looks-like "realizar"
    :spanish-meaning "to carry out/do" :correct-spanish "darse cuenta"
    :example "I realize now it was wrong. (= ahora me doy cuenta)"
    :quiz-sentence "I didn't ___ it was so late." :quiz-answer "realize" :quiz-trap "carry out"}
   {:english "carpet" :spanish-looks-like "carpeta"
    :spanish-meaning "folder" :correct-spanish "alfombra"
    :example "The carpet in the living room is blue. (= la alfombra es azul)"
    :quiz-sentence "We need to clean the ___ before the guests arrive." :quiz-answer "carpet" :quiz-trap "folder"}
   {:english "introduce" :spanish-looks-like "introducir"
    :spanish-meaning "to insert/put in" :correct-spanish "presentar"
    :example "Let me introduce my friend. (= dejame presentar a mi amigo)"
    :quiz-sentence "Let me ___ you to my colleague." :quiz-answer "introduce" :quiz-trap "insert"}
   {:english "lecture" :spanish-looks-like "lectura"
    :spanish-meaning "reading" :correct-spanish "conferencia/clase magistral"
    :example "The lecture on history was fascinating. (= la conferencia fue fascinante)"
    :quiz-sentence "The professor gave an interesting ___ on climate change." :quiz-answer "lecture" :quiz-trap "reading"}
   {:english "record" :spanish-looks-like "recordar"
    :spanish-meaning "to remember" :correct-spanish "registro/grabar"
    :example "Can you record this conversation? (= puedes grabar esta conversacion?)"
    :quiz-sentence "Press the button to ___ your voice." :quiz-answer "record" :quiz-trap "remember"}
   {:english "sympathetic" :spanish-looks-like "simpatico"
    :spanish-meaning "nice/likeable" :correct-spanish "comprensivo/compasivo"
    :example "She was very sympathetic about my problem. (= fue muy comprensiva)"
    :quiz-sentence "The teacher was very ___ when I explained why I was late." :quiz-answer "sympathetic" :quiz-trap "nice"}
   {:english "argument" :spanish-looks-like "argumento"
    :spanish-meaning "plot (of a story)" :correct-spanish "discusion/pelea"
    :example "They had a terrible argument. (= tuvieron una discusion terrible)"
    :quiz-sentence "The couple had a loud ___ about money." :quiz-answer "argument" :quiz-trap "plot"}
   {:english "pretend" :spanish-looks-like "pretender"
    :spanish-meaning "to intend/aim" :correct-spanish "fingir/hacer como si"
    :example "Don't pretend you didn't hear me! (= no finjas que no me escuchaste)"
    :quiz-sentence "Children love to ___ they are superheroes." :quiz-answer "pretend" :quiz-trap "intend"}
   {:english "exit" :spanish-looks-like "exito"
    :spanish-meaning "success" :correct-spanish "salida"
    :example "The exit is on your left. (= la salida esta a tu izquierda)"
    :quiz-sentence "Please use the emergency ___ in case of fire." :quiz-answer "exit" :quiz-trap "success"}
   {:english "resume" :spanish-looks-like "resumen"
    :spanish-meaning "summary" :correct-spanish "reanudar/currículum"
    :example "Let's resume the meeting after lunch. (= reanudemos la reunion)"
    :quiz-sentence "We will ___ the class after the break." :quiz-answer "resume" :quiz-trap "summarise"}
   {:english "conductor" :spanish-looks-like "conductor"
    :spanish-meaning "driver" :correct-spanish "director de orquesta"
    :example "The conductor led the orchestra brilliantly. (= el director dirigio la orquesta)"
    :quiz-sentence "The ___ raised his baton and the music began." :quiz-answer "conductor" :quiz-trap "driver"}])

;; Pronunciation challenges for Spanish speakers
(def pronunciation-guides
  [{:phoneme "/\u03B8/" :sounds-like "th (as in think)"
    :spanish-error "Saying /s/ or /t/ instead"
    :tip "Put your tongue between your teeth and blow air gently."
    :practice-words ["think" "three" "through" "month" "both" "health"]}
   {:phoneme "/v/" :sounds-like "v (as in very)"
    :spanish-error "Saying /b/ instead (Spanish v and b sound the same)"
    :tip "Bite your lower lip gently and vibrate. It's NOT the same as 'b'."
    :practice-words ["very" "have" "give" "live" "over" "every"]}
   {:phoneme "/\u0283/" :sounds-like "sh (as in ship)"
    :spanish-error "Saying /t\u0283/ (ch) instead"
    :tip "Round your lips and push air through. No tongue tap. Longer than 'ch'."
    :practice-words ["ship" "sure" "should" "English" "nation" "special"]}
   {:phoneme "/d\u0292/" :sounds-like "j (as in just)"
    :spanish-error "Saying /j/ (Spanish j/h sound) or /y/"
    :tip "Touch your tongue to the roof of your mouth and release with vibration."
    :practice-words ["just" "job" "judge" "large" "general" "language"]}
   {:phoneme "/\u026A/" :sounds-like "short i (as in sit)"
    :spanish-error "Saying /i:/ (Spanish i is always long)"
    :tip "Relax your tongue and mouth. It's shorter and more relaxed than Spanish 'i'."
    :practice-words ["sit" "bit" "ship" "live" "will" "this"]}
   {:phoneme "/\u00E6/" :sounds-like "a (as in cat)"
    :spanish-error "Saying /a/ (Spanish a) - not open enough"
    :tip "Open your mouth wider than Spanish 'a' and spread your lips slightly."
    :practice-words ["cat" "bad" "man" "have" "that" "family"]}])

;; Grammar interference patterns
(def grammar-patterns
  [{:area "Present Perfect vs Simple Past"
    :spanish-pattern "I live here since 2020"
    :english-correct "I have lived here since 2020"
    :explanation "Spanish uses present tense for actions that started in the past and continue. English requires present perfect with 'since' and 'for'."
    :examples ["I have worked here for three years." "She has known him since 2019."]}
   {:area "Articles (a/the/zero)"
    :spanish-pattern "The education is important"
    :english-correct "Education is important"
    :explanation "Spanish uses articles with abstract nouns more often than English. In English, we don't use 'the' with general/abstract concepts."
    :examples ["Life is beautiful." "Technology has changed society." "Music makes people happy."]}
   {:area "Subject Pronouns"
    :spanish-pattern "Is raining"
    :english-correct "It is raining"
    :explanation "Spanish drops subject pronouns (llueve). English always requires a subject, even 'it' for weather."
    :examples ["It is important to study." "It seems difficult." "It takes time to learn."]}
   {:area "Adjective Order"
    :spanish-pattern "A house big and red"
    :english-correct "A big red house"
    :explanation "Spanish puts adjectives after nouns. English puts them before, in a specific order: size-age-color-origin-material."
    :examples ["A beautiful old stone house." "An interesting new approach."]}
   {:area "Preposition Differences"
    :spanish-pattern "I depend of you / I dream with you"
    :english-correct "I depend on you / I dream about you"
    :explanation "Spanish and English use different prepositions with many verbs. These must be learned individually."
    :examples ["depend on" "consist of" "interested in" "good at" "listen to" "wait for"]}])

(defn is-cognate?
  "Check if a word is a known Spanish-English cognate."
  [word]
  (when word
    (contains? cognates (.toLowerCase (str word)))))

(defn get-false-friend
  "Look up a false friend by English word."
  [word]
  (when word
    (let [w (.toLowerCase (str word))]
      (first (filter #(= (.toLowerCase (:english %)) w) false-friends)))))

(defn random-false-friends-quiz
  "Get n random false friends for quiz mode."
  [n]
  (take n (shuffle false-friends)))

(defn random-grammar-tip
  "Get a random grammar tip."
  []
  (rand-nth grammar-patterns))

(defn random-pronunciation-tip
  "Get a random pronunciation guide."
  []
  (rand-nth pronunciation-guides))

(defn get-daily-tip
  "Get a tip of the day cycling through false friends, grammar, pronunciation.
   Uses quot to index independently within each category."
  [day-number]
  (let [tip-type (mod day-number 3)
        cycle-idx (quot day-number 3)]
    (case tip-type
      0 {:type :false-friend :content (nth false-friends (mod cycle-idx (count false-friends)))}
      1 {:type :grammar :content (nth grammar-patterns (mod cycle-idx (count grammar-patterns)))}
      2 {:type :pronunciation :content (nth pronunciation-guides (mod cycle-idx (count pronunciation-guides)))})))
