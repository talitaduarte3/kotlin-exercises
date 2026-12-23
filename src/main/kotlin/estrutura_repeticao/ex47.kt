package org.example.estrutura_repeticao

fun main() {
    print("Atleta: ")
    val nome = readln().trim()

    val notas = mutableListOf<Double>()
    for (i in 1..7) {
        print("Nota: ")
        notas.add(readln().trim().toDouble())
    }

    val ginasta = Ginasta(nome, notas)

    println("\nResultado final")
    println("Atleta: ${ginasta.nome}")
    println("Melhor nota: %.1f".format(ginasta.notas.max()))
    println("Pior nota: %.1f".format(ginasta.notas.min()))
    println("Média: %.2f".format(ginasta.media))
}

class Ginasta(val nome: String, val notas: List<Double>) {
    val media = (notas.sum() - notas.max() - notas.min()) / (notas.size - 2)
}
