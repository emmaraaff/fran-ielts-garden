(ns garden.content.benchmark)

(def reading-questions
  [{:id :br-1
    :difficulty :intermediate
    :passage "The concept of urban farming has gained significant momentum in recent decades. Cities around the world are transforming rooftops, abandoned lots, and even vertical surfaces into productive agricultural spaces. Proponents argue that urban farming reduces transportation costs and carbon emissions associated with food delivery, while providing communities with access to fresh produce. In Singapore, sky-high land prices have led innovators to develop sophisticated vertical farming systems that can produce leafy greens year-round in climate-controlled indoor environments. Critics, however, point out that urban farming cannot replace traditional agriculture at scale, noting that the energy requirements for indoor growing operations can be substantial."
    :questions [{:id :br-1-q1
                 :type :multiple-choice
                 :text "According to the passage, what is one advantage of urban farming?"
                 :options ["It completely eliminates the need for traditional agriculture"
                           "It reduces costs and emissions related to food transport"
                           "It is cheaper than all other forms of farming"
                           "It works best in countries with low land prices"]
                 :correct 1
                 :spanish-hint "Busca las ventajas mencionadas en la segunda oracion."}
                {:id :br-1-q2
                 :type :true-false-not-given
                 :text "Singapore developed vertical farming because of limited land availability."
                 :correct :true
                 :spanish-hint "'Sky-high land prices' indica precios muy altos de terrenos."}
                {:id :br-1-q3
                 :type :true-false-not-given
                 :text "Indoor farming uses less energy than traditional outdoor farming."
                 :correct :not-given
                 :spanish-hint "El texto dice que el consumo de energia puede ser 'substantial', pero no compara directamente."}]}

   {:id :br-2
    :difficulty :upper-intermediate
    :passage "The relationship between sleep and memory consolidation has been extensively studied by neuroscientists. During the deep stages of non-REM sleep, the brain appears to replay and strengthen neural connections formed during waking hours, effectively transferring information from short-term to long-term storage. Research conducted at several universities has demonstrated that participants who slept after learning new vocabulary retained approximately 20% more words than those who remained awake for an equivalent period. Interestingly, even brief naps of 20-30 minutes have been shown to enhance procedural memory, which governs skills like playing a musical instrument or typing. These findings have significant implications for educational practices, suggesting that study schedules should account for adequate sleep periods between learning sessions."
    :questions [{:id :br-2-q1
                 :type :multiple-choice
                 :text "What happens during deep non-REM sleep according to the passage?"
                 :options ["The brain creates entirely new neural connections"
                           "The brain replays and reinforces connections made while awake"
                           "Short-term memory is permanently erased"
                           "Procedural memory is transferred to other people"]
                 :correct 1
                 :spanish-hint "Lee la segunda oracion con cuidado - 'replays and strengthens'."}
                {:id :br-2-q2
                 :type :multiple-choice
                 :text "The passage suggests that educational practices should:"
                 :options ["Eliminate all napping during school hours"
                           "Focus only on procedural memory tasks"
                           "Include sufficient sleep time between study sessions"
                           "Require students to sleep for exactly 8 hours"]
                 :correct 2
                 :spanish-hint "Mira la ultima oracion del texto."}]}])

(def listening-questions
  [{:id :bl-1
    :difficulty :intermediate
    :transcript "Welcome to the Riverside Community Centre. I'd like to tell you about our upcoming schedule changes. Starting from the first of March, our opening hours will be extended. We'll now be open from seven in the morning until ten at night on weekdays. At weekends, we'll open at eight and close at nine. The swimming pool will be closed for maintenance during the first two weeks of March, but the gymnasium and tennis courts will remain available throughout. We're also introducing a new yoga class on Wednesday evenings at half past six. If you'd like to register, please visit the reception desk or our website."
    :questions [{:id :bl-1-q1
                 :type :multiple-choice
                 :text "What are the new weekday opening hours?"
                 :options ["7 AM to 9 PM"
                           "7 AM to 10 PM"
                           "8 AM to 10 PM"
                           "8 AM to 9 PM"]
                 :correct 1
                 :spanish-hint "Escucha los numeros: 'seven in the morning until ten at night'."}
                {:id :bl-1-q2
                 :type :true-false-not-given
                 :text "The swimming pool will be available during the first two weeks of March."
                 :correct :false
                 :spanish-hint "'Closed for maintenance' significa cerrado por mantenimiento."}
                {:id :bl-1-q3
                 :type :multiple-choice
                 :text "When is the new yoga class?"
                 :options ["Monday evenings at 6:00"
                           "Wednesday evenings at 6:30"
                           "Wednesday mornings at 7:30"
                           "Friday evenings at 6:30"]
                 :correct 1
                 :spanish-hint "'Half past six' = 6:30, 'Wednesday evenings'."}]}

   {:id :bl-2
    :difficulty :upper-intermediate
    :transcript "Good afternoon. Today I want to discuss the impact of remote working on urban planning. Before the pandemic, city centres were designed primarily around the needs of commuters. However, with approximately forty percent of office workers now working from home at least two days per week, urban planners are rethinking the purpose of city centres. Many former office buildings are being converted into residential spaces or mixed-use developments. Transport authorities are also adjusting their services, as peak-hour demand has decreased by roughly twenty-five percent compared to pre-pandemic levels. Some experts predict that within the next decade, we'll see a significant shift towards neighbourhood-based living, where people can access most services within a fifteen-minute walk from their homes."
    :questions [{:id :bl-2-q1
                 :type :multiple-choice
                 :text "What percentage of office workers now work from home at least partly?"
                 :options ["25%" "30%" "40%" "50%"]
                 :correct 2
                 :spanish-hint "Escucha 'approximately forty percent'."}
                {:id :bl-2-q2
                 :type :multiple-choice
                 :text "What is happening to former office buildings?"
                 :options ["They are being demolished"
                           "They are being converted to homes or mixed-use spaces"
                           "They are being expanded for more offices"
                           "They are being turned into parks"]
                 :correct 1
                 :spanish-hint "'Converted into residential spaces or mixed-use developments'."}]}])

(def writing-prompts
  [{:id :bw-1
    :task-type :task-2
    :difficulty :intermediate
    :prompt "Some people believe that the best way to learn a foreign language is to live in a country where that language is spoken. Others think that classroom learning is more effective. Discuss both views and give your own opinion."
    :key-vocab ["immersion" "acquisition" "fluency" "structured learning" "exposure"]
    :rubric {:task-achievement "Does your essay discuss BOTH views and give your opinion?"
             :coherence "Are your ideas organized into clear paragraphs with linking words?"
             :lexical-resource "Did you use a range of vocabulary, not just basic words?"
             :grammar "Did you use different sentence structures with few errors?"}}

   {:id :bw-2
    :task-type :task-1
    :difficulty :intermediate
    :prompt "The table below shows the percentage of students in three countries who used different types of technology for studying in 2015 and 2023. Summarise the information by selecting and reporting the main features.\n\n| Country | Laptops 2015 | Laptops 2023 | Tablets 2015 | Tablets 2023 | Smartphones 2015 | Smartphones 2023 |\n|---------|-------------|-------------|-------------|-------------|-----------------|------------------|\n| Japan   | 45%         | 62%         | 30%         | 55%         | 60%             | 92%              |\n| Brazil  | 25%         | 58%         | 15%         | 48%         | 70%             | 95%              |\n| Germany | 55%         | 65%         | 25%         | 42%         | 50%             | 88%              |"
    :key-vocab ["increase" "percentage" "significantly" "comparison" "overall trend"]
    :rubric {:task-achievement "Did you describe the main trends and make comparisons?"
             :coherence "Did you organize the data logically (by country or device type)?"
             :lexical-resource "Did you use varied language to describe changes and comparisons?"
             :grammar "Did you use past tense and comparison structures accurately?"}}])

(def speaking-prompts
  [{:id :bs-1
    :difficulty :intermediate
    :part 1
    :questions ["What do you do in your free time?"
                "Do you prefer indoor or outdoor activities? Why?"
                "Has your daily routine changed much in the past few years?"]}

   {:id :bs-2
    :difficulty :intermediate
    :part 2
    :cue-card "Describe a skill you would like to learn. You should say:\n- What the skill is\n- Why you want to learn it\n- How you would learn it\n- And explain why this skill would be useful to you"
    :prep-time-seconds 60
    :speaking-time-seconds 120}

   {:id :bs-3
    :difficulty :upper-intermediate
    :part 3
    :questions ["Do you think it is more important to have practical skills or academic knowledge?"
                "How has technology changed the way people learn new skills?"]}])

;; Benchmark section order
(def sections [:reading :listening :writing :speaking])

(defn get-section-content [section]
  (case section
    :reading   reading-questions
    :listening listening-questions
    :writing   writing-prompts
    :speaking  speaking-prompts
    []))
