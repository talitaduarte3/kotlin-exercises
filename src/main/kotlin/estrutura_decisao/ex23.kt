package org.example.estrutura_decisao

import kotlin.math.floor

fun main() {
    print("Informe um número: ")
    val numero = readln().toDouble()

    if((numero - floor(numero)) == 0.0)
        println("$numero não é decimal!")
    else
        println("$numero é decimal!")
}