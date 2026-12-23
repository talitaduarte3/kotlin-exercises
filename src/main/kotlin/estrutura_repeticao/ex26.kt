package org.example.estrutura_repeticao

fun main(){
    val candidatos = mutableMapOf<String, Int>("A" to 0, "B" to 0, "C" to 0, "I" to 0)

    print("Informe o número de pessoas: ")
    val numEleitores = readln().toInt()

    for(i in 1..numEleitores){
        print("Informe o candidato (A, B, C): ")
        val voto = readln().trim().uppercase()
        val candidato = if(voto in candidatos) voto else "I"
        candidatos[candidato] = candidatos.getValue(candidato)+1
    }

    println("\n-- Resultados --")
    for((nome, votos) in candidatos){
        if (nome == "I")
            println("Inválido: $votos")
        else
            println("Candidato $nome: $votos")
    }
}