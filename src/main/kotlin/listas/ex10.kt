package org.example.listas

fun main(){
    val lista1 = listOf(42, 7, 93, 18, 65, 31, 80, 4, 56, 27)
    val lista2 = listOf(11, 74, 39, 60, 2, 88, 45, 23, 97, 14)
    val lista3 = listOf(36, 9, 71, 52, 19, 84, 63, 28, 5, 90)
    val listaIntercada = mutableListOf<Int>()

    lista1.forEachIndexed { i, valor ->
        listaIntercada.add(valor)
        listaIntercada.add(lista2[i])
        listaIntercada.add(lista3[i])
    }

    println(listaIntercada.joinToString(", "))
}