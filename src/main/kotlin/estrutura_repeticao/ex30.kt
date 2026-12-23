package org.example.estrutura_repeticao

fun main(){
    println("Preço do pão: R$ ")
    val valor = readln().toDouble()

    println("Panificadora Pão de Ontem - Tabela de preços")
    for (i in 1..50)
        println("$i - R$ " + "%.2f".format(i * valor))
}