package org.example.estrutura_repeticao

fun main(){
    val candidatos = mutableMapOf(1 to 0, 2 to 0, 3 to 0, 4 to 0, 5 to 0, 6 to 0)

    while (true){
        println("Informe seu voto: ")
        val voto = readln().toInt()

        if (voto == 0 ) break

        if (voto in candidatos.keys)
            candidatos[voto] = candidatos.getValue(voto) + 1
        else
            println("Voto inválido!")
    }

    var totalVotos = 0
    for ((candidato, votos) in candidatos){
        when (candidato) {
            5 -> println("Nulos: $votos")
            6 -> println("Em branco: $votos")
            else -> println("Candidato $candidato: $votos")
        }
        totalVotos+= votos
    }

    if (totalVotos == 0) return

    println("Porcentagem votos nulos: ${(candidatos.getValue(5) * 100.0) / totalVotos}%")
    println("Porcentagem votos branco: ${(candidatos.getValue(6) * 100.0) / totalVotos}%")
}