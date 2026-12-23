package org.example.estrutura_repeticao

fun main() {
    print("Informe um número positivo: ")
    val num = readln().toIntOrNull() ?: -1

    if (num < 1) {
        println("Número inválido")
        return
    }

    var m = 1.0
    var soma = 0.0
    print("S =")
    for (i in 1..num) {
        print(" $i/$m " + if (i == num) " " else "+")
        soma += i / m
        m += 2
    }

    print("= %.2f".format(soma))
}