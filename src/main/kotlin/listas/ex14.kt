package org.example.listas

fun main(){
    val perguntas = listOf(
        "Telefonou para a vítima?",
        "Esteve no local do crime?",
        "Mora perto da vítima?",
        "Devia para a vítima?",
        "Já trabalhou com a vítima?"
    )

    var contador = 0

    perguntas.forEach {
        print("$it ")
        val resposta = readln().uppercase()
        if (resposta == "S") contador++
    }

    when (contador) {
        5 -> println("Assassino")
        3, 4 -> println("Cúmplice")
        2 -> println("Suspeita")
        else -> println("Inocente")
    }
}