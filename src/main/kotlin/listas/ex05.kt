package org.example.listas

fun main(){
    val numeros = mutableListOf<Int>()
    val impares = mutableListOf<Int>()
    val pares = mutableListOf<Int>()

    for (i in 1..20){
        print("Informe um número: ")
        val num = readln().toInt()

        numeros.add(num)

        when(num % 2){
            0 -> pares.add(num)
            else -> impares.add(num)
        }
    }

    println(numeros.joinToString(", "))
    println(pares.joinToString(", "))
    println(impares.joinToString(", "))
}