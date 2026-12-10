package org.example.estrutura_sequencial

import kotlin.math.ceil

class ex17 {
    fun run(){
        print("Informe a área em m²: ")
        val area = readln().toDouble()
        val totalLitros = area / 6 * 1.1

        val valorLata = 80.0
        val valorGalao = 25.0
        val litrosLata = 18
        val litrosGalao = 3.6

        val valTotalLatas =  (ceil(totalLitros / litrosLata).toInt() * valorLata).toDouble()
        val valTotalGaloes =  (ceil(totalLitros / litrosGalao).toInt() * valorGalao).toDouble()

        var qtGaloes = 0
        var qtLatas = 0
        
        if(totalLitros >= litrosLata)
            qtLatas = totalLitros.toInt() / litrosLata

        val restanteLitros =  totalLitros - qtLatas * litrosLata

        if(restanteLitros > 0)
            qtGaloes = ceil(restanteLitros / litrosGalao).toInt()

        val valLatasGaloes = qtLatas * valorLata + qtGaloes * valorGalao

        println("----")
        println("Quantidade em litros de tinta a serem compradas: $totalLitros L")
        println("Latas: R$ ${String.format("%.2f", valTotalLatas)}")
        println("Galoes R$ ${String.format("%.2f", valTotalGaloes)}")
        println("$qtLatas Latas + $qtGaloes Galões: R$ ${String.format("%.2f", valLatasGaloes)}")
    }
}