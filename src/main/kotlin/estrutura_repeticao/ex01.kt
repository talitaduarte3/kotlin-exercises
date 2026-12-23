package org.example.estrutura_repeticao

fun main(){
    var nota: Int

    do {
        println("Informe uma nota de 0 a 10: ")
        nota = readln().toInt()
        if(nota !in 0..10) println("Digite um valor válido!")
    }while (nota !in 0..10)

    println("Agradecemos a sua avaliação!")
}