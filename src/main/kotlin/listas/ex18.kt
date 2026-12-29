package org.example.listas

fun main(){
    val votos = IntArray(23)

    println("Enquete: Quem foi o melhor jogador?")

    while(true) {
        print("Número do jogador ou 0 para encerrar: ")
        val voto = readln().trim().toIntOrNull()

        when (voto) {
            0 -> break
            null, !in 0..votos.size -> {
                println("Voto informado é inválido")
                continue
            }
            else -> votos[voto - 1]++
        }
    }

    val total = votos.sum()

    if (total == 0) {
        println("Nenhum voto cadastrado!")
        return
    }

    println("Resultado da votação:")
    println("Foram computados $total votos.")
    println(String.format("%-16s%-16s%s", "Jogador", "Votos", "%"))
    votos.forEachIndexed { index, voto ->
        if(voto != 0){
            println(String.format("%-16d%-16d%.1f%%", index + 1, voto, calcularPercentual(voto, total)))
        }
    }

    val melhorJogador = votos.indexOf(votos.max())
    val percentual = calcularPercentual(votos[melhorJogador], total)
    println("O melhor jogador foi o número ${melhorJogador + 1}, com ${votos[melhorJogador]} votos, correspondendo a ${String.format("%.1f", percentual)}% do total de votos.")
}

fun calcularPercentual(valor : Int, total : Int) = (valor.toDouble()/total.toDouble())* 100
