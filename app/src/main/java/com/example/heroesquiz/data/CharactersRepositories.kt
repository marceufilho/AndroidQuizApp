package com.example.heroesquiz.data

import android.net.Uri
import com.example.heroesquiz.R

val hulk = Character(
    name = "Hulk",
    desciption = "Você é como o Hulk: intenso, autêntico e poderoso. Suas emoções são fortes e verdadeiras, e quando algo importa pra você, ninguém te segura. Apesar da força bruta, existe um coração nobre e protetor dentro de você, sempre buscando equilíbrio.",
    image = Uri.parse("android.resource://com.example.heroesquiz/${R.drawable.hulk}")
)

val homemDeFerro = Character(
    name = "Homem de Ferro",
    desciption = "Você é como o Homem de Ferro: inteligente, criativo e movido por desafios. Gosta de resolver problemas com engenhosidade e não tem medo de inovar. Sua mente está sempre um passo à frente e você transforma ideias em realidade com estilo e confiança.",
    image = Uri.parse("android.resource://com.example.heroesquiz/${R.drawable.homem}")
)

val thor = Character(
    name = "Thor",
    desciption = "Você é como Thor: confiante, carismático e guiado pelo instinto. Tem uma conexão natural com o desconhecido e acredita no poder do destino. Sua presença é magnética e você inspira força, coragem e sabedoria por onde passa.",
    image = Uri.parse("android.resource://com.example.heroesquiz/${R.drawable.thor}")
)

val capitaoAmerica = Character(
    name = "Capitão América",
    desciption = "Você é como o Capitão América: leal, corajoso e guiado por um forte senso de justiça. Gosta de agir com estratégia, valoriza o trabalho em equipe e sempre coloca o bem coletivo acima de tudo. Seu espírito de liderança inspira quem está ao seu redor.",
    image = Uri.parse("android.resource://com.example.heroesquiz/${R.drawable.capitao}")
)