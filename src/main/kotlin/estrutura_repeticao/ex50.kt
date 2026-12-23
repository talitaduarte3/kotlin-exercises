package org.example.estrutura_repeticao

fun main(){
    print("Informe um número positivo: ")
    val num = readln().toIntOrNull() ?: -1

    if (num < 1) {
        println("Número inválido")
        return
    }

    var soma = 0.0
    print("H =")
    for (i in 1..num) {
        print(" 1/$i " + if (i == num) " " else "+")
        soma += 1.0 / i
    }

    print("= %.2f".format(soma))
}