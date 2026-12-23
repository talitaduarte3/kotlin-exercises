package org.example.estrutura_repeticao

fun main(){
    print("Informe o número de pessoas: ")
    val numPessoas = readln().toInt()

    var idades = 0

    for(i in 1..numPessoas){
        print("Informe sua idade: ")
        idades += readln().toInt()
    }

    val media = idades / numPessoas
    println("Média: $media")

    when{
        media < 0 -> print("Turma inválida!")
        media <= 25 -> print("Turma Jovem!")
        media <= 60 -> print("Turma Adulta!")
        media > 60 -> print("Turma Idosa!")
    }

}