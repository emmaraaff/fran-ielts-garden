(ns garden.content.speaking)

(def topics
  [{:id :speaking-001
    :title "Hometown & Living"
    :difficulty :intermediate
    :topic "Home"
    :part-1 [{:question "Where do you live? Can you describe your neighbourhood?"}
             {:question "What do you like most about the area where you live?"}
             {:question "How long have you lived there?"}
             {:question "Would you prefer to live somewhere else? Why or why not?"}]
    :part-2 {:cue-card "Describe a place in your city or town that you enjoy visiting.\n\nYou should say:\n- where it is\n- how often you go there\n- what you do there\n\nand explain why you enjoy visiting this place."}
    :part-3 [{:question "What makes a neighbourhood a good place to live?"}
             {:question "Do you think cities are becoming better or worse places to live?"}
             {:question "How do you think technology has changed the way people experience their neighbourhoods?"}]
    :model-answer-outline "Part 1: Mention your area, describe key features (parks, shops, transport), explain what you enjoy (convenience, community), state how long you've been there.\n\nPart 2: Name a specific place (park, cafe, market). Describe location, visit frequency (weekly, monthly). Activities you do there. Why it's special - atmosphere, memories, people.\n\nPart 3: Discuss safety, community, amenities, green spaces. Consider pollution, crowding vs opportunity, culture. Talk about delivery apps, remote work, online communities."
    :pronunciation-focus [{:word "neighbourhood" :phoneme "/ˈneɪbəhʊd/" :tip "The 'eigh' sounds like 'ay' in 'day', not like Spanish 'ei'. Stress is on the first syllable."}
                          {:word "comfortable" :phoneme "/ˈkʌmftəbəl/" :tip "Only 3 syllables in natural speech: CUMF-tuh-bull. Don't add a vowel after 'for'."}
                          {:word "live" :phoneme "/lɪv/" :tip "Short /ɪ/ like 'bit', not long /iː/ like 'leave'. In Spanish there's no distinction."}]}

   {:id :speaking-002
    :title "Hobbies & Free Time"
    :difficulty :intermediate
    :topic "Leisure"
    :part-1 [{:question "What do you enjoy doing in your free time?"}
             {:question "Have your hobbies changed since you were a child?"}
             {:question "Do you prefer indoor or outdoor activities?"}
             {:question "Is there a new hobby you'd like to try?"}]
    :part-2 {:cue-card "Describe a hobby or activity that you enjoy doing regularly.\n\nYou should say:\n- what the activity is\n- when and where you do it\n- who you do it with, if anyone\n\nand explain why you find this activity enjoyable."}
    :part-3 [{:question "Why do you think hobbies are important for people?"}
             {:question "Do young people today have enough free time for hobbies?"}
             {:question "How has the internet changed the types of hobbies people have?"}]
    :model-answer-outline "Part 1: Name 2-3 activities. Compare childhood hobbies (playing outside, drawing) vs now. State preference with reason. Mention something you'd like to learn.\n\nPart 2: Choose one hobby. When/where - weekends at home, evenings at a park. Alone or with friends. Why enjoyable - relaxing, challenging, social, creative.\n\nPart 3: Discuss stress relief, social connection, personal growth. Consider school pressure, screen time, structured activities. Talk about gaming, online communities, content creation."
    :pronunciation-focus [{:word "enjoyable" :phoneme "/ɪnˈdʒɔɪəbəl/" :tip "The 'j' in English 'enjoy' is /dʒ/, tongue touches roof of mouth. Not Spanish /x/ or /j/."}
                          {:word "regularly" :phoneme "/ˈreɡjələli/" :tip "Stress on first syllable. The 'g' is hard like 'go', not soft like Spanish 'g' before 'u'."}
                          {:word "leisure" :phoneme "/ˈleʒə/" :tip "The 's' sounds like /ʒ/ (like the 's' in 'vision'). This sound doesn't exist in Spanish."}]}

   {:id :speaking-003
    :title "Food & Cooking"
    :difficulty :intermediate
    :topic "Food"
    :part-1 [{:question "What is your favourite food? Why do you like it?"}
             {:question "Do you enjoy cooking? How often do you cook?"}
             {:question "What kinds of food are popular in your country?"}
             {:question "Have your eating habits changed in recent years?"}]
    :part-2 {:cue-card "Describe a meal that you particularly enjoyed.\n\nYou should say:\n- what the meal was\n- where you had it\n- who you had it with\n\nand explain why this meal was so memorable."}
    :part-3 [{:question "How important is it for families to eat meals together?"}
             {:question "Do you think people eat less healthily now than in the past?"}
             {:question "Should governments do more to promote healthy eating?"}]
    :model-answer-outline "Part 1: Name a dish, explain taste/texture/memories. Describe cooking frequency and skill level. Mention national dishes. Discuss diet changes - healthier, international food.\n\nPart 2: Describe a specific meal - restaurant dinner, home-cooked celebration, holiday meal. Who was there. The food itself - flavours, courses. Why memorable - occasion, company, taste, atmosphere.\n\nPart 3: Discuss bonding, communication, nutrition awareness. Compare processed food, fast food, traditional diets. Consider education, taxes on unhealthy food, school meals."
    :pronunciation-focus [{:word "vegetables" :phoneme "/ˈvedʒtəbəlz/" :tip "Three syllables: VEJ-tuh-bullz. The 'g' is soft /dʒ/. Many Spanish speakers say 'veh-heh-TAH-bles'."}
                          {:word "healthy" :phoneme "/ˈhelθi/" :tip "The 'th' /θ/ is made with tongue between teeth. Similar to Castilian Spanish 'z' but NOT Latin American 's'."}
                          {:word "recipe" :phoneme "/ˈresɪpi/" :tip "Three syllables: RES-ih-pee. Stress on first syllable. Not 'reh-SEE-pay' as the spelling might suggest."}]}

   {:id :speaking-004
    :title "Travel & Holidays"
    :difficulty :intermediate
    :topic "Travel"
    :part-1 [{:question "Do you enjoy travelling? Where have you been recently?"}
             {:question "Do you prefer beach holidays or city breaks?"}
             {:question "How do you usually plan your trips?"}
             {:question "What is the best place you have ever visited?"}]
    :part-2 {:cue-card "Describe a memorable trip or holiday you have taken.\n\nYou should say:\n- where you went and when\n- who you travelled with\n- what you did during the trip\n\nand explain what made this trip so memorable."}
    :part-3 [{:question "Why do you think international travel has become so popular?"}
             {:question "What are the negative effects of mass tourism on local communities?"}
             {:question "Do you think virtual travel experiences could replace real travel in the future?"}]
    :model-answer-outline "Part 1: Express enthusiasm, mention recent trips. State preference with reasons. Describe planning style - apps, guidebooks, spontaneous. Name your favourite destination with reasons.\n\nPart 2: Specific trip - where, when, companions. Activities - sightseeing, food, adventure, relaxation. What made it special - unexpected experience, beautiful scenery, cultural encounter, personal significance.\n\nPart 3: Discuss cheaper flights, social media inspiration, globalisation. Consider overcrowding, environmental damage, cultural erosion, rising costs. Evaluate VR tourism - convenience vs real experience."
    :pronunciation-focus [{:word "tourism" :phoneme "/ˈtʊərɪzəm/" :tip "The 'ou' sounds like /ʊə/ (like 'tour'). Stress on first syllable. Not 'too-RISS-mo'."}
                          {:word "adventure" :phoneme "/ədˈventʃə/" :tip "The 'ture' ending is /tʃə/, like 'ch' + schwa. Stress on second syllable."}
                          {:word "beach" :phoneme "/biːtʃ/" :tip "Long /iː/ vowel. Be careful: /bɪtʃ/ (short vowel) is a very different word! Keep it long: 'beeeech'."}]}

   {:id :speaking-005
    :title "Education & Learning"
    :difficulty :upper-intermediate
    :topic "Education"
    :part-1 [{:question "What subject did you enjoy most at school?"}
             {:question "Do you think the education system in your country is effective?"}
             {:question "How do you prefer to learn new things?"}]
    :part-2 {:cue-card "Describe a skill that you learned outside of school.\n\nYou should say:\n- what the skill is\n- how you learned it\n- how long it took you to learn\n\nand explain how this skill has been useful to you."}
    :part-3 [{:question "How has technology changed the way people learn?"}
             {:question "Do you think university education is necessary for success?"}
             {:question "What role should teachers play in the age of artificial intelligence?"}]
    :model-answer-outline "Part 1: Name subject and explain why. Evaluate system - strengths and weaknesses. Describe learning style: visual, practice-based, reading, discussion.\n\nPart 2: Name the skill (cooking, coding, instrument, language). How - YouTube, practice, mentor, trial and error. Timeline. Practical benefits in daily life or career.\n\nPart 3: Discuss online courses, interactive apps, access to information. Debate degree vs experience, entrepreneurship, vocational training. Consider AI tutoring, teachers as mentors/facilitators, emotional support."
    :pronunciation-focus [{:word "knowledge" :phoneme "/ˈnɒlɪdʒ/" :tip "The 'k' is silent. Two syllables: NOL-ij. Not 'k-now-LED-ge'."}
                          {:word "education" :phoneme "/ˌedjuˈkeɪʃən/" :tip "Four syllables with stress on third: ed-yoo-KAY-shun. The /ʃ/ (sh) sound doesn't exist in Spanish."}
                          {:word "useful" :phoneme "/ˈjuːsfəl/" :tip "The 's' is unvoiced /s/, not /z/. Two syllables: YOOS-ful."}]}

   {:id :speaking-006
    :title "Technology & Daily Life"
    :difficulty :upper-intermediate
    :topic "Technology"
    :part-1 [{:question "How often do you use your smartphone? What for?"}
             {:question "What piece of technology could you not live without?"}
             {:question "Do you think children spend too much time on screens?"}]
    :part-2 {:cue-card "Describe a piece of technology that has had a significant impact on your daily life.\n\nYou should say:\n- what the technology is\n- when you started using it\n- how you use it in your daily routine\n\nand explain why it has been so important to you."}
    :part-3 [{:question "How do you think artificial intelligence will change everyday life in the next decade?"}
             {:question "Are there any technologies you think have had a negative impact on society?"}
             {:question "Should governments regulate how technology companies use personal data?"}]
    :model-answer-outline "Part 1: Describe frequency and uses (communication, work, entertainment). Name the essential device/app with reasons. Discuss screen time for children - pros and cons.\n\nPart 2: Choose one - smartphone, laptop, specific app. When you started. Daily uses - work, communication, organisation, entertainment. Importance - efficiency, connection, information access.\n\nPart 3: Discuss automation, healthcare AI, smart homes, personalised services. Consider social media addiction, privacy concerns, job displacement. Argue for regulation - GDPR example, data protection, transparency."
    :pronunciation-focus [{:word "technology" :phoneme "/tekˈnɒlədʒi/" :tip "Stress on second syllable: tek-NOL-uh-jee. Not 'tech-no-lo-GEE-ah' as in Spanish."}
                          {:word "privacy" :phoneme "/ˈprɪvəsi/" :tip "Short /ɪ/ in first syllable: PRIV-uh-see (British). Americans say PRAI-vuh-see. Both are correct."}
                          {:word "significant" :phoneme "/sɪɡˈnɪfɪkənt/" :tip "Stress on second syllable: sig-NIF-ih-kunt. Not 'sig-nee-fee-KAHN-tay'."}]}

   {:id :speaking-007
    :title "Work & Career"
    :difficulty :upper-intermediate
    :topic "Work"
    :part-1 [{:question "What do you do for a living, or what would you like to do?"}
             {:question "What do you think makes a job satisfying?"}
             {:question "Would you prefer to work for a company or be self-employed?"}]
    :part-2 {:cue-card "Describe a job that you think would be very rewarding.\n\nYou should say:\n- what the job is\n- what qualifications or skills it requires\n- why you think it would be rewarding\n\nand explain whether you would like to do this job yourself."}
    :part-3 [{:question "Do you think work-life balance has improved or worsened in recent years?"}
             {:question "How important is job satisfaction compared to salary?"}
             {:question "What impact has remote working had on the way people view their careers?"}]
    :model-answer-outline "Part 1: Describe current role or aspirations. Discuss satisfaction factors: purpose, colleagues, growth, creativity, pay. Compare employment vs self-employment - stability vs freedom.\n\nPart 2: Name a job (doctor, teacher, architect, chef). Required qualifications and personal qualities. Why rewarding - helping others, creativity, challenge, impact. Whether you'd want to do it - honest evaluation.\n\nPart 3: Discuss flexible hours, remote work, but also always-connected culture. Compare purpose vs money - Maslow's hierarchy. Talk about location independence, changing loyalty, portfolio careers."
    :pronunciation-focus [{:word "rewarding" :phoneme "/rɪˈwɔːdɪŋ/" :tip "The 'w' is a rounded lip sound. In Spanish, /w/ often becomes /gu/. Keep lips rounded without touching teeth."}
                          {:word "career" :phoneme "/kəˈrɪə/" :tip "Stress on second syllable: kuh-REER. Not 'KA-rrer' like Spanish 'carrera'. The vowels are different."}
                          {:word "salary" :phoneme "/ˈsæləri/" :tip "The /æ/ vowel in 'sal' is between Spanish /a/ and /e/. Open your mouth wide: SAL-uh-ree."}]}

   {:id :speaking-008
    :title "Environment & Nature"
    :difficulty :advanced
    :topic "Environment"
    :part-1 [{:question "Are you concerned about environmental issues? Which ones?"}
             {:question "What do you do personally to help the environment?"}
             {:question "How has the environment in your area changed over the years?"}]
    :part-2 {:cue-card "Describe an environmental problem that concerns you.\n\nYou should say:\n- what the problem is\n- how it affects people and the planet\n- what is being done about it\n\nand explain what you think individuals can do to help."}
    :part-3 [{:question "To what extent should economic development be sacrificed for environmental protection?"}
             {:question "Do you think international agreements like the Paris Accord are effective?"}
             {:question "How can developing countries balance economic growth with environmental responsibility?"}]
    :model-answer-outline "Part 1: Name specific concerns (climate change, plastic pollution, deforestation). Personal actions - recycling, reducing consumption, transport choices. Local changes - more extreme weather, urbanisation, pollution.\n\nPart 2: Choose one problem - ocean plastic, air pollution, deforestation, loss of biodiversity. Effects on health, ecosystems, livelihoods. Current measures - government policies, NGOs, corporate pledges. Individual actions - reduce, reuse, support sustainable brands, vote.\n\nPart 3: Discuss green economy, sustainable development, cost of inaction. Evaluate enforcement, accountability, developing vs developed nation responsibilities. Consider technology transfer, green investment, leapfrogging dirty industry."
    :pronunciation-focus [{:word "environment" :phoneme "/ɪnˈvaɪrənmənt/" :tip "The 'v' requires top teeth on lower lip. Spanish speakers often use /b/ (both lips). Four syllables: in-VY-run-munt."}
                          {:word "pollution" :phoneme "/pəˈluːʃən/" :tip "The /ʃ/ (sh) sound in '-tion' doesn't exist in Spanish. Tongue is wide and near the roof, not touching."}
                          {:word "species" :phoneme "/ˈspiːʃiːz/" :tip "Two /ʃ/ sounds (sh) and long vowels: SPEE-sheez. Not 'es-PEH-sees' like Spanish 'especies'."}]}

   {:id :speaking-009
    :title "Health & Wellbeing"
    :difficulty :advanced
    :topic "Health"
    :part-1 [{:question "What do you do to stay healthy?"}
             {:question "How important is mental health compared to physical health?"}
             {:question "Has your attitude towards health changed as you've gotten older?"}]
    :part-2 {:cue-card "Describe something you do to maintain your physical or mental health.\n\nYou should say:\n- what the activity is\n- how often you do it\n- how you started doing it\n\nand explain how this activity benefits your health."}
    :part-3 [{:question "Should healthcare be free for everyone, regardless of income?"}
             {:question "To what extent are individuals responsible for their own health?"}
             {:question "How has the understanding of mental health changed in recent decades?"}]
    :model-answer-outline "Part 1: Exercise, diet, sleep habits, social connection. Discuss equal importance and interconnection. Reflect on changes - more awareness, different priorities.\n\nPart 2: Choose activity - running, yoga, meditation, walking, cooking healthy food. Frequency. Origin story - recommendation, stress, health scare, curiosity. Benefits - energy, mood, sleep, confidence, stress reduction.\n\nPart 3: Discuss universal healthcare vs insurance models, equity, funding. Balance personal responsibility (lifestyle choices) with social determinants (poverty, education, access). Talk about reduced stigma, workplace wellbeing, therapy normalisation."
    :pronunciation-focus [{:word "health" :phoneme "/helθ/" :tip "End with /θ/ - tongue between teeth. Many Spanish speakers say /hels/ or /helt/. Practice: 'hel-th'."}
                          {:word "mental" :phoneme "/ˈmentəl/" :tip "The 't' between vowels is a clear /t/ in British English, not a flap. Don't make it sound like Spanish 'mental' with rolled emphasis."}
                          {:word "anxiety" :phoneme "/æŋˈzaɪəti/" :tip "The 'x' is /ŋz/ (like ng + z). Four syllables: ang-ZY-uh-tee. Not 'an-see-eh-DAD'."}]}

   {:id :speaking-010
    :title "Globalisation & Culture"
    :difficulty :advanced
    :topic "Society"
    :part-1 [{:question "How has globalisation affected your country?"}
             {:question "Do you think it's important to preserve local traditions?"}
             {:question "What aspects of other cultures do you find most interesting?"}]
    :part-2 {:cue-card "Describe a cultural tradition from your country that you think is important.\n\nYou should say:\n- what the tradition is\n- when and how it is celebrated\n- who participates in it\n\nand explain why you think this tradition should be preserved."}
    :part-3 [{:question "Is globalisation leading to a loss of cultural identity?"}
             {:question "How can countries benefit from cultural exchange without losing their own traditions?"}
             {:question "Do you think English becoming a global language is a positive or negative development?"}]
    :model-answer-outline "Part 1: Discuss international brands, media, food, migration in your country. Argue for preservation - identity, history, community bonds. Mention specific aspects - festivals, art, philosophy, cuisine.\n\nPart 2: Choose a tradition (Fiestas Patrias, Dia de Muertos, carnival, harvest festival). Describe timing, activities, food, music. Who takes part - families, communities, regions. Why preserve - identity, intergenerational connection, tourism, pride.\n\nPart 3: Discuss homogenisation vs hybridisation, McDonald's vs fusion cuisine. Suggest education, language preservation, supporting local arts, cultural policies. Evaluate English - access to opportunity vs linguistic imperialism, role of bilingualism."
    :pronunciation-focus [{:word "culture" :phoneme "/ˈkʌltʃə/" :tip "The '-ture' ending is /tʃə/ (like 'ch' + schwa). Not 'kool-TOO-rah'. Two syllables: KUL-chuh."}
                          {:word "globalisation" :phoneme "/ˌɡləʊbəlaɪˈzeɪʃən/" :tip "Five syllables with stress on fourth: glo-bul-eye-ZAY-shun. The /ʃ/ in '-tion' is 'sh' not 'see-on'."}
                          {:word "identity" :phoneme "/aɪˈdentɪti/" :tip "Starts with /aɪ/ like 'eye', not /ee/ like Spanish 'identidad'. Stress on second syllable: eye-DEN-tih-tee."}]}])
