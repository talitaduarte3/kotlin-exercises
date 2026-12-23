package org.example.estrutura_repeticao

fun main(){
    val numeros = mutableListOf<Int>()
    val alturas = mutableListOf<Double>()

    for  (i in 1..2){
        print("Informe o número de aluno: ")
        numeros.add(readln().toInt())
        print("Informe a altura do aluno: ")
        alturas.add(readln().toDouble())
    }


    println("\n-- Aluno mais alto --")
    var indice = alturas.indexOf(alturas.min())

    println("Número: ${numeros[indice]}")
    println("Altura: ${alturas[indice]}")

    println("\n-- Aluno mais baixo --")
    indice = alturas.indexOf(alturas.max())

    println("Número: ${numeros[indice]}")
    println("Altura: ${alturas[indice]}")
}