package org.example.estrutura_repeticao

fun main(){
    print("Informe um numero: ")
    val num = readln().toInt()

    for(i in 1..10){
        println("$num X $i = ${num*i}")
    }
}
