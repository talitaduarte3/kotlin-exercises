package org.example.estrutura_repeticao

fun main(){
    print("Informe a base: ")
    val base = readln().toInt()

    print("Informe o expoente: ")
    val expoente = readln().toInt()

    var potencia = 1
    for(i in 1..expoente){
        potencia *= base
    }

    println("Potencia: $potencia")
}
