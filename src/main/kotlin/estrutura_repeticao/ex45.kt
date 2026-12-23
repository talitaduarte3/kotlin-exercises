package org.example.estrutura_repeticao

fun main() {
    val totalQuestoes = 10
    val gabarito = mutableListOf<String>()
    val alternativas = listOf("A", "B", "C", "D", "E")

    println("- Cadastro do gabarito -")
    for (i in 1..totalQuestoes) {
        var alternativa = ""

        while (true) {
            print("Informe a alternativa $i: ")
            alternativa = readln().trim().uppercase()

            if (alternativa in alternativas) break
            println("Alternativa inválida!")
        }

        gabarito.add(alternativa)
    }

    val notas = mutableListOf<Int>()
    println("\n- Cadastro alunos -")
    while (true) {
        var nota = 0
        for (i in 1..totalQuestoes) {
            print("Informe a alternativa $i: ")
            val alternativa = readln().trim().uppercase()

            if (alternativa == gabarito[i - 1]) nota++
        }

        println("A nota do aluno é: $nota")
        notas.add(nota)
        print("\nDeseja verificar outro aluno (S/N): ")
        if (readln().trim().uppercase() == "N") break
    }

    println("Maior acerto: ${notas.max()}")
    println("Menor acerto: ${notas.min()}")
    println("Total de alunos: ${notas.size}")
    println("Média de notas: %.1f".format(notas.average()))
}