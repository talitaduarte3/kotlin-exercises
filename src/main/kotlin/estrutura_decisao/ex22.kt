package org.example.estrutura_decisao

fun main() {
    print("Informe um número: ")
    val numero = readln().toInt()

    if(numero % 2 == 0)
        println("$numero é PAR")
    else
        println("$numero é ÍMPAR")
}