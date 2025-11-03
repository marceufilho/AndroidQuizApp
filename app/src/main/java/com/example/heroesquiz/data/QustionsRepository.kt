package com.example.heroesquiz.data

val question1 = Question(
    question = "Qual dessas qualidades mais te representa?",
    options = listOf(
        "Coragem e senso de justiça",
        "Inteligência e criatividade",
        "Força e intensidade emocional",
        "Confiança e espírito aventureiro"
    ),
    mapAnswers = mapOf(
        0 to "Capitão América",   // a) Coragem e senso de justiça
        1 to "Homem de Ferro",    // b) Inteligência e criatividade
        2 to "Hulk",              // c) Força e intensidade emocional
        3 to "Thor"               // d) Confiança e espírito aventureiro
    )
)

val question2 = Question(
    question = "Qual seria sua reação diante de um grande desafio?",
    options = listOf(
        "Planejar cada passo com estratégia",
        "Criar uma invenção para resolver o problema",
        "Enfrentar de frente sem pensar duas vezes",
        "Confiar no seu instinto e deixar o destino guiar"
    ),
    mapAnswers = mapOf(
        0 to "Capitão América",   // a) Planejar cada passo com estratégia
        1 to "Homem de Ferro",    // b) Criar uma invenção para resolver o problema
        2 to "Hulk",              // c) Enfrentar de frente sem pensar duas vezes
        3 to "Thor"
    )
)

val question3 = Question(
    question = "Qual ambiente te atrai mais?",
    options = listOf(
        "Um laboratório cheio de tecnologia",
        "Uma floresta isolada e tranquila",
        "Um campo de batalha com aliados fiéis",
        "Um reino distante e mágico"
    ),
    mapAnswers = mapOf(
        0 to "Homem de Ferro",    // a) Um laboratório cheio de tecnologia
        1 to "Hulk",              // b) Uma floresta isolada e tranquila
        2 to "Capitão América",   // c) Um campo de batalha com aliados fiéis
        3 to "Thor"
    )
)

val question4 = Question(
    question = "Qual dessas frases combina com sua personalidade?",
    options = listOf(
        "A lógica resolve tudo.",
        "Nada supera o poder da união.",
        "Deixe a força interior falar por você.",
        "A verdadeira sabedoria vem dos deuses."
    ),
    mapAnswers = mapOf(
        0 to "Homem de Ferro",    // a) A lógica resolve tudo.
        1 to "Capitão América",   // b) Nada supera o poder da união.
        2 to "Hulk",              // c) Deixe a força interior falar por você.
        3 to "Thor"
    )
)

val question5 = Question(
    question = "Se você tivesse um poder especial, qual seria?",
    options = listOf(
        "Superinteligência e tecnologia avançada",
        "Força ilimitada e resistência",
        "Coragem sobre-humana e liderança",
        "Domínio dos trovões e do martelo"
    ),
    mapAnswers = mapOf(
        0 to "Homem de Ferro",    // a) Superinteligência e tecnologia avançada
        1 to "Hulk",              // b) Força ilimitada e resistência
        2 to "Capitão América",   // c) Coragem sobre-humana e liderança
        3 to "Thor"
    )
)