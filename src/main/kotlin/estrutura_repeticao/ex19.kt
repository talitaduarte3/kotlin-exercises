package org.example.estrutura_repeticao

fun main(){
    var num : Int

    while (true){
        print("Informe um numero entre 0 e 1000: ")
        num = readln().toIntOrNull() ?: -1
        if (num !in 0..1000) println("Número inválido!\n") else break
    }

    var menor: Int = Int.MAX_VALUE
    var maior: Int = Int.MIN_VALUE
    var soma = 0

    for (i in 1..num){
        if (i < menor) menor = i
        if (i > maior) maior = i
        soma += i
    }

    if (num == 0){
        println("Conjunto vazio")
    } else {
        println("Menor: $menor")
        println("Maior: $maior")
        println("Soma: $soma")
    }
}
