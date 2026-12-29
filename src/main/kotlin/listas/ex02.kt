package org.example.listas

fun main(){
    val vetor = DoubleArray(10)

    for (i in vetor.indices){
        print("Informe um número: ")
        vetor[i] = readln().toDoubleOrNull() ?: 0.0
    }

    for(i in vetor.reversed()){
        println(i)
    }
}