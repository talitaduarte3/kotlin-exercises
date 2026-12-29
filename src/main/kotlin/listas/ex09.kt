package org.example.listas

fun main(){
    val a = listOf(42, 7, 93, 18, 65, 31, 80, 4, 56, 27)

    println("Soma dos quadrados dos elementos: " + a.map { it * it }.sum())
}
