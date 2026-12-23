package org.example.estrutura_repeticao

fun main() {
    print("Informe um número positivo: ")
    val num = readln().toIntOrNull() ?: -1

    if (num < 0) {
        println("Opção inválida")
        return
    }

    val numero = num.toString()
    val tamanho = numero.length ?: 0

    print("->")
    for (i in tamanho - 1 downTo 0) {
        print("${numero[i]}")
    }
}