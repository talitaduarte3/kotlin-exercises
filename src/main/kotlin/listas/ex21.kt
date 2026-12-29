package org.example.listas

import java.util.Locale

fun main() {
    val quantidade = 5
    val precoGasolina = 2.25
    val modelos = mutableListOf<String>()
    val consumo = mutableListOf<Double>()

    println("Comparativo de consumo de combustível")

    for (i in 1..quantidade) {
        println("Veículo $i")
        print("Nome: ")
        modelos.add(readln().trim().lowercase())

        while (true) {
            print("Km por litro: ")
            val kmL = readln().trim().toDoubleOrNull()
            if (kmL == null || kmL <= 0.0) {
                println("Valor inválido")
                continue
            }
            consumo.add(kmL)
            break
        }
    }

    println("Relatório Final")
    modelos.forEachIndexed { i, modelo ->
        val litros = 1000 / consumo[i]
        println(
            String.format(
                Locale.US, "%d - %-12s - %6.1f - %6.1f litros - R$ %.2f",
                i + 1, modelo, consumo[i], litros, litros * precoGasolina
            )
        )
    }

    println("O menor consumo é do ${modelos[consumo.indexOf(consumo.max())]}.")
}
