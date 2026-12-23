package org.example.estrutura_repeticao

fun main(){
    var num : Int

    while (true){
        print("Informe um numero: ")
        num = readln().toInt()
        //Ex19
        if (num !in 1..1000) println("Número inválido!") else break
    }

    val conjunto = mutableListOf<Int>()
    for (i in 1..num)
        conjunto.add(i)

    var menor: Int = Int.MAX_VALUE
    var maior: Int = Int.MIN_VALUE
    var soma: Int = 0

    for(i in conjunto){
        if (i < menor) menor = i
        if (i > maior) maior = i
        soma += i
    }

    println("Menor: $menor")
    println("Maior: $maior")
    println("Soma: $soma")
}