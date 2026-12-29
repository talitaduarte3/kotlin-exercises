package org.example.estrutura_sequencial

fun main() {
    print("Informe o tamanho do arquivo em GB: ")
    val tamGiga = readln().toInt()

    val tamMega = tamGiga * 1024

    println("-> O arquivo tem $tamMega MB")
}