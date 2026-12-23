package org.example.estrutura_repeticao

fun main(){
    for (i in 1..20)
        println("$i")

    println("-----")

    for (i in 1..20)
        print("$i" + if (i == 20) "" else ", ")
}