package org.example.estrutura_sequencial

import kotlin.math.pow

class ex11 {
    fun run(){
        print("Digite um numero inteiro: ")
        val num1 = readln().toInt()
        print("Digite um numero inteiro: ")
        val num2 = readln().toInt()
        print("Digite um numero real: ")
        val num3 = readln().toDouble()

        val cal1 = (num1 * 2) * (num2 / 2.0) // 2.0 -> para não fazer divisão inteira
        val cal2 = (num1 * 3) + num3
        val cal3 = num3.pow(3)

        println("-----")
        println("- O produto do dobro do primeiro com metade do segundo: $cal1")
        println("- A soma do triplo do primeiro com o terceiro: $cal2")
        println("- O terceiro elevado ao cubo: $cal3")
    }
}