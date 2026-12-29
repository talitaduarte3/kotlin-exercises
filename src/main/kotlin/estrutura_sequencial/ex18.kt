package org.example.estrutura_sequencial

fun main() {
    print("Informe o tamanho do arquivo em MB: ")
    val tamanho = readln().toDouble()

    print("Informe a velocidade da internet em Mbps: ")
    val velocidade = readln().toDouble()

    val tempoMinutos = (tamanho * 8 / velocidade) / 60

    print("Tempo aproximado de download: $tempoMinutos min")
}