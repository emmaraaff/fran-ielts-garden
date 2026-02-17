(ns garden.content.listening)

(def exercises
  [{:id :listening-001
    :title "Booking a Hotel Room"
    :difficulty :intermediate
    :topic "Travel"
    :transcript "Good morning, Riverside Hotel. How can I help you?\n\nHi, I'd like to book a room for two nights, please. From the fifteenth to the seventeenth of March.\n\nCertainly. We have three room types available. A standard single at seventy-five pounds per night, a double at ninety-five pounds, and a suite at one hundred and forty pounds.\n\nI'll go with the double, please. Does it include breakfast?\n\nYes, all our rooms include a full English breakfast served between seven and ten in the morning. We also have a restaurant that's open for lunch and dinner.\n\nGreat. Is there parking available?\n\nWe have a car park behind the hotel. It's free for guests, but spaces are limited, so I'd recommend arriving before three in the afternoon. Alternatively, there's a public car park about five minutes' walk away.\n\nThat's fine. I'll be arriving by train actually. How far is the hotel from the station?\n\nIt's about a ten-minute walk, or you can take a taxi which costs around six pounds. We can arrange a pickup if you let us know your arrival time.\n\nPerfect. I'll book the double room then."
    :questions [{:id :l001-q1
                 :type :multiple-choice
                 :text "How much does the double room cost per night?"
                 :options ["Seventy-five pounds" "Ninety-five pounds" "One hundred and forty pounds" "One hundred and twenty pounds"]
                 :correct 1
                 :explanation "The receptionist says the double room is ninety-five pounds per night."
                 :spanish-hint "Busca el precio de la habitacion 'double'."}
                {:id :l001-q2
                 :type :true-false-not-given
                 :text "Breakfast is served until 10 AM."
                 :correct :true
                 :explanation "The receptionist says breakfast is served between seven and ten in the morning."
                 :spanish-hint "'Between seven and ten' = entre las 7 y las 10."}
                {:id :l001-q3
                 :type :multiple-choice
                 :text "What does the receptionist recommend about parking?"
                 :options ["Booking a space in advance" "Arriving before 3 PM" "Using the public car park" "Taking a taxi instead"]
                 :correct 1
                 :explanation "The receptionist recommends arriving before three in the afternoon as spaces are limited."
                 :spanish-hint "Busca la recomendacion sobre el estacionamiento."}
                {:id :l001-q4
                 :type :true-false-not-given
                 :text "The caller will arrive by car."
                 :correct :false
                 :explanation "The caller says they will be arriving by train."
                 :spanish-hint "El visitante dice como va a llegar - por tren, no por auto."}]}

   {:id :listening-002
    :title "Giving Directions to the Museum"
    :difficulty :intermediate
    :topic "Daily Life"
    :transcript "Excuse me, could you tell me how to get to the City Museum from here?\n\nOf course. It's not far at all. Walk straight along this road until you reach the traffic lights. That should take about three minutes. At the traffic lights, turn left onto Park Street.\n\nLeft at the traffic lights, got it.\n\nYes. Then continue along Park Street for about two hundred metres. You'll pass a supermarket on your right and a post office on your left. Just after the post office, you'll see a small lane called Museum Lane.\n\nMuseum Lane, okay.\n\nTurn right into Museum Lane and walk to the end. The museum is the large brick building on the left. You can't miss it. There's a big sign outside.\n\nIs it open today? It's Wednesday.\n\nYes, it's open every day except Mondays. The opening hours are nine thirty to five, but last entry is at four fifteen.\n\nBrilliant. And is there an entrance fee?\n\nIt's eight pounds for adults, but if you have a student card, it's five pounds. Children under twelve get in free.\n\nThat's great, thank you so much for your help."
    :questions [{:id :l002-q1
                 :type :multiple-choice
                 :text "At the traffic lights, which direction should you turn?"
                 :options ["Right" "Left" "Straight ahead" "The passage doesn't say"]
                 :correct 1
                 :explanation "The direction-giver says to turn left onto Park Street at the traffic lights."
                 :spanish-hint "Busca la direccion que dice en los semaforos (traffic lights)."}
                {:id :l002-q2
                 :type :true-false-not-given
                 :text "The museum is closed on Wednesdays."
                 :correct :false
                 :explanation "The museum is closed on Mondays only. It is open every other day including Wednesday."
                 :spanish-hint "El museo esta cerrado los lunes (Mondays), no los miercoles."}
                {:id :l002-q3
                 :type :multiple-choice
                 :text "How much does a student ticket cost?"
                 :options ["Free" "Five pounds" "Eight pounds" "Three pounds"]
                 :correct 1
                 :explanation "With a student card, the entry fee is five pounds."
                 :spanish-hint "Busca el precio para estudiantes (student card)."}
                {:id :l002-q4
                 :type :true-false-not-given
                 :text "The museum is located in a modern glass building."
                 :correct :false
                 :explanation "The museum is described as a large brick building, not a glass one."
                 :spanish-hint "'Brick building' = edificio de ladrillo, no de vidrio."}]}

   {:id :listening-003
    :title "University Library Orientation"
    :difficulty :intermediate
    :topic "Education"
    :transcript "Welcome to the University Library orientation. I'm going to give you a quick tour of our facilities.\n\nThe ground floor is our main study area. It has two hundred desks with power sockets for laptops, and it's open twenty-four hours during exam periods. Normally, the library closes at ten PM on weekdays and six PM on weekends.\n\nOn the first floor, you'll find the reference collection. These books cannot be taken out of the library, but you can photocopy up to twenty pages per book. The photocopier costs five pence per page.\n\nThe second floor houses our group study rooms. There are eight rooms that can be booked online for up to three hours at a time. Each room has a whiteboard, a screen, and seating for six people. You need to book at least twenty-four hours in advance.\n\nFinally, the basement level is our digital media centre. It has thirty computers with specialist software for design, statistics, and video editing. There are also ten sound-proof booths for recording presentations or podcasts.\n\nRemember, food is not allowed anywhere in the library, but you can bring drinks in sealed containers. The cafe next door offers a ten percent discount to library card holders."
    :questions [{:id :l003-q1
                 :type :multiple-choice
                 :text "During exam periods, the library is open:"
                 :options ["Until midnight" "Twenty-four hours" "Until ten PM" "Until six PM"]
                 :correct 1
                 :explanation "The speaker says the library is open twenty-four hours during exam periods."
                 :spanish-hint "Busca que dice sobre los periodos de examenes."}
                {:id :l003-q2
                 :type :true-false-not-given
                 :text "Reference books can be borrowed for up to one week."
                 :correct :false
                 :explanation "Reference books cannot be taken out of the library at all."
                 :spanish-hint "Los libros de referencia NO se pueden sacar de la biblioteca."}
                {:id :l003-q3
                 :type :multiple-choice
                 :text "How far in advance must group study rooms be booked?"
                 :options ["Twelve hours" "Twenty-four hours" "Forty-eight hours" "One week"]
                 :correct 1
                 :explanation "The speaker says you need to book at least twenty-four hours in advance."
                 :spanish-hint "'At least twenty-four hours in advance' = al menos 24 horas antes."}
                {:id :l003-q4
                 :type :true-false-not-given
                 :text "The cafe gives a twenty percent discount to library users."
                 :correct :false
                 :explanation "The discount is ten percent, not twenty percent."
                 :spanish-hint "El descuento es del diez por ciento, no del veinte."}]}

   {:id :listening-004
    :title "Sports Centre Membership"
    :difficulty :intermediate
    :topic "Health"
    :transcript "Thank you for calling Greenfield Sports Centre. Let me tell you about our membership options.\n\nWe offer three types of membership. The basic package costs twenty-nine pounds per month and gives you access to the gym and swimming pool. The standard package is thirty-nine pounds and also includes all fitness classes such as yoga, spinning, and aerobics.\n\nOur premium package at fifty-five pounds per month gives you everything in the standard package, plus access to the spa facilities including the sauna, steam room, and jacuzzi. Premium members can also bring one guest per visit at no extra charge.\n\nAll memberships require a minimum commitment of three months. If you sign up for a full year, you get two months free, which works out as a significant saving.\n\nThe centre is open from six in the morning until ten at night on weekdays. On Saturdays, we open at eight and close at eight. On Sundays, the hours are nine to six.\n\nWe do offer a free trial session, which includes a fitness assessment with one of our personal trainers. You can book this through our website or by visiting the reception desk. Shall I book you in for a trial?"
    :questions [{:id :l004-q1
                 :type :multiple-choice
                 :text "Which membership includes fitness classes?"
                 :options ["Basic only" "Standard and Premium" "Premium only" "All three packages"]
                 :correct 1
                 :explanation "The standard package includes fitness classes, and the premium includes everything in standard plus more."
                 :spanish-hint "El paquete 'standard' incluye clases y el 'premium' incluye todo lo del standard."}
                {:id :l004-q2
                 :type :true-false-not-given
                 :text "Premium members can bring two guests per visit."
                 :correct :false
                 :explanation "Premium members can bring one guest per visit, not two."
                 :spanish-hint "Solo UN invitado (one guest), no dos."}
                {:id :l004-q3
                 :type :multiple-choice
                 :text "What are the Sunday opening hours?"
                 :options ["Six AM to ten PM" "Eight AM to eight PM" "Nine AM to six PM" "Ten AM to five PM"]
                 :correct 2
                 :explanation "On Sundays the hours are nine to six."
                 :spanish-hint "Busca los horarios del domingo (Sunday)."}
                {:id :l004-q4
                 :type :true-false-not-given
                 :text "The trial session includes a fitness assessment."
                 :correct :true
                 :explanation "The speaker says the free trial includes a fitness assessment with a personal trainer."
                 :spanish-hint "La sesion de prueba incluye una evaluacion fisica."}]}

   {:id :listening-005
    :title "Study Group Discussion: Renewable Energy"
    :difficulty :upper-intermediate
    :topic "Environment"
    :transcript "Right, so for our presentation on renewable energy, I think we need to divide it into three sections. What do you think, Maria?\n\nSounds good, Tom. I was reading that solar energy now accounts for about four percent of global electricity generation. That's actually tripled in just five years.\n\nReally? That's impressive growth. I found some data on wind energy too. It's actually ahead of solar, providing around seven percent globally. And in some countries like Denmark, wind produces nearly half of all electricity.\n\nThat's amazing. So which should we cover first?\n\nI'd suggest starting with solar since it's the most familiar to people. Then wind energy. And for the third section, maybe we could look at emerging technologies like tidal power or hydrogen fuel cells?\n\nThat works. We should also mention the main barrier to adoption, which is still the cost of battery storage. Without efficient storage, renewable sources can't provide consistent power since the sun doesn't always shine and the wind doesn't always blow.\n\nExactly. Professor Henderson mentioned that battery costs have dropped by nearly ninety percent since 2010, though. So there's definitely progress.\n\nLet's include that statistic. It shows the trend is positive. We should aim for fifteen minutes total, so about five minutes per section. Shall we each take one section and then meet Thursday to practise?"
    :questions [{:id :l005-q1
                 :type :multiple-choice
                 :text "What percentage of global electricity does wind energy provide?"
                 :options ["Four percent" "Five percent" "Seven percent" "Nearly fifty percent"]
                 :correct 2
                 :explanation "Tom says wind energy provides around seven percent globally. The fifty percent figure is for Denmark specifically."
                 :spanish-hint "Cuidado: el 7% es global, el 50% es solo Dinamarca."}
                {:id :l005-q2
                 :type :true-false-not-given
                 :text "Solar energy production has tripled in the last five years."
                 :correct :true
                 :explanation "Maria says solar has tripled in just five years."
                 :spanish-hint "'Tripled' = se ha triplicado en cinco anos."}
                {:id :l005-q3
                 :type :multiple-choice
                 :text "What is identified as the main barrier to renewable energy adoption?"
                 :options ["Government regulations" "Cost of battery storage" "Lack of suitable land" "Public opposition"]
                 :correct 1
                 :explanation "They identify the cost of battery storage as the main barrier."
                 :spanish-hint "La barrera principal es el costo del almacenamiento de baterias."}
                {:id :l005-q4
                 :type :true-false-not-given
                 :text "They plan to give a twenty-minute presentation."
                 :correct :false
                 :explanation "They aim for fifteen minutes total, not twenty."
                 :spanish-hint "La presentacion sera de quince minutos, no veinte."}]}

   {:id :listening-006
    :title "Research Project Planning"
    :difficulty :upper-intermediate
    :topic "Education"
    :transcript "So, James, have you decided on a topic for your research project yet?\n\nI'm torn between two ideas, actually. One is about the effects of social media on teenage mental health, and the other is about how bilingualism affects cognitive development.\n\nBoth are interesting. The social media topic might be harder to get original data for, since everyone's writing about it. The bilingualism one could be more distinctive.\n\nThat's a good point. Plus, I speak Spanish and English, so I have some personal insight into bilingualism. I could survey other bilingual students on campus.\n\nExactly. That gives you primary data, which Professor Clarke always says strengthens a dissertation. How many participants would you need?\n\nI was thinking around fifty to sixty. The linguistics department has about two hundred bilingual students registered, so recruitment shouldn't be too difficult.\n\nYou'll need ethical approval first, though. That process takes about three weeks. I'd submit the application this week if I were you.\n\nRight. The deadline for the project proposal is December first, and the final submission is in April. So I've got a reasonable timeline.\n\nMake sure you include both quantitative data from the surveys and qualitative data from follow-up interviews. Mixed methods approaches tend to score well.\n\nGood advice. I'll draft an outline this weekend and send it to you for feedback. The literature review alone is going to take at least a month, so I need to get started."
    :questions [{:id :l006-q1
                 :type :multiple-choice
                 :text "Which research topic does James lean towards?"
                 :options ["Social media and mental health" "Bilingualism and cognitive development" "Language learning strategies" "Campus student wellbeing"]
                 :correct 1
                 :explanation "The conversation steers towards the bilingualism topic as more distinctive and relevant to James's personal experience."
                 :spanish-hint "James habla espanol e ingles, lo que hace el tema de bilinguismo mas personal."}
                {:id :l006-q2
                 :type :true-false-not-given
                 :text "James needs about fifty to sixty survey participants."
                 :correct :true
                 :explanation "James says he was thinking around fifty to sixty participants."
                 :spanish-hint "James dice que necesita entre 50 y 60 participantes."}
                {:id :l006-q3
                 :type :multiple-choice
                 :text "How long does the ethical approval process take?"
                 :options ["One week" "Two weeks" "Three weeks" "Four weeks"]
                 :correct 2
                 :explanation "The ethical approval process takes about three weeks."
                 :spanish-hint "La aprobacion etica tarda unas tres semanas (three weeks)."}
                {:id :l006-q4
                 :type :true-false-not-given
                 :text "The final submission deadline is in March."
                 :correct :false
                 :explanation "The final submission is in April, not March."
                 :spanish-hint "La entrega final es en abril (April), no marzo."}]}

   {:id :listening-007
    :title "Lecture: The History of Coffee"
    :difficulty :upper-intermediate
    :topic "History"
    :transcript "Today's lecture focuses on the fascinating history of coffee and how it became the world's second most traded commodity after oil.\n\nThe story begins in Ethiopia, where legend says a goat herder named Kaldi noticed his goats became unusually energetic after eating berries from a particular bush. This supposedly occurred around the ninth century, though the first verified cultivation of coffee was in Yemen during the fifteenth century.\n\nCoffee houses first appeared in the Ottoman Empire in the early sixteen hundreds and quickly became centres of intellectual discussion. When coffee reached Europe, it was initially met with suspicion. Some people called it the 'bitter invention of Satan.' However, Pope Clement the Eighth reportedly tried coffee and gave it his approval, which helped its acceptance across Catholic Europe.\n\nThe Dutch were the first Europeans to obtain live coffee plants, establishing plantations in their colonies in Java and Suriname. The French followed, with a single plant gifted to King Louis the Fourteenth eventually giving rise to most of the coffee grown in Central and South America today.\n\nBy the eighteenth century, coffee had become one of the world's most profitable export crops. Brazil emerged as the dominant producer, a position it maintains today, producing roughly a third of the world's coffee. Vietnam is the second-largest producer, followed by Colombia.\n\nThe modern coffee industry generates over one hundred billion dollars annually and employs an estimated twenty-five million farmers worldwide."
    :questions [{:id :l007-q1
                 :type :multiple-choice
                 :text "When was coffee first verifiably cultivated?"
                 :options ["Ninth century in Ethiopia" "Fifteenth century in Yemen" "Sixteenth century in the Ottoman Empire" "Seventeenth century in Java"]
                 :correct 1
                 :explanation "The first verified cultivation was in Yemen during the fifteenth century. The ninth century Ethiopian story is legend."
                 :spanish-hint "Diferencia entre la leyenda (siglo IX) y el cultivo verificado (siglo XV)."}
                {:id :l007-q2
                 :type :true-false-not-given
                 :text "Pope Clement the Eighth rejected coffee."
                 :correct :false
                 :explanation "The Pope tried coffee and gave it his approval, helping its acceptance."
                 :spanish-hint "El Papa aprobo el cafe, no lo rechazo."}
                {:id :l007-q3
                 :type :multiple-choice
                 :text "Which country is the world's largest coffee producer?"
                 :options ["Colombia" "Vietnam" "Ethiopia" "Brazil"]
                 :correct 3
                 :explanation "Brazil is the dominant producer, producing roughly a third of world coffee."
                 :spanish-hint "Brasil produce un tercio del cafe mundial."}
                {:id :l007-q4
                 :type :true-false-not-given
                 :text "Coffee employs around twenty-five million farmers globally."
                 :correct :true
                 :explanation "The lecture states it employs an estimated twenty-five million farmers worldwide."
                 :spanish-hint "Veinticinco millones de agricultores en todo el mundo."}]}

   {:id :listening-008
    :title "Lecture: Ocean Acidification"
    :difficulty :advanced
    :topic "Science"
    :transcript "In this session, we'll examine ocean acidification, a phenomenon that has been called climate change's equally evil twin.\n\nThe ocean absorbs approximately thirty percent of the carbon dioxide released into the atmosphere. While this has slowed atmospheric warming, it has come at a significant cost. When CO2 dissolves in seawater, it forms carbonic acid, lowering the water's pH level. Since the Industrial Revolution, ocean acidity has increased by roughly thirty percent.\n\nThe most immediate victims are organisms that build calcium carbonate shells or skeletons, including corals, molluscs, and certain types of plankton called coccolithophores. As the water becomes more acidic, it becomes harder for these organisms to form and maintain their protective structures. Laboratory experiments have shown that under projected end-of-century conditions, coral growth rates could decline by as much as sixty percent.\n\nThe implications extend far beyond individual species. Coral reefs support approximately twenty-five percent of all marine species despite covering less than one percent of the ocean floor. Their degradation would trigger cascading effects throughout marine food webs.\n\nWhat makes this problem particularly challenging is its inertia. Even if carbon emissions were halted tomorrow, the ocean would continue to acidify for decades due to the slow mixing of surface and deep waters. Current projections suggest that by 2100, ocean pH could drop by an additional 0.3 to 0.4 units, representing a one hundred to one hundred and fifty percent increase in acidity compared to pre-industrial levels.\n\nResearchers are exploring several mitigation strategies, from enhanced weathering of alkaline minerals to direct ocean alkalinity enhancement, but these remain experimental."
    :questions [{:id :l008-q1
                 :type :multiple-choice
                 :text "What percentage of atmospheric CO2 does the ocean absorb?"
                 :options ["Ten percent" "Twenty percent" "Thirty percent" "Fifty percent"]
                 :correct 2
                 :explanation "The lecture states the ocean absorbs approximately thirty percent of CO2 released."
                 :spanish-hint "El oceano absorbe aproximadamente el treinta por ciento del CO2."}
                {:id :l008-q2
                 :type :true-false-not-given
                 :text "Coral reefs cover about five percent of the ocean floor."
                 :correct :false
                 :explanation "Coral reefs cover less than one percent of the ocean floor."
                 :spanish-hint "Los arrecifes cubren menos del uno por ciento del fondo marino."}
                {:id :l008-q3
                 :type :multiple-choice
                 :text "By how much could coral growth rates decline under projected conditions?"
                 :options ["Twenty percent" "Forty percent" "Sixty percent" "Eighty percent"]
                 :correct 2
                 :explanation "Laboratory experiments show coral growth rates could decline by as much as sixty percent."
                 :spanish-hint "El crecimiento de corales podria disminuir hasta un sesenta por ciento."}
                {:id :l008-q4
                 :type :true-false-not-given
                 :text "Scientists have found effective solutions to reverse ocean acidification."
                 :correct :false
                 :explanation "The mitigation strategies mentioned are described as experimental, not proven solutions."
                 :spanish-hint "Las estrategias son experimentales, no soluciones comprobadas."}]}

   {:id :listening-009
    :title "The Economics of Automation"
    :difficulty :advanced
    :topic "Economics"
    :transcript "The impact of automation on employment has been debated since the Luddites smashed textile machinery in early nineteenth-century England. Today, advances in artificial intelligence and robotics have reignited this debate with new urgency.\n\nA landmark study from Oxford University estimated that forty-seven percent of jobs in the United States were at high risk of automation within the next two decades. However, this figure has been criticised for focusing on tasks rather than entire occupations. A more nuanced analysis by the OECD suggested that only about fourteen percent of jobs across developed economies face a high probability of automation.\n\nThe historical evidence suggests a more complex picture. While specific jobs have certainly been eliminated by technology, new categories of employment have consistently emerged. The introduction of ATMs, for example, was expected to devastate bank teller employment. Instead, the number of bank branches actually increased, as the reduced cost per branch made expansion viable. Tellers' roles simply shifted from cash handling to customer service and financial advice.\n\nNevertheless, the current wave of automation differs from previous technological revolutions in its speed and scope. Previous shifts affected primarily manual labour, whereas artificial intelligence threatens knowledge work as well. Legal research, medical diagnosis, and even creative tasks like writing and design are now within the capability of machine learning systems.\n\nEconomists broadly agree on three policy responses: investing heavily in education and retraining programmes, strengthening social safety nets during transition periods, and exploring new models of work such as reduced working hours or universal basic income."
    :questions [{:id :l009-q1
                 :type :multiple-choice
                 :text "According to the OECD analysis, what percentage of jobs face high automation risk?"
                 :options ["Fourteen percent" "Twenty-five percent" "Forty-seven percent" "Sixty percent"]
                 :correct 0
                 :explanation "The OECD suggested about fourteen percent, which is lower than the Oxford study's forty-seven percent."
                 :spanish-hint "La OCDE (OECD) dice catorce por ciento; Oxford dijo cuarenta y siete."}
                {:id :l009-q2
                 :type :true-false-not-given
                 :text "ATMs led to a decrease in the number of bank branches."
                 :correct :false
                 :explanation "The number of bank branches actually increased after ATMs were introduced."
                 :spanish-hint "Los cajeros automaticos NO redujeron las sucursales bancarias; aumentaron."}
                {:id :l009-q3
                 :type :multiple-choice
                 :text "How does current automation differ from previous technological revolutions?"
                 :options ["It only affects manual labour" "It is slower but more widespread" "It threatens knowledge work as well as manual labour" "It primarily affects the service sector"]
                 :correct 2
                 :explanation "The lecture states that AI threatens knowledge work as well, unlike previous shifts that primarily affected manual labour."
                 :spanish-hint "La IA amenaza tambien el trabajo intelectual, no solo el manual."}
                {:id :l009-q4
                 :type :true-false-not-given
                 :text "All economists support universal basic income as a response."
                 :correct :not-given
                 :explanation "UBI is listed as one of several options being explored, but it's not stated that all economists support it."
                 :spanish-hint "El UBI es una opcion mencionada, pero no dice que todos los economistas lo apoyen."}]}

   {:id :listening-010
    :title "Neuroscience of Decision-Making"
    :difficulty :advanced
    :topic "Science"
    :transcript "This lecture examines what neuroscience has revealed about how humans make decisions, and why our choices are often less rational than we believe.\n\nTraditional economic theory assumed humans were rational agents who carefully weighed costs and benefits before making choices. However, decades of research in behavioural neuroscience have thoroughly dismantled this assumption.\n\nThe brain's decision-making process involves two distinct systems. System one, associated with the amygdala and ventromedial prefrontal cortex, operates automatically and quickly, relying on emotion and intuition. System two, centred in the dorsolateral prefrontal cortex, is slower, more deliberate, and requires conscious effort. Most daily decisions are made by system one, which is efficient but prone to systematic errors known as cognitive biases.\n\nOne of the most well-documented biases is loss aversion. Brain imaging studies have shown that the neural response to losing a sum of money is approximately twice as strong as the response to gaining the same amount. This asymmetry means people will often reject objectively favourable gambles simply because the potential loss feels disproportionately painful.\n\nAnother significant finding involves decision fatigue. Research has demonstrated that the quality of our decisions deteriorates after making many choices in succession. A famous study of Israeli judges found that the likelihood of granting parole dropped from roughly sixty-five percent at the start of a session to nearly zero just before a food break, then jumped back up after eating.\n\nThese insights have practical implications for everything from marketing to public policy. The field of choice architecture, popularised by Richard Thaler and Cass Sunstein, uses understanding of cognitive biases to design environments that nudge people toward better decisions without restricting their freedom of choice."
    :questions [{:id :l010-q1
                 :type :multiple-choice
                 :text "Which brain system is responsible for quick, automatic decisions?"
                 :options ["System two" "The dorsolateral prefrontal cortex" "System one" "The hippocampus"]
                 :correct 2
                 :explanation "System one operates automatically and quickly, relying on emotion and intuition."
                 :spanish-hint "Sistema uno = rapido y automatico. Sistema dos = lento y deliberado."}
                {:id :l010-q2
                 :type :true-false-not-given
                 :text "The brain responds equally to gains and losses of the same amount."
                 :correct :false
                 :explanation "Loss aversion means the neural response to losing is approximately twice as strong as to gaining."
                 :spanish-hint "Perder se siente el doble de fuerte que ganar la misma cantidad."}
                {:id :l010-q3
                 :type :multiple-choice
                 :text "In the study of Israeli judges, what happened to parole rates before a food break?"
                 :options ["They increased to seventy percent" "They remained stable at fifty percent" "They dropped to nearly zero" "They fluctuated randomly"]
                 :correct 2
                 :explanation "Parole likelihood dropped to nearly zero before food breaks, then recovered after eating."
                 :spanish-hint "Las tasas de libertad condicional bajaron a casi cero antes del descanso."}
                {:id :l010-q4
                 :type :true-false-not-given
                 :text "Choice architecture was developed by Daniel Kahneman."
                 :correct :false
                 :explanation "Choice architecture was popularised by Richard Thaler and Cass Sunstein, not Kahneman."
                 :spanish-hint "Fue popularizado por Thaler y Sunstein, no por Kahneman."}]}])
