package org.example.estrutura_repeticao

fun main(){
    val numeros = mutableListOf<Int>()

    for(i in 1..5){
        print("Informe o número: ")
        numeros.add(readln().toInt())
    }

    println("Maior número: ${numeros.maxOrNull()}")
}