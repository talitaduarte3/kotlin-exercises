package org.example.listas

fun main() {
    val notas = DoubleArray(4)

    for (i in notas.indices) {
        print("Informe a nota ${i + 1}: ")
        notas[i] = readln().toDoubleOrNull() ?: 0.0
    }

    notas.forEach { println("Nota: $it") }
    println("Média: %.1f".format(notas.average()))
}