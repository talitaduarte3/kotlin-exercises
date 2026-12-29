package org.example.estrutura_decisao

fun main() {
    val numeros = mutableListOf<Int>()

    for(i in 1..3){
        print("Informe um número: ")
        val numero = readln().toInt()
        numeros.add(numero)
    }

    numeros.sortDescending()

    print("-> ")
    for (i in numeros)
        print("$i ")
}