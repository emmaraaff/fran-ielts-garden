(ns garden.content.writing)

(def prompts
  [{:id :writing-001
    :title "Internet Usage by Country"
    :difficulty :intermediate
    :task-type :task-1
    :topic "Technology"
    :prompt "The bar chart below shows internet usage rates in five countries for the years 2010 and 2020. Summarise the information by selecting and reporting the main features, and make comparisons where relevant."
    :data-description "The bar chart shows internet usage rates (%) in five countries for 2010 and 2020.\n\nUSA: 2010: 74%, 2020: 90%\nUK: 2010: 82%, 2020: 95%\nBrazil: 2010: 41%, 2020: 81%\nIndia: 2010: 8%, 2020: 50%\nNigeria: 2010: 24%, 2020: 73%"
    :min-words 150
    :key-vocab ["rate" "percentage" "significantly" "whereas" "compared to" "dramatic increase"]
    :template "[Opening: Paraphrase what the chart shows]\n\n[Overview: 2 key trends you notice]\n\n[Body 1: Countries with highest rates - compare USA and UK]\n[Include specific data]\n\n[Body 2: Countries with largest growth - compare Brazil, India, Nigeria]\n[Include specific data]"
    :phrase-bank [{:category "Describing Data"
                   :phrases ["The bar chart illustrates..." "According to the data..." "As can be seen from the chart..."]}
                  {:category "Comparing"
                   :phrases ["In comparison with..." "While X showed..., Y demonstrated..." "Similarly,..." "By contrast,..."]}
                  {:category "Describing Change"
                   :phrases ["increased dramatically from X to Y" "rose significantly" "saw a substantial growth of" "experienced a sharp rise"]}
                  {:category "Overview Language"
                   :phrases ["Overall, it is clear that..." "The most notable trend is..." "In general,..."]}]
    :self-assessment [{:criterion "Task Achievement" :descriptors {:high "Covers all key features with relevant comparisons and clear overview" :mid "Covers main features but some comparisons missing" :low "Misses key features or lacks an overview"}}
                      {:criterion "Coherence & Cohesion" :descriptors {:high "Well-organised with clear paragraphing and linking" :mid "Generally organised but some linking issues" :low "Lacks clear organisation or paragraphing"}}
                      {:criterion "Lexical Resource" :descriptors {:high "Uses varied vocabulary accurately to describe data" :mid "Adequate vocabulary with some repetition" :low "Limited vocabulary, frequent repetition"}}
                      {:criterion "Grammar Range" :descriptors {:high "Uses complex structures accurately" :mid "Mix of simple and complex sentences with some errors" :low "Mostly simple sentences with frequent errors"}}]}

   {:id :writing-002
    :title "Population Growth Trends"
    :difficulty :intermediate
    :task-type :task-1
    :topic "Demographics"
    :prompt "The line graph below shows the population of four cities from 1980 to 2020. Summarise the information by selecting and reporting the main features, and make comparisons where relevant."
    :data-description "The line graph shows the population (in millions) of four cities from 1980 to 2020.\n\nTokyo: 1980: 28M, 1990: 33M, 2000: 34M, 2010: 36M, 2020: 37M\nMexico City: 1980: 13M, 1990: 15M, 2000: 18M, 2010: 20M, 2020: 22M\nLagos: 1980: 3M, 1990: 5M, 2000: 8M, 2010: 11M, 2020: 15M\nLondon: 1980: 7M, 1990: 7M, 2000: 7M, 2010: 8M, 2020: 9M"
    :min-words 150
    :key-vocab ["steadily" "gradually" "remained stable" "rapid growth" "overtook" "approximately"]
    :template "[Opening: Paraphrase what the graph shows]\n\n[Overview: State 2 main trends]\n\n[Body 1: Describe Tokyo and Mexico City trends with data]\n\n[Body 2: Describe Lagos and London trends with data]"
    :phrase-bank [{:category "Describing Trends"
                   :phrases ["showed a steady increase" "grew rapidly from X to Y" "remained relatively stable" "experienced gradual growth"]}
                  {:category "Time References"
                   :phrases ["Over the period shown..." "Between 1980 and 2020..." "By 2020..." "During the first decade..."]}
                  {:category "Comparing"
                   :phrases ["The most dramatic change was in..." "Unlike X, Y showed..." "X and Y followed a similar pattern"]}]
    :self-assessment [{:criterion "Task Achievement" :descriptors {:high "All key features and trends clearly described with data" :mid "Main trends identified but some data missing" :low "Incomplete description of trends"}}
                      {:criterion "Coherence & Cohesion" :descriptors {:high "Logical progression with smooth transitions" :mid "Generally clear but some abrupt transitions" :low "Difficult to follow the organisation"}}
                      {:criterion "Lexical Resource" :descriptors {:high "Wide range of trend vocabulary used accurately" :mid "Adequate vocabulary but some imprecision" :low "Limited range, repetitive language"}}
                      {:criterion "Grammar Range" :descriptors {:high "Accurate use of past tenses and comparatives" :mid "Generally correct with occasional errors" :low "Frequent grammatical errors"}}]}

   {:id :writing-003
    :title "Household Expenditure"
    :difficulty :upper-intermediate
    :task-type :task-1
    :topic "Economics"
    :prompt "The pie charts below show the average household expenditure in a European country in 2000 and 2020. Summarise the information by selecting and reporting the main features, and make comparisons where relevant."
    :data-description "Two pie charts showing average household expenditure (%).\n\n2000:\nHousing: 32%\nFood: 25%\nTransport: 15%\nEntertainment: 8%\nClothing: 10%\nOther: 10%\n\n2020:\nHousing: 38%\nFood: 18%\nTransport: 14%\nEntertainment: 12%\nClothing: 6%\nOther: 12%"
    :min-words 150
    :key-vocab ["proportion" "accounted for" "the largest share" "declined" "marginally" "expenditure"]
    :template "[Opening: Paraphrase the chart description]\n\n[Overview: 2 main changes between 2000 and 2020]\n\n[Body 1: Categories that increased - housing, entertainment]\n[Use precise figures]\n\n[Body 2: Categories that decreased - food, clothing]\n[Use precise figures]\n\n[Optional: Categories that stayed similar - transport]"
    :phrase-bank [{:category "Proportions"
                   :phrases ["accounted for X percent" "represented the largest share at" "comprised roughly" "made up approximately"]}
                  {:category "Changes"
                   :phrases ["rose from X% to Y%" "fell by X percentage points" "saw a slight decrease" "increased marginally"]}
                  {:category "Comparing Periods"
                   :phrases ["In 2000..., whereas by 2020..." "Compared to 2000, the 2020 figures show..." "The most significant change was in..."]}]
    :self-assessment [{:criterion "Task Achievement" :descriptors {:high "Both charts fully compared with all key changes highlighted" :mid "Main changes described but some comparisons incomplete" :low "Only describes one chart or misses major changes"}}
                      {:criterion "Coherence & Cohesion" :descriptors {:high "Well-structured comparison with effective linking" :mid "Reasonable structure but transitions could be smoother" :low "Lacks clear comparative structure"}}
                      {:criterion "Lexical Resource" :descriptors {:high "Precise vocabulary for proportions and changes" :mid "Adequate but sometimes imprecise" :low "Very basic vocabulary, frequent inaccuracies"}}
                      {:criterion "Grammar Range" :descriptors {:high "Accurate use of comparison structures and passive voice" :mid "Some errors in complex structures" :low "Limited to simple sentence patterns"}}]}

   {:id :writing-004
    :title "Water Purification Process"
    :difficulty :upper-intermediate
    :task-type :task-1
    :topic "Science"
    :prompt "The diagram below shows the process of purifying water for drinking. Summarise the information by selecting and reporting the main features, and make comparisons where relevant."
    :data-description "Water purification process (6 stages):\n\n1. Collection: Raw water is pumped from a river or reservoir into a treatment plant.\n2. Screening: Large debris (leaves, sticks, plastic) is removed by passing water through metal screens.\n3. Coagulation: Chemicals (aluminium sulfate) are added to make small particles clump together into larger 'flocs.'\n4. Sedimentation: Water sits in settling tanks for 2-4 hours. Heavy flocs sink to the bottom and are removed.\n5. Filtration: Water passes through layers of sand, gravel, and activated carbon to remove remaining particles.\n6. Disinfection: Chlorine is added to kill bacteria. Water is stored in covered reservoirs before distribution to homes."
    :min-words 150
    :key-vocab ["subsequently" "the first stage involves" "following this" "is then" "prior to" "ultimately"]
    :template "[Opening: Paraphrase what the diagram shows]\n\n[Overview: State total number of stages and the overall purpose]\n\n[Body 1: First three stages - collection, screening, coagulation]\n[Use sequencing language]\n\n[Body 2: Final three stages - sedimentation, filtration, disinfection]\n[Describe the end product]"
    :phrase-bank [{:category "Sequencing"
                   :phrases ["The process begins with..." "In the first/next stage..." "Subsequently,..." "Following this,..." "Finally,..."]}
                  {:category "Passive Voice"
                   :phrases ["Water is pumped from..." "Chemicals are added to..." "Particles are removed by..." "The water is stored in..."]}
                  {:category "Purpose"
                   :phrases ["in order to..." "so that..." "with the aim of..." "This ensures that..."]}]
    :self-assessment [{:criterion "Task Achievement" :descriptors {:high "All stages described clearly with accurate sequencing" :mid "Most stages covered but some details missing" :low "Stages unclear or out of order"}}
                      {:criterion "Coherence & Cohesion" :descriptors {:high "Excellent use of sequencing words, logical flow" :mid "Generally sequential but some jumps" :low "Difficult to follow the process order"}}
                      {:criterion "Lexical Resource" :descriptors {:high "Good range of process vocabulary and paraphrasing" :mid "Adequate but relies heavily on words from the diagram" :low "Copies directly from the diagram description"}}
                      {:criterion "Grammar Range" :descriptors {:high "Effective use of passive voice and complex sentences" :mid "Mostly passive but some awkward constructions" :low "Struggles with passive voice"}}]}

   {:id :writing-005
    :title "Town Development Map"
    :difficulty :advanced
    :task-type :task-1
    :topic "Urban Planning"
    :prompt "The two maps below show the town of Millford in 1990 and 2020. Summarise the information by selecting and reporting the main features, and make comparisons where relevant."
    :data-description "Map comparison of Millford:\n\n1990:\n- Town centre: small market square with shops around it\n- North: farmland and a river running east to west\n- East: a primary school and residential houses\n- South: a railway station and industrial area (factories)\n- West: woodland and a country road\n\n2020:\n- Town centre: expanded shopping centre replaced market square, new car park added\n- North: farmland converted to a housing estate, new bridge over river\n- East: school expanded, new secondary school built, more housing\n- South: railway station modernised, factories demolished and replaced by a business park\n- West: half the woodland cleared for a sports complex, ring road built"
    :min-words 150
    :key-vocab ["was replaced by" "was converted into" "was demolished" "was constructed" "underwent significant changes" "remained unchanged"]
    :template "[Opening: Paraphrase what the maps show]\n\n[Overview: 2 most significant overall changes]\n\n[Body 1: Changes to the north and east of town]\n[Compare 1990 vs 2020]\n\n[Body 2: Changes to the south and west of town]\n[Compare 1990 vs 2020]"
    :phrase-bank [{:category "Describing Change"
                   :phrases ["was transformed from X into Y" "was replaced by" "underwent significant development" "was converted into"]}
                  {:category "Location"
                   :phrases ["to the north of the town" "in the eastern part" "adjacent to" "on the outskirts of"]}
                  {:category "Comparing Time Periods"
                   :phrases ["By 2020,... had been replaced by..." "Where X once stood, Y was built" "The area previously used for X became..."]}]
    :self-assessment [{:criterion "Task Achievement" :descriptors {:high "All major changes clearly described with accurate location" :mid "Main changes covered but some areas overlooked" :low "Incomplete or inaccurate description of changes"}}
                      {:criterion "Coherence & Cohesion" :descriptors {:high "Well-organised by area or theme with smooth transitions" :mid "Generally organised but some areas mixed together" :low "Lacks clear organisational pattern"}}
                      {:criterion "Lexical Resource" :descriptors {:high "Varied vocabulary for describing changes and locations" :mid "Adequate but repetitive" :low "Very limited range of change vocabulary"}}
                      {:criterion "Grammar Range" :descriptors {:high "Accurate passive voice, past tenses, and complex structures" :mid "Some errors in passive or past perfect constructions" :low "Significant grammatical inaccuracies"}}]}

   {:id :writing-006
    :title "Should University Education Be Free?"
    :difficulty :intermediate
    :task-type :task-2
    :topic "Education"
    :prompt "Some people believe that university education should be free for everyone, while others argue that students should pay for their own education.\n\nDiscuss both views and give your own opinion."
    :data-description nil
    :min-words 250
    :key-vocab ["tuition fees" "accessible" "taxpayer" "graduate" "subsidise" "investment" "inequality" "workforce"]
    :template "[Introduction: Paraphrase the question and state your position]\n\n[Body 1: Arguments for free university education]\n[Give 2 reasons with examples]\n\n[Body 2: Arguments against free education]\n[Give 2 reasons with examples]\n\n[Conclusion: Restate your opinion with a final thought]"
    :phrase-bank [{:category "Stating Opinion"
                   :phrases ["In my view,..." "I firmly believe that..." "From my perspective,..." "While I understand both sides, I believe..."]}
                  {:category "Presenting Arguments"
                   :phrases ["One compelling argument is that..." "Proponents of this view argue that..." "A strong case can be made that..."]}
                  {:category "Contrasting Views"
                   :phrases ["On the other hand,..." "However, opponents argue that..." "Conversely,..." "Nevertheless,..."]}
                  {:category "Giving Examples"
                   :phrases ["For instance,..." "A clear example of this is..." "This is evidenced by..." "Countries such as X demonstrate..."]}
                  {:category "Concluding"
                   :phrases ["In conclusion,..." "To sum up,..." "All things considered,..." "Ultimately,..."]}]
    :self-assessment [{:criterion "Task Achievement" :descriptors {:high "Both views fully discussed with clear personal opinion throughout" :mid "Both views addressed but opinion unclear or underdeveloped" :low "Only one view discussed or no clear opinion"}}
                      {:criterion "Coherence & Cohesion" :descriptors {:high "Clear paragraphing, logical argument progression, effective linking" :mid "Reasonable structure but some ideas feel disconnected" :low "Lacks paragraph structure or logical flow"}}
                      {:criterion "Lexical Resource" :descriptors {:high "Wide range of topic vocabulary used naturally" :mid "Adequate vocabulary with occasional errors" :low "Limited vocabulary, frequent word choice errors"}}
                      {:criterion "Grammar Range" :descriptors {:high "Complex structures used accurately (conditionals, relative clauses)" :mid "Mix of structures with some errors that don't impede meaning" :low "Mostly simple sentences, frequent errors"}}]}

   {:id :writing-007
    :title "Social Media: Advantages and Disadvantages"
    :difficulty :intermediate
    :task-type :task-2
    :topic "Technology"
    :prompt "Social media platforms have become an essential part of daily life for many people.\n\nWhat are the advantages and disadvantages of social media? Give reasons for your answer and include any relevant examples."
    :data-description nil
    :min-words 250
    :key-vocab ["connectivity" "isolation" "misinformation" "platform" "privacy" "wellbeing" "addiction" "awareness"]
    :template "[Introduction: Introduce the topic and outline your essay]\n\n[Body 1: Advantages of social media - 2-3 points]\n[Support each with explanation or example]\n\n[Body 2: Disadvantages of social media - 2-3 points]\n[Support each with explanation or example]\n\n[Conclusion: Balanced summary and final thought]"
    :phrase-bank [{:category "Advantages"
                   :phrases ["One significant benefit is..." "A key advantage is that..." "Social media enables people to..."]}
                  {:category "Disadvantages"
                   :phrases ["A major drawback is..." "One concerning aspect is..." "Critics point out that..."]}
                  {:category "Examples"
                   :phrases ["For example, platforms like X allow..." "This is illustrated by..." "Research has shown that..."]}
                  {:category "Balancing"
                   :phrases ["While there are clear benefits, the drawbacks cannot be ignored" "Despite these advantages,..." "On balance,..."]}]
    :self-assessment [{:criterion "Task Achievement" :descriptors {:high "Both advantages and disadvantages fully explored with examples" :mid "Both sides covered but examples or detail lacking" :low "Heavily weighted to one side or lacking examples"}}
                      {:criterion "Coherence & Cohesion" :descriptors {:high "Well-organised paragraphs with clear topic sentences" :mid "Generally organised but transitions need improvement" :low "Ideas are jumbled within paragraphs"}}
                      {:criterion "Lexical Resource" :descriptors {:high "Precise topic vocabulary, good use of collocations" :mid "Reasonable range but some awkward word choices" :low "Repetitive or inappropriate vocabulary"}}
                      {:criterion "Grammar Range" :descriptors {:high "Varied structures used accurately" :mid "Some variety but errors in complex sentences" :low "Limited range with noticeable errors"}}]}

   {:id :writing-008
    :title "Technology and Creativity"
    :difficulty :upper-intermediate
    :task-type :task-2
    :topic "Technology"
    :prompt "Some people argue that technology is making people less creative because everything is available online and there is no need to think independently.\n\nTo what extent do you agree or disagree?"
    :data-description nil
    :min-words 250
    :key-vocab ["innovation" "stifle" "inspire" "originality" "critical thinking" "passive consumption" "digital tools" "collaboration"]
    :template "[Introduction: Paraphrase and state your position clearly]\n\n[Body 1: Your main argument - with 2 supporting points]\n[Develop each with reasoning and examples]\n\n[Body 2: Acknowledge the counterargument]\n[Then explain why your position is stronger]\n\n[Conclusion: Summarise your view]"
    :phrase-bank [{:category "Agreeing"
                   :phrases ["There is considerable truth in the argument that..." "It is undeniable that..." "Evidence supports the view that..."]}
                  {:category "Disagreeing"
                   :phrases ["I would argue that this view is overly simplistic" "This perspective fails to consider..." "On the contrary,..."]}
                  {:category "Developing Ideas"
                   :phrases ["This is because..." "As a consequence,..." "What this means in practice is..." "To illustrate this point,..."]}
                  {:category "Conceding"
                   :phrases ["Admittedly,..." "It is true that, to some extent,..." "While there is some validity to this concern,..."]}]
    :self-assessment [{:criterion "Task Achievement" :descriptors {:high "Clear position maintained throughout with well-developed arguments" :mid "Position stated but not consistently supported" :low "Position unclear or arguments underdeveloped"}}
                      {:criterion "Coherence & Cohesion" :descriptors {:high "Sophisticated paragraph structure with effective cohesive devices" :mid "Adequate structure but cohesion sometimes weak" :low "Poor paragraph structure, ideas unclear"}}
                      {:criterion "Lexical Resource" :descriptors {:high "Precise, varied vocabulary with good collocations" :mid "Adequate range but some imprecision" :low "Limited or inaccurate vocabulary"}}
                      {:criterion "Grammar Range" :descriptors {:high "Wide range of structures used flexibly and accurately" :mid "Good range but errors in complex structures" :low "Limited range, many errors"}}]}

   {:id :writing-009
    :title "Government Action on Climate Change"
    :difficulty :advanced
    :task-type :task-2
    :topic "Environment"
    :prompt "Climate change is one of the greatest challenges facing humanity today. Some believe that governments should take the primary responsibility for addressing this issue, while others argue that individuals and businesses must also play a significant role.\n\nDiscuss both views and give your own opinion."
    :data-description nil
    :min-words 250
    :key-vocab ["legislation" "carbon footprint" "renewable energy" "sustainability" "accountability" "incentive" "infrastructure" "collective action"]
    :template "[Introduction: Paraphrase and preview your discussion]\n\n[Body 1: The case for government responsibility]\n[2-3 developed points with evidence]\n\n[Body 2: The case for individual and business responsibility]\n[2-3 developed points with evidence]\n\n[Body 3 (optional): Your synthesis - how both work together]\n\n[Conclusion: Your clear opinion]"
    :phrase-bank [{:category "Government Role"
                   :phrases ["Governments have the power to enact legislation..." "Only state-level intervention can..." "Through regulation and investment,..."]}
                  {:category "Individual/Business Role"
                   :phrases ["Individuals can contribute by..." "Businesses have a responsibility to..." "Consumer choices drive market changes..."]}
                  {:category "Synthesising"
                   :phrases ["A collaborative approach involving..." "Neither governments nor individuals can solve this alone" "The most effective strategy combines..."]}
                  {:category "Advanced Linking"
                   :phrases ["Furthermore,..." "It is worth noting that..." "A case in point is..." "This notwithstanding,..."]}]
    :self-assessment [{:criterion "Task Achievement" :descriptors {:high "Both views explored in depth with nuanced opinion and strong examples" :mid "Both views addressed but analysis lacks depth" :low "Superficial treatment of one or both views"}}
                      {:criterion "Coherence & Cohesion" :descriptors {:high "Sophisticated organisation with seamless transitions" :mid "Clear structure but transitions occasionally abrupt" :low "Disorganised or repetitive argument"}}
                      {:criterion "Lexical Resource" :descriptors {:high "Sophisticated topic vocabulary with natural collocations" :mid "Good range but occasional imprecision" :low "Basic vocabulary insufficient for the topic"}}
                      {:criterion "Grammar Range" :descriptors {:high "Full range of complex structures used accurately" :mid "Good variety but some errors in advanced structures" :low "Limited structures with frequent errors"}}]}

   {:id :writing-010
    :title "Arts in Modern Education"
    :difficulty :advanced
    :task-type :task-2
    :topic "Education"
    :prompt "Some people think that schools should focus more on academic subjects like mathematics and science, while others believe that arts subjects such as music, drama, and visual arts are equally important.\n\nDiscuss both views and give your own opinion."
    :data-description nil
    :min-words 250
    :key-vocab ["curriculum" "holistic" "cognitive development" "employability" "well-rounded" "creative thinking" "STEM" "self-expression"]
    :template "[Introduction: Paraphrase and state your thesis]\n\n[Body 1: Arguments for prioritising academic subjects]\n[2 points with reasoning: employability, economic progress]\n\n[Body 2: Arguments for the importance of arts]\n[2 points with reasoning: creativity, personal development]\n\n[Body 3 (optional): Why a balanced approach is best]\n\n[Conclusion: Your clear, justified opinion]"
    :phrase-bank [{:category "Education Arguments"
                   :phrases ["A well-rounded education should..." "The purpose of schooling extends beyond..." "Education must prepare students for..."]}
                  {:category "Arts Value"
                   :phrases ["Arts education fosters..." "Creative subjects develop skills such as..." "Music, for instance, has been shown to..."]}
                  {:category "Academic Value"
                   :phrases ["Academic subjects provide the foundation for..." "In an increasingly competitive job market,..." "STEM subjects are essential for..."]}
                  {:category "Balanced View"
                   :phrases ["Rather than viewing these as competing priorities,..." "A holistic approach that integrates..." "Both academic and creative skills are necessary for..."]}]
    :self-assessment [{:criterion "Task Achievement" :descriptors {:high "Nuanced discussion of both views with well-justified opinion" :mid "Both views covered but argument could be more developed" :low "One-sided or opinion not clearly supported"}}
                      {:criterion "Coherence & Cohesion" :descriptors {:high "Excellent essay structure with sophisticated linking throughout" :mid "Clear structure with generally effective linking" :low "Weak structure or inadequate use of cohesive devices"}}
                      {:criterion "Lexical Resource" :descriptors {:high "Rich, precise vocabulary appropriate to the academic register" :mid "Good range but some words used imprecisely" :low "Vocabulary too basic for the topic"}}
                      {:criterion "Grammar Range" :descriptors {:high "Full range of structures with minimal errors" :mid "Variety of structures but errors in complex forms" :low "Reliance on simple structures with frequent errors"}}]}])
