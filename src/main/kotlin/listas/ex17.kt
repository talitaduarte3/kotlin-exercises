package org.example.listas

fun main() {
    val ordinais = listOf("Primeiro", "Segundo", "Terceiro", "Quarto", "Quinto")
    val saltos = DoubleArray(ordinais.size)

    print("Atleta: ")
    val nome = readln()
    ordinais.forEachIndexed { i, ordinal ->
        print("$ordinal Salto: ")
        saltos[i] = readln().toDouble()
    }

    println("\nAtleta: $nome")
    print("Saltos: ")
    saltos.forEach { print("$it" + if (it == saltos.last()) "" else " - ") }
    println("\nMédia dos saltos: ${saltos.average()}")
}

