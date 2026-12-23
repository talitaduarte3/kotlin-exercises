package org.example.estrutura_repeticao

fun main(){
    print("Informe o número de turmas: ")
    val numTurmas = readln().toIntOrNull() ?: 0

    var totalAlunos = 0

    for(i in (1..numTurmas)){
        while (true){
            print("Informe o número de alunos da turma $i: ")
            val alunos = readln().toIntOrNull()
            if(alunos in 1..40 && alunos != null){
                totalAlunos += alunos
                break
            }
            println("Quantidade de alunos inválida")
        }
    }

    println("\nMédia de alunos: ${totalAlunos / numTurmas}")
}