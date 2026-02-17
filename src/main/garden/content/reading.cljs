(ns garden.content.reading)

(def passages
  [{:id :reading-001
    :title "Urban Green Spaces"
    :difficulty :intermediate
    :topic "Environment"
    :passage "Urban green spaces have become increasingly important in modern city planning. Parks, community gardens, and tree-lined streets provide residents with areas for recreation and relaxation. Research has shown that access to green spaces can reduce stress levels, improve mental health, and encourage physical activity among city dwellers.\n\nIn recent years, many cities have adopted ambitious greening programmes. Melbourne, Australia, has planted thousands of trees along its streets as part of its Urban Forest Strategy, aiming to increase canopy cover from 22% to 40% by 2040. Similarly, Singapore has earned the nickname 'Garden City' through its extensive network of parks and nature reserves that are connected by green corridors.\n\nHowever, the distribution of green spaces is often unequal. Studies have found that wealthier neighbourhoods tend to have more parks and trees per capita than lower-income areas. This environmental inequality has prompted some cities to prioritise greening efforts in underserved communities. Barcelona, for example, has created 'superblocks' that transform traffic-heavy streets into pedestrian-friendly green zones, with particular focus on areas that previously lacked open spaces.\n\nThe economic benefits of urban greening are also significant. Properties near well-maintained parks typically command higher values, and green infrastructure can reduce energy costs by providing shade in summer and windbreaks in winter. Furthermore, trees and vegetation help absorb rainwater, reducing the burden on drainage systems during heavy rainfall."
    :cognates ["important" "urban" "recreation" "physical" "activity" "canopy" "reserves" "distribution" "communities" "infrastructure" "vegetation" "absorb"]
    :questions [{:id :r001-q1
                 :type :multiple-choice
                 :text "According to the passage, Melbourne's Urban Forest Strategy aims to:"
                 :options ["Plant trees in all neighbourhoods equally"
                           "Nearly double its tree canopy coverage"
                           "Create a network of connected nature reserves"
                           "Transform streets into pedestrian zones"]
                 :correct 1
                 :explanation "The passage states Melbourne aims to increase canopy cover from 22% to 40%, which is nearly doubling it."
                 :spanish-hint "Busca los porcentajes mencionados en el segundo parrafo."}
                {:id :r001-q2
                 :type :true-false-not-given
                 :text "Wealthier areas generally have more green spaces than poorer areas."
                 :correct :true
                 :explanation "The passage explicitly states that wealthier neighbourhoods tend to have more parks and trees per capita."
                 :spanish-hint "'Wealthier' = mas adinerado/rico."}
                {:id :r001-q3
                 :type :true-false-not-given
                 :text "Barcelona's superblocks programme has been completed successfully."
                 :correct :not-given
                 :explanation "The passage mentions Barcelona has created superblocks but doesn't say whether the programme is complete."
                 :spanish-hint "El texto dice que Barcelona 'has created' pero no menciona si el programa esta completo."}
                {:id :r001-q4
                 :type :multiple-choice
                 :text "Which of the following is NOT mentioned as a benefit of urban green spaces?"
                 :options ["Reducing stress levels"
                           "Reducing energy costs"
                           "Improving air quality directly"
                           "Helping manage rainwater"]
                 :correct 2
                 :explanation "While trees do improve air quality, the passage doesn't specifically mention this as a benefit. It mentions stress reduction, energy costs, and rainwater absorption."
                 :spanish-hint "Lee cuidadosamente - cual beneficio NO esta mencionado explicitamente?"}]}

   {:id :reading-002
    :title "The Science of Sleep"
    :difficulty :intermediate
    :topic "Health"
    :passage "Sleep is one of the most fundamental human needs, yet modern society often treats it as a luxury. Scientists have established that adults require between seven and nine hours of sleep per night for optimal functioning, though individual needs may vary. During sleep, the body repairs tissues, consolidates memories, and regulates hormones essential for growth and appetite.\n\nThe sleep cycle consists of several stages. Light sleep serves as a transition period, while deep sleep is crucial for physical recovery. Rapid Eye Movement (REM) sleep, during which most dreaming occurs, plays a vital role in emotional processing and learning. A typical night includes four to six complete cycles, each lasting approximately 90 minutes.\n\nSleep deprivation has become a widespread concern. Studies indicate that consistently sleeping fewer than six hours per night is associated with increased risks of obesity, diabetes, cardiovascular disease, and depression. Moreover, sleep-deprived individuals show impaired decision-making abilities and reduced reaction times, making them more prone to accidents.\n\nRecent research has highlighted the importance of sleep hygiene — habits and practices that promote consistent, quality sleep. Experts recommend maintaining a regular sleep schedule, limiting screen exposure before bedtime, and keeping the bedroom cool and dark. Caffeine consumption should be avoided in the afternoon and evening, as its stimulating effects can persist for up to eight hours."
    :cognates ["fundamental" "optimal" "regulate" "hormones" "essential" "cycle" "consists" "emotional" "deprivation" "obesity" "diabetes" "cardiovascular"]
    :questions [{:id :r002-q1
                 :type :multiple-choice
                 :text "How many complete sleep cycles typically occur in one night?"
                 :options ["Two to three" "Four to six" "Six to eight" "Eight to ten"]
                 :correct 1
                 :explanation "The passage states 'A typical night includes four to six complete cycles.'"
                 :spanish-hint "Busca 'typical night' en el segundo parrafo."}
                {:id :r002-q2
                 :type :true-false-not-given
                 :text "REM sleep is primarily important for physical recovery."
                 :correct :false
                 :explanation "The passage states that deep sleep is crucial for physical recovery, while REM sleep plays a role in emotional processing and learning."
                 :spanish-hint "Compara lo que dice sobre 'deep sleep' vs 'REM sleep'."}
                {:id :r002-q3
                 :type :multiple-choice
                 :text "According to the passage, caffeine's stimulating effects can last:"
                 :options ["Up to four hours" "Up to six hours" "Up to eight hours" "Up to twelve hours"]
                 :correct 2
                 :explanation "The passage states caffeine's stimulating effects can persist for up to eight hours."
                 :spanish-hint "Mira la ultima oracion del texto."}
                {:id :r002-q4
                 :type :true-false-not-given
                 :text "Most people in modern society get enough sleep."
                 :correct :not-given
                 :explanation "The passage mentions that society treats sleep as a luxury and sleep deprivation is widespread, but doesn't give statistics about how many people get enough sleep."
                 :spanish-hint "El texto dice que la sociedad trata el sueno como un lujo, pero no da estadisticas exactas."}]}

   {:id :reading-003
    :title "Remote Work Revolution"
    :difficulty :intermediate
    :topic "Work"
    :passage "The widespread adoption of remote work has fundamentally altered the modern workplace. What began as an emergency response to global health concerns has evolved into a permanent feature of professional life for millions of workers. Surveys conducted across multiple countries indicate that approximately 35% of employees now work remotely at least part of the time, compared to just 6% before 2020.\n\nAdvocates of remote work point to several advantages. Employees save time and money by eliminating daily commutes, which can average over an hour in major cities. Many workers report higher productivity when working from home, citing fewer interruptions and a more comfortable environment. Companies benefit from reduced office costs and access to a wider talent pool, as geographical location becomes less relevant in hiring decisions.\n\nCritics, however, raise valid concerns. Remote work can lead to social isolation and blurred boundaries between professional and personal life. Junior employees may miss out on informal learning opportunities that occur naturally in an office setting. Additionally, managing remote teams presents unique challenges, as leaders must find new ways to build team cohesion and maintain organisational culture without face-to-face interaction.\n\nA compromise that has gained popularity is the hybrid model, where employees split their time between home and office. This approach attempts to combine the flexibility of remote work with the collaborative benefits of in-person interaction. Major technology companies, including several in Silicon Valley, have adopted hybrid policies requiring employees to be in the office two to three days per week."
    :cognates ["adoption" "remote" "fundamentally" "permanent" "professional" "productivity" "interruptions" "geographical" "relevant" "isolation" "collaborative" "interaction"]
    :questions [{:id :r003-q1
                 :type :multiple-choice
                 :text "What percentage of employees worked remotely before 2020?"
                 :options ["6%" "15%" "25%" "35%"]
                 :correct 0
                 :explanation "The passage states 'just 6% before 2020.'"
                 :spanish-hint "Busca la comparacion 'compared to just...'"}
                {:id :r003-q2
                 :type :true-false-not-given
                 :text "Remote workers are always more productive than office workers."
                 :correct :not-given
                 :explanation "The passage says 'many workers report higher productivity' but doesn't claim all remote workers are always more productive."
                 :spanish-hint "'Many' no significa 'all/always'. El texto no hace una afirmacion absoluta."}
                {:id :r003-q3
                 :type :multiple-choice
                 :text "According to the passage, the hybrid model typically requires:"
                 :options ["Working from home every day"
                           "Being in the office two to three days per week"
                           "Working from the office full-time"
                           "Alternating weeks between home and office"]
                 :correct 1
                 :explanation "The passage states hybrid policies require 'employees to be in the office two to three days per week.'"
                 :spanish-hint "Mira el ultimo parrafo sobre el modelo hibrido."}
                {:id :r003-q4
                 :type :true-false-not-given
                 :text "Junior employees can learn effectively in a remote-only environment."
                 :correct :false
                 :explanation "The passage states junior employees 'may miss out on informal learning opportunities' in remote settings."
                 :spanish-hint "'Miss out on' = perderse/no aprovechar. Los empleados nuevos pierden oportunidades."}]}

   {:id :reading-004
    :title "Renewable Energy Transition"
    :difficulty :intermediate
    :topic "Technology"
    :passage "The global transition from fossil fuels to renewable energy sources has accelerated dramatically in recent years. Solar and wind power have become the cheapest sources of new electricity generation in most parts of the world, making the economic case for clean energy increasingly compelling. In 2023, renewable sources accounted for over 30% of global electricity production, up from just 20% a decade earlier.\n\nSolar energy has experienced the most remarkable cost reduction. The price of solar panels has fallen by approximately 90% since 2010, largely due to improvements in manufacturing technology and economies of scale. Countries with abundant sunshine, such as Chile and Australia, have become leaders in solar deployment, with some regions generating more solar electricity than they can consume during peak hours.\n\nWind energy has also grown substantially, both onshore and offshore. Offshore wind farms, though more expensive to build, benefit from stronger and more consistent winds, resulting in higher energy output. Denmark currently generates over 50% of its electricity from wind power, demonstrating that high levels of wind integration are technically feasible.\n\nDespite this progress, significant challenges remain. The intermittent nature of solar and wind power — they only generate electricity when the sun shines or wind blows — requires the development of large-scale energy storage solutions. Battery technology has improved considerably, but storing enough energy to power entire cities through extended cloudy or calm periods remains difficult and costly. Additionally, upgrading electricity grids to handle the variable output of renewable sources requires substantial investment in infrastructure."
    :cognates ["transition" "renewable" "accelerated" "solar" "generation" "economic" "manufacturing" "economies" "abundant" "integration" "intermittent" "infrastructure"]
    :questions [{:id :r004-q1
                 :type :multiple-choice
                 :text "By how much have solar panel prices fallen since 2010?"
                 :options ["50%" "70%" "80%" "90%"]
                 :correct 3
                 :explanation "The passage states 'The price of solar panels has fallen by approximately 90% since 2010.'"
                 :spanish-hint "Busca 'approximately' seguido de un porcentaje."}
                {:id :r004-q2
                 :type :true-false-not-given
                 :text "Denmark generates more than half its electricity from wind power."
                 :correct :true
                 :explanation "The passage states Denmark 'currently generates over 50% of its electricity from wind power.'"
                 :spanish-hint "'Over 50%' = mas del 50% = mas de la mitad."}
                {:id :r004-q3
                 :type :multiple-choice
                 :text "What is described as the main challenge for renewable energy?"
                 :options ["The cost of solar panels"
                           "Public opposition to wind farms"
                           "The intermittent nature of solar and wind"
                           "Lack of government support"]
                 :correct 2
                 :explanation "The passage identifies the intermittent nature as the main challenge requiring energy storage solutions."
                 :spanish-hint "'Intermittent' = intermitente. Solo generan cuando hay sol o viento."}
                {:id :r004-q4
                 :type :true-false-not-given
                 :text "Battery technology can currently store enough energy for entire cities."
                 :correct :false
                 :explanation "The passage says storing enough energy to power entire cities 'remains difficult and costly.'"
                 :spanish-hint "'Remains difficult' = sigue siendo dificil. Aun no pueden."}]}

   {:id :reading-005
    :title "The Psychology of Decision-Making"
    :difficulty :upper-intermediate
    :topic "Science"
    :passage "Human beings make thousands of decisions daily, from trivial choices like what to eat for breakfast to consequential ones such as accepting a job offer. Behavioural economists and psychologists have spent decades studying the mechanisms behind these decisions, revealing that our choices are far less rational than we might assume.\n\nOne of the most influential findings in this field is the concept of cognitive biases — systematic patterns of deviation from rationality. The confirmation bias, for instance, leads people to seek out information that supports their existing beliefs while ignoring contradictory evidence. The anchoring effect causes individuals to rely too heavily on the first piece of information they encounter when making estimates. These biases operate largely unconsciously, making them particularly difficult to overcome.\n\nThe way options are presented, known as framing, also significantly influences decisions. Research has demonstrated that people respond differently to the same information depending on whether it is presented in terms of gains or losses. A medical treatment described as having a '90% survival rate' is perceived more favourably than one with a '10% mortality rate,' despite both statements conveying identical information.\n\nDecision fatigue is another well-documented phenomenon. As people make more decisions throughout the day, the quality of their choices tends to deteriorate. This is why judges have been found to grant parole more frequently after meal breaks, and why retail stores place impulse-buy items near the checkout counter. Understanding these psychological mechanisms can help individuals make better decisions by recognising when their judgment might be compromised."
    :cognates ["trivial" "consequential" "mechanisms" "rational" "confirmation" "contradictory" "estimates" "identical" "information" "phenomenon" "deteriorate" "psychological"]
    :questions [{:id :r005-q1
                 :type :multiple-choice
                 :text "According to the passage, the anchoring effect refers to:"
                 :options ["Seeking information that confirms existing beliefs"
                           "Relying too heavily on initial information for estimates"
                           "Presenting options in terms of gains or losses"
                           "Making worse decisions as the day progresses"]
                 :correct 1
                 :explanation "The anchoring effect 'causes individuals to rely too heavily on the first piece of information they encounter when making estimates.'"
                 :spanish-hint "'Anchor' = ancla. Es como quedar 'anclado' a la primera informacion."}
                {:id :r005-q2
                 :type :true-false-not-given
                 :text "People can easily overcome cognitive biases once they are aware of them."
                 :correct :false
                 :explanation "The passage states these biases 'operate largely unconsciously, making them particularly difficult to overcome.'"
                 :spanish-hint "'Particularly difficult to overcome' = particularmente dificil de superar."}
                {:id :r005-q3
                 :type :multiple-choice
                 :text "The example of the medical treatment illustrates the concept of:"
                 :options ["Confirmation bias" "Anchoring effect" "Framing" "Decision fatigue"]
                 :correct 2
                 :explanation "The medical treatment example is used to illustrate framing — how the same information presented differently affects perception."
                 :spanish-hint "Este ejemplo esta en el parrafo que habla sobre 'framing'."}
                {:id :r005-q4
                 :type :true-false-not-given
                 :text "Judges are more likely to grant parole in the morning than in the afternoon."
                 :correct :not-given
                 :explanation "The passage says judges grant parole more often after meal breaks, but doesn't specify morning vs afternoon."
                 :spanish-hint "El texto dice 'after meal breaks' pero no compara manana vs tarde especificamente."}
                {:id :r005-q5
                 :type :multiple-choice
                 :text "The passage suggests that retail stores place impulse items near checkout because:"
                 :options ["Customers are in a hurry"
                           "The items are small and easy to carry"
                           "Customers' decision-making quality has declined"
                           "The checkout area is the most visible"]
                 :correct 2
                 :explanation "This relates to decision fatigue — by checkout time, customers have made many decisions and their judgment is weaker."
                 :spanish-hint "Relaciona esto con 'decision fatigue' explicado en el mismo parrafo."}]}

   {:id :reading-006
    :title "Language Learning in the Digital Age"
    :difficulty :upper-intermediate
    :topic "Education"
    :passage "The landscape of language learning has been transformed by digital technology. Mobile applications, online tutoring platforms, and artificial intelligence have made language study more accessible and personalised than ever before. Estimates suggest that over 500 million people worldwide now use language learning apps, with some platforms offering courses in more than 40 languages.\n\nProponents of technology-assisted learning highlight its convenience and adaptability. Learners can study at their own pace, revisit difficult material as often as needed, and receive instant feedback on pronunciation through speech recognition technology. Gamification features — such as streaks, points, and leaderboards — help maintain motivation by making the learning process feel more engaging and rewarding.\n\nHowever, language educators caution that technology alone is insufficient for achieving fluency. Apps excel at building vocabulary and reinforcing grammar patterns, but they struggle to replicate the complexity of real-world communication. Natural conversation involves interpreting tone, managing turn-taking, understanding cultural context, and responding spontaneously to unpredictable situations — skills that are difficult to practise in a structured digital environment.\n\nA growing body of research supports an integrated approach that combines digital tools with human interaction. Blended learning programmes, which mix online study with face-to-face conversation practice, have shown promising results. The technology handles repetitive drills and knowledge-building efficiently, freeing human instructors to focus on the more nuanced aspects of communication that require empathy, cultural awareness, and creative thinking.\n\nFor adult learners, particularly those with demanding schedules, the flexibility of digital tools is invaluable. Even brief daily practice sessions of 15 to 20 minutes, when maintained consistently, can lead to meaningful progress over time. The key, researchers emphasise, is sustained engagement rather than sporadic intensive study."
    :cognates ["digital" "technology" "applications" "artificial" "intelligence" "accessible" "personalised" "pronunciation" "recognition" "gamification" "communication" "cultural"]
    :questions [{:id :r006-q1
                 :type :multiple-choice
                 :text "How many people are estimated to use language learning apps?"
                 :options ["Over 100 million" "Over 300 million" "Over 500 million" "Over 1 billion"]
                 :correct 2
                 :explanation "The passage states 'over 500 million people worldwide now use language learning apps.'"
                 :spanish-hint "La cifra esta en el primer parrafo."}
                {:id :r006-q2
                 :type :true-false-not-given
                 :text "Language learning apps are effective at teaching all aspects of communication."
                 :correct :false
                 :explanation "The passage states apps 'struggle to replicate the complexity of real-world communication.'"
                 :spanish-hint "'Struggle to' = les cuesta/no logran bien. Las apps no cubren todo."}
                {:id :r006-q3
                 :type :multiple-choice
                 :text "What does the passage recommend as the most effective approach?"
                 :options ["Using only digital tools"
                           "Traditional classroom learning only"
                           "Combining digital tools with human interaction"
                           "Intensive study sessions once a week"]
                 :correct 2
                 :explanation "The passage supports 'an integrated approach that combines digital tools with human interaction.'"
                 :spanish-hint "Busca 'integrated approach' en el cuarto parrafo."}
                {:id :r006-q4
                 :type :true-false-not-given
                 :text "Brief daily study sessions are more effective than longer weekly sessions."
                 :correct :not-given
                 :explanation "The passage says brief daily sessions lead to progress, and emphasises sustained over sporadic study, but doesn't directly compare session lengths."
                 :spanish-hint "El texto habla de consistencia vs estudio esporadico, pero no compara directamente duraciones."}
                {:id :r006-q5
                 :type :multiple-choice
                 :text "In blended learning, technology is most useful for:"
                 :options ["Teaching cultural awareness"
                           "Practising spontaneous conversation"
                           "Handling repetitive drills and knowledge-building"
                           "Developing empathy and creative thinking"]
                 :correct 2
                 :explanation "The passage says technology 'handles repetitive drills and knowledge-building efficiently.'"
                 :spanish-hint "El cuarto parrafo explica que hace la tecnologia vs los profesores humanos."}]}

   {:id :reading-007
    :title "Sustainable Architecture"
    :difficulty :upper-intermediate
    :topic "Architecture"
    :passage "The construction industry accounts for approximately 40% of global carbon emissions, making sustainable architecture not merely an aesthetic trend but an environmental imperative. Green building practices aim to minimise the ecological footprint of structures throughout their entire lifecycle, from material selection and construction to daily operation and eventual demolition.\n\nPassive design principles represent one of the most cost-effective approaches to sustainability. By carefully considering a building's orientation, insulation, and natural ventilation, architects can dramatically reduce energy consumption without relying on expensive technology. In many climates, properly designed passive buildings can maintain comfortable temperatures with minimal or no mechanical heating and cooling.\n\nThe choice of construction materials also plays a crucial role. Cross-laminated timber (CLT) has emerged as a promising alternative to steel and concrete, offering comparable structural strength while sequestering carbon rather than producing it. Similarly, recycled and locally sourced materials reduce transportation emissions and support regional economies.\n\nLiving buildings — structures that generate more energy than they consume, treat their own water, and integrate living systems such as green roofs and vertical gardens — represent the cutting edge of sustainable design. While still relatively rare, these buildings demonstrate that it is technically possible to construct spaces that have a net positive environmental impact.\n\nThe financial case for green buildings has strengthened considerably. Although sustainable construction may involve higher upfront costs, the operational savings from reduced energy and water consumption typically offset the initial investment within five to ten years. Furthermore, green-certified buildings command premium rents and higher resale values, making them attractive to investors and developers alike."
    :cognates ["construction" "emissions" "sustainable" "architecture" "ecological" "material" "selection" "operation" "demolition" "principles" "ventilation" "alternative" "comparable"]
    :questions [{:id :r007-q1
                 :type :multiple-choice
                 :text "What percentage of global carbon emissions comes from construction?"
                 :options ["20%" "30%" "40%" "50%"]
                 :correct 2
                 :explanation "The passage states construction 'accounts for approximately 40% of global carbon emissions.'"
                 :spanish-hint "La primera oracion del texto tiene la respuesta."}
                {:id :r007-q2
                 :type :true-false-not-given
                 :text "Cross-laminated timber is weaker than steel and concrete."
                 :correct :false
                 :explanation "The passage says CLT offers 'comparable structural strength' to steel and concrete."
                 :spanish-hint "'Comparable' = similar/equivalente. No es mas debil."}
                {:id :r007-q3
                 :type :multiple-choice
                 :text "Living buildings are described as structures that:"
                 :options ["Use only recycled materials"
                           "Generate more energy than they consume"
                           "Cost less than traditional buildings"
                           "Are built entirely from wood"]
                 :correct 1
                 :explanation "Living buildings 'generate more energy than they consume, treat their own water, and integrate living systems.'"
                 :spanish-hint "Lee la definicion de 'living buildings' en el cuarto parrafo."}
                {:id :r007-q4
                 :type :true-false-not-given
                 :text "Green buildings typically recover their extra costs within five to ten years."
                 :correct :true
                 :explanation "The passage states operational savings 'typically offset the initial investment within five to ten years.'"
                 :spanish-hint "'Offset' = compensar. Los ahorros compensan la inversion en 5-10 anos."}]}

   {:id :reading-008
    :title "Artificial Intelligence and Employment"
    :difficulty :advanced
    :topic "Technology"
    :passage "The rapid advancement of artificial intelligence has intensified debate about the future of human employment. While technological disruption is not new — the Industrial Revolution displaced millions of agricultural workers — the current wave of automation differs in its potential to affect cognitive work previously considered the exclusive domain of human intelligence.\n\nHistorical analysis suggests that technological change tends to create as many jobs as it destroys, though the transition periods can be painful for affected workers. The mechanisation of agriculture, for instance, ultimately led to the growth of manufacturing and service industries that absorbed displaced workers. However, economists warn that the speed and breadth of AI-driven change may outpace the economy's ability to generate replacement employment, particularly for workers in middle-skill occupations.\n\nTask-based analysis provides a more nuanced perspective than simply categorising entire occupations as threatened or safe. Most jobs consist of a bundle of tasks, some of which are susceptible to automation and others that are not. A lawyer's work, for example, includes both document review — which AI can perform more quickly and accurately — and client counselling, which requires emotional intelligence and interpersonal skills that remain difficult to automate. The jobs most vulnerable to displacement are those dominated by routine, predictable tasks, whether physical or cognitive.\n\nEducation systems face pressure to adapt to this shifting landscape. Traditional models that emphasise knowledge acquisition may prove insufficient in an era where information is readily accessible to machines. Instead, educational institutions are increasingly focusing on developing uniquely human capabilities: critical thinking, creativity, emotional intelligence, and the ability to collaborate effectively. Lifelong learning has become essential, as workers may need to reinvent their skill sets multiple times during their careers.\n\nRather than viewing AI as a threat, some experts advocate for a complementary approach in which humans and machines each contribute their respective strengths. In this model, AI handles data processing, pattern recognition, and routine decision-making, while humans provide strategic oversight, ethical judgment, and creative problem-solving."
    :cognates ["artificial" "intelligence" "technological" "disruption" "revolution" "automation" "cognitive" "exclusive" "analysis" "susceptible" "emotional" "interpersonal" "institutions"]
    :questions [{:id :r008-q1
                 :type :multiple-choice
                 :text "According to the passage, what makes current AI automation different from past technological change?"
                 :options ["It only affects manual labour"
                           "It can affect cognitive work previously done only by humans"
                           "It creates more jobs than it destroys"
                           "It affects only low-skill workers"]
                 :correct 1
                 :explanation "The passage says current automation differs in 'its potential to affect cognitive work previously considered the exclusive domain of human intelligence.'"
                 :spanish-hint "'Cognitive work' = trabajo intelectual/mental, no solo manual."}
                {:id :r008-q2
                 :type :true-false-not-given
                 :text "The author believes AI will definitely cause mass unemployment."
                 :correct :not-given
                 :explanation "The passage presents multiple perspectives without making a definitive prediction about mass unemployment."
                 :spanish-hint "El texto presenta diferentes perspectivas sin dar una conclusion definitiva."}
                {:id :r008-q3
                 :type :multiple-choice
                 :text "The passage uses the example of lawyers to illustrate that:"
                 :options ["Legal jobs are completely safe from automation"
                           "Most jobs contain both automatable and non-automatable tasks"
                           "AI is better than humans at all legal work"
                           "Only manual jobs will be affected by AI"]
                 :correct 1
                 :explanation "The lawyer example shows how a single job contains tasks that can be automated (document review) and tasks that cannot (client counselling)."
                 :spanish-hint "El ejemplo del abogado muestra que un trabajo tiene tareas automatizables Y no automatizables."}
                {:id :r008-q4
                 :type :true-false-not-given
                 :text "Educational institutions are now focusing more on developing emotional intelligence."
                 :correct :true
                 :explanation "The passage states institutions are 'increasingly focusing on developing uniquely human capabilities: critical thinking, creativity, emotional intelligence.'"
                 :spanish-hint "'Increasingly focusing' = enfocandose cada vez mas."}
                {:id :r008-q5
                 :type :multiple-choice
                 :text "The 'complementary approach' described at the end suggests:"
                 :options ["Replacing humans with AI entirely"
                           "Ignoring AI development"
                           "Humans and AI working together using their respective strengths"
                           "Training all workers to become AI programmers"]
                 :correct 2
                 :explanation "The complementary approach has 'humans and machines each contribute their respective strengths.'"
                 :spanish-hint "'Complementary' = complementario. Cada uno aporta lo que hace mejor."}]}

   {:id :reading-009
    :title "Ocean Plastic Pollution"
    :difficulty :advanced
    :topic "Environment"
    :passage "The accumulation of plastic waste in the world's oceans represents one of the most pressing environmental challenges of our time. An estimated 8 million tonnes of plastic enter the ocean annually, equivalent to dumping a full rubbish truck of plastic into the sea every minute. This debris ranges from large items such as fishing nets and containers to microplastics — fragments smaller than five millimetres — that have been detected in virtually every marine environment, from Arctic sea ice to the deepest ocean trenches.\n\nThe impact on marine ecosystems is devastating. Over 700 species of marine animals have been documented interacting with plastic debris, through ingestion, entanglement, or habitat disruption. Sea turtles frequently mistake plastic bags for jellyfish, their primary food source, while seabirds inadvertently feed plastic fragments to their chicks. Perhaps most alarmingly, microplastics have entered the food chain at every level, with studies detecting these particles in commercial fish and shellfish destined for human consumption.\n\nAddressing this crisis requires action on multiple fronts. Upstream solutions focus on reducing plastic production and improving waste management systems, particularly in developing nations where waste collection infrastructure is limited. Several countries have implemented bans on single-use plastic items such as bags, straws, and cutlery, though the effectiveness of such policies varies depending on enforcement and the availability of alternatives.\n\nDownstream approaches include ocean cleanup technologies and beach cleaning initiatives. The Ocean Cleanup project has developed floating barriers designed to collect plastic waste from ocean gyres, while community-led beach cleanups remove thousands of tonnes of debris annually. However, experts caution that cleanup efforts alone are insufficient — preventing plastic from reaching the ocean in the first place is far more effective than attempting to retrieve it afterwards.\n\nInnovation in materials science offers long-term hope. Biodegradable alternatives to conventional plastics are being developed from seaweed, agricultural waste, and other renewable sources. While these alternatives currently face challenges regarding cost, durability, and scalability, continued research and investment may eventually make them viable replacements for a significant proportion of single-use plastic products."
    :cognates ["accumulation" "environmental" "equivalent" "fragments" "detected" "marine" "documented" "habitat" "commercial" "consumption" "infrastructure" "innovation" "biodegradable" "alternatives" "conventional"]
    :questions [{:id :r009-q1
                 :type :multiple-choice
                 :text "How much plastic enters the ocean each year?"
                 :options ["4 million tonnes" "6 million tonnes" "8 million tonnes" "12 million tonnes"]
                 :correct 2
                 :explanation "The passage states 'An estimated 8 million tonnes of plastic enter the ocean annually.'"
                 :spanish-hint "La cifra esta en la primera oracion del primer parrafo."}
                {:id :r009-q2
                 :type :true-false-not-given
                 :text "Microplastics have been found in commercially sold fish."
                 :correct :true
                 :explanation "The passage states studies detected microplastics 'in commercial fish and shellfish destined for human consumption.'"
                 :spanish-hint "'Commercial fish' = pescado comercial, el que se vende para comer."}
                {:id :r009-q3
                 :type :multiple-choice
                 :text "According to experts, which approach is more effective?"
                 :options ["Ocean cleanup technologies"
                           "Beach cleaning initiatives"
                           "Preventing plastic from reaching the ocean"
                           "Banning all plastic products"]
                 :correct 2
                 :explanation "Experts say 'preventing plastic from reaching the ocean in the first place is far more effective than attempting to retrieve it.'"
                 :spanish-hint "'Far more effective' = mucho mas efectivo. La prevencion es mejor."}
                {:id :r009-q4
                 :type :true-false-not-given
                 :text "Biodegradable plastics are currently cheaper than conventional plastics."
                 :correct :false
                 :explanation "The passage states these alternatives 'currently face challenges regarding cost,' implying they are more expensive."
                 :spanish-hint "'Face challenges regarding cost' = enfrentan desafios de costo = son mas caras."}
                {:id :r009-q5
                 :type :multiple-choice
                 :text "The passage mentions all of the following as sources for biodegradable plastics EXCEPT:"
                 :options ["Seaweed" "Agricultural waste" "Petroleum byproducts" "Renewable sources"]
                 :correct 2
                 :explanation "The passage mentions seaweed, agricultural waste, and renewable sources, but not petroleum byproducts."
                 :spanish-hint "Lee la lista de materiales en el ultimo parrafo. Cual NO esta?"}]}

   {:id :reading-010
    :title "The Neuroscience of Bilingualism"
    :difficulty :advanced
    :topic "Science"
    :passage "Research into the neuroscience of bilingualism has revealed that speaking two or more languages has profound effects on brain structure and cognitive function. Far from being merely a communication tool, bilingualism appears to reshape the brain in ways that extend well beyond language processing itself.\n\nNeuroimaging studies have shown that bilingual individuals typically exhibit greater grey matter density in regions associated with language processing and executive control, particularly the prefrontal cortex and the anterior cingulate cortex. These structural differences develop as a result of the constant cognitive effort required to manage two language systems simultaneously — selecting the appropriate language, suppressing interference from the non-target language, and switching between systems as context demands.\n\nThis ongoing mental exercise yields benefits that transfer to non-linguistic cognitive domains. Bilingual individuals consistently outperform monolinguals on tasks requiring attentional control, cognitive flexibility, and conflict resolution. They demonstrate enhanced ability to filter irrelevant information, switch between tasks, and maintain focus in distracting environments. These advantages have been observed across the lifespan, from bilingual toddlers who show superior executive function to elderly bilinguals who exhibit delayed onset of dementia symptoms.\n\nThe bilingual advantage is not without controversy, however. Several large-scale studies have failed to replicate the executive function benefits, leading some researchers to question whether the effect is as robust as initially claimed. Critics argue that many positive findings may reflect publication bias or inadequately controlled variables such as socioeconomic status, immigration experience, and cultural differences between bilingual and monolingual populations.\n\nWhat is less disputed is the impact of bilingualism on metalinguistic awareness — the ability to think about language as a system. Bilingual speakers develop an intuitive understanding of the arbitrary nature of linguistic symbols and demonstrate greater sensitivity to the structural properties of language. This heightened awareness may explain why bilingual children typically find it easier to learn additional languages and why they often show advanced literacy skills compared to their monolingual peers."
    :cognates ["neuroscience" "bilingualism" "cognitive" "communication" "regions" "executive" "cortex" "interference" "domains" "superior" "dementia" "controversy" "variables" "metalinguistic" "intuitive" "arbitrary" "symbols" "sensitivity"]
    :questions [{:id :r010-q1
                 :type :multiple-choice
                 :text "According to the passage, bilingual brains show greater grey matter density in areas related to:"
                 :options ["Emotional processing and memory"
                           "Language processing and executive control"
                           "Visual processing and motor skills"
                           "Creativity and artistic ability"]
                 :correct 1
                 :explanation "The passage states bilinguals show greater grey matter density 'in regions associated with language processing and executive control.'"
                 :spanish-hint "Busca 'grey matter density' en el segundo parrafo."}
                {:id :r010-q2
                 :type :true-false-not-given
                 :text "All studies have confirmed the cognitive benefits of bilingualism."
                 :correct :false
                 :explanation "The passage states 'several large-scale studies have failed to replicate the executive function benefits.'"
                 :spanish-hint "'Failed to replicate' = no pudieron replicar. Hay controversia."}
                {:id :r010-q3
                 :type :multiple-choice
                 :text "The 'bilingual advantage' in executive function has been questioned because:"
                 :options ["Bilingual brains are structurally identical to monolingual brains"
                           "Some studies could not reproduce the results"
                           "Only children show the benefits"
                           "The tests used were unreliable"]
                 :correct 1
                 :explanation "Critics note that 'several large-scale studies have failed to replicate the executive function benefits' and suggest publication bias."
                 :spanish-hint "'Failed to replicate' = no lograron reproducir los mismos resultados."}
                {:id :r010-q4
                 :type :true-false-not-given
                 :text "Bilingual children learn additional languages more easily than monolingual children."
                 :correct :true
                 :explanation "The passage states 'bilingual children typically find it easier to learn additional languages.'"
                 :spanish-hint "'Find it easier' = les resulta mas facil."}
                {:id :r010-q5
                 :type :multiple-choice
                 :text "Metalinguistic awareness is described as:"
                 :options ["The ability to speak multiple languages fluently"
                           "The ability to think about language as a system"
                           "The ability to translate between languages quickly"
                           "The ability to learn grammar rules formally"]
                 :correct 1
                 :explanation "Metalinguistic awareness is defined as 'the ability to think about language as a system.'"
                 :spanish-hint "La definicion esta al principio del ultimo parrafo."}]}])

(def vocabulary-bank
  [{:word "approximately" :definition "close to an exact amount but not completely accurate" :spanish "aproximadamente" :example "Approximately 40% of adults exercise regularly."}
   {:word "consequently" :definition "as a result; therefore" :spanish "en consecuencia" :example "She studied hard; consequently, she passed the exam."}
   {:word "furthermore" :definition "in addition; moreover" :spanish "ademas" :example "The plan is affordable. Furthermore, it is environmentally friendly."}
   {:word "nevertheless" :definition "in spite of that; however" :spanish "sin embargo/no obstante" :example "The weather was bad. Nevertheless, they went ahead with the event."}
   {:word "significant" :definition "important; large enough to have an effect" :spanish "significativo" :example "There has been a significant increase in online shopping."}
   {:word "adequate" :definition "enough in quantity or good enough in quality" :spanish "adecuado" :example "The students did not have adequate time to complete the test."}
   {:word "demonstrate" :definition "to show or prove something clearly" :spanish "demostrar" :example "The study demonstrates the importance of regular exercise."}
   {:word "emphasise" :definition "to give special importance to something" :spanish "enfatizar" :example "The report emphasises the need for better education."}
   {:word "facilitate" :definition "to make something easier or possible" :spanish "facilitar" :example "Technology can facilitate communication between countries."}
   {:word "implication" :definition "a possible effect or result" :spanish "implicacion" :example "The implications of climate change are far-reaching."}
   {:word "incorporate" :definition "to include something as part of a larger whole" :spanish "incorporar" :example "The new design incorporates energy-saving features."}
   {:word "modify" :definition "to change something slightly" :spanish "modificar" :example "The plan was modified to reduce costs."}
   {:word "obtain" :definition "to get or achieve something" :spanish "obtener" :example "She obtained a scholarship to study abroad."}
   {:word "perceive" :definition "to notice or become aware of something" :spanish "percibir" :example "The change was perceived as a positive development."}
   {:word "substantial" :definition "large in amount, value, or importance" :spanish "sustancial/considerable" :example "The company made a substantial profit last year."}
   {:word "sustainable" :definition "able to continue over time without causing damage" :spanish "sostenible" :example "We need to find sustainable energy sources."}
   {:word "whereas" :definition "used to compare two different facts or situations" :spanish "mientras que" :example "Urban areas are growing, whereas rural populations are declining."}
   {:word "inevitably" :definition "in a way that cannot be avoided" :spanish "inevitablemente" :example "Technology will inevitably change the way we work."}
   {:word "predominantly" :definition "mainly; for the most part" :spanish "predominantemente" :example "The workforce is predominantly female."}
   {:word "underlying" :definition "real but not immediately obvious" :spanish "subyacente" :example "The underlying cause of the problem is poverty."}])

(defn get-passages-by-difficulty [difficulty]
  (filter #(= (:difficulty %) difficulty) passages))
