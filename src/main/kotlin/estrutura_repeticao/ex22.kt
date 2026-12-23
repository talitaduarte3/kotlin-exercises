package org.example.estrutura_repeticao

fun main(){
    print("Informe um numero inteiro: ")
    val num = readln().toInt()

    val divisores = (2 until num).filter { num % it == 0 }

    if (num > 1 && divisores.isEmpty()){
        println("$num é primo")
    } else {
        println("$num não é primo")
        if (divisores.isNotEmpty())
            println("Divisível por: 1, " + divisores.joinToString(", ") + " e $num")
    }
}
