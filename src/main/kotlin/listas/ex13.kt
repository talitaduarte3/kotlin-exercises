package org.example.listas

fun main(){
    val meses = listOf(
        "Janeiro",
        "Fevereiro",
        "Março",
        "Abril",
        "Maio",
        "Junho",
        "Julho",
        "Agosto",
        "Setembro",
        "Outubro",
        "Novembro",
        "Dezembro"
    )

    val temperaturas = DoubleArray(meses.size)

    meses.forEachIndexed { i, m ->
        print("Temperatura $m: ")
        val temperatura = readln().toDouble()
        temperaturas[i] = temperatura
    }

    val media = temperaturas.average()
    println("\nMédia anual: " + String.format("%.2f", media))
    println("Temperaturas acima da média: ")
    temperaturas.forEachIndexed { i, temperatura ->
        if(temperatura > media){
            println("${i + 1} - ${meses[i]}: $temperatura")
        }
    }
}