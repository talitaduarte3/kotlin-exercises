package org.example.estrutura_repeticao

fun main(){
    var pares = 0
    var impares = 0

    for (i in 1..10){
        print("Informe o ${i}º número inteiro: ")
        val num = readln().toInt()
        if (num % 2 == 0) pares++ else impares++
    }

    println("Quantidade de pares: $pares")
    println("Quantidade de ímpares: $impares")
}
