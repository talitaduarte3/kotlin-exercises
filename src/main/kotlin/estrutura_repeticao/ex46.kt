package org.example.estrutura_repeticao

fun main() {
    val ordinais = listOf("Primeiro", "Segundo", "Terceiro", "Quarto", "Quinto")
    val atletas = mutableListOf<Atleta>()

    while (true) {
        print("Atleta: ")
        val nome = readln()
        if (nome.isEmpty()) break

        val saltos = mutableListOf<Double>()
        for (i in ordinais) {
            print("$i Salto:")
            val salto = readln().toDouble()

            saltos.add(salto)
        }

        val atleta = Atleta(nome, saltos)
        atletas.add(atleta)
        exibirResultado(atleta)

    }

    println("Resultado final")
    for (i in atletas) {
        println("${i.nome}: %.1f m".format(i.media))
    }
}

class Atleta(
    val nome: String, val saltos: MutableList<Double>
) {
    val media = (saltos.sum() - saltos.max() - saltos.min()) / saltos.size - 2
}

fun exibirResultado(atleta: Atleta){
    println("Melhor salto: %.1f m".format(atleta.saltos.max()))
    println("Pior salto: %.1f m".format(atleta.saltos.min()))
    println("Média dos demais saltos: %.1f m".format(atleta.media))
}
