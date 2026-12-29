package org.example.listas

fun main() {
    val sistemas = listOf("Windows Server", "Unix", "Linux", "Netware", "Mac OS", "Outro")
    val votos = IntArray(sistemas.size)

    while (true) {
        print("Informe seu voto (0 para encerrar): ")
        val voto = readln().trim().toIntOrNull()

        when (voto) {
            0 -> break
            null, !in 0..sistemas.size -> {
                println("Voto informado é inválido")
                continue
            }
            else -> votos[voto - 1]++
        }
    }

    val total = votos.sum()
    if (total == 0) {
        println("Nenhum voto registrado")
        return
    }

    println("\nSistema Operacional     Votos   %")
    println("-------------------     -----   ---")

    sistemas.forEachIndexed { i, so ->
        val percentual = votos[i] * 100.0 / total
        println(String.format("%-20s %6d %4.0f%%", so, votos[i], percentual))
    }

    println("-------------------     -----")
    println(String.format("%-20s %6d", "Total", total))

    val maior = votos.indices.maxBy { votos[it] }
    val percentualVencedor = votos[maior] * 100.0 / total
    println("\nO Sistema Operacional mais votado foi o ${sistemas[maior]}, com ${votos[maior]} votos, correspondendo a ${String.format("%.1f", percentualVencedor)} % dos votos.")
}
