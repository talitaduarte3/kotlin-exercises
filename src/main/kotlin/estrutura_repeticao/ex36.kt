package org.example.estrutura_repeticao

fun main(){
    print("Montar a tabuada de: ")
    val num = readln().toInt()

    print("Começar por: ")
    val inicio = readln().toInt()

    print("Terminar em: ")
    val fim = readln().toInt()

    if (inicio < fim){
        for(i in inicio..fim){
            println("$num X $i = ${num*i}")
        }
    }
}
