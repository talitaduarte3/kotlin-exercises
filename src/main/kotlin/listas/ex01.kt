package org.example.listas

fun main(){
    val vetor = IntArray(5)

    for (i in vetor.indices){
        print("Informe um número: ")
        vetor[i] = readln().toInt()
    }

    vetor.forEach{ println(it)}
}