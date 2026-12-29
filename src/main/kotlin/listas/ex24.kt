package org.example.listas

fun main(){
    val lancamentos = mutableListOf<Int>()
    val faces = intArrayOf(1, 2, 3, 4, 5, 6)

    for(i in 1..100){
        lancamentos.add(lancarDados())
    }

    faces.forEach { face ->
        println("Face $face: ${lancamentos.count { it == face }} vezes")
    }
}

fun lancarDados() =  (1..6).random()
