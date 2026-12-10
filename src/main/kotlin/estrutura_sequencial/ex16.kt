package org.example.estrutura_sequencial

import kotlin.math.ceil

class ex16 {
    fun run(){
        print("Informe a área em m²: ")
        val area = readln().toDouble()

        val qtTintaLitros = area / 3
        val qtLataTintas = ceil(qtTintaLitros / 18).toInt() // ceil -> arredonda o valor para cima
        val precoTotal = qtLataTintas * 80

        println("----")
        println("Litros necessarios: $qtTintaLitros")
        println("Quantidade de latas tintas: $qtLataTintas")
        println("Preco total: R$ ${String.format("%.2f", precoTotal)}")
    }
}