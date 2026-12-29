package org.example.listas

class Aluno(
    val idade: Int,
    val altura: Double,
)

fun main(){
    val alunos = mutableListOf<Aluno>()

    for(i in 0 until 30){
        print("Informe a idade: ")
        val idade = readln().toInt()
        print("Informe a altura: ")
        val altura = readln().toDouble()

        alunos.add(Aluno(idade, altura))
    }

    val media = alunos.sumOf { it.altura } / alunos.size
    val contador = alunos.count { it.idade > 13 && it.altura < media }

    println("Média: ${String.format("%.2f", media)}")
    println("$contador alunos tem mais de 13 anos e altura inferior a ${String.format("%.2f", media)}.")
}

