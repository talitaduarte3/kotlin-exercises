package org.example.listas

fun main() {
    val caracteres = mutableListOf<Char>()

    while (caracteres.size < 10) {
        print("Informe o caractere ${caracteres.size + 1}: ")
        val c = readln().trim().singleOrNull()
        if (c == null) {
            println("Informe exatamente um caractere.")
            continue
        }
        caracteres.add(c)
    }

    val vogais = "aeiouáéíóúâêôãõà"
    val consoantes = caracteres.filter { it.isLetter() && it.lowercaseChar() !in vogais }

    print("\nForam lidas ${consoantes.size} consoantes: ")
    consoantes.forEach { print("$it ") }
}
