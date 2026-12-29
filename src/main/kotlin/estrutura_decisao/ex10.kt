package org.example.estrutura_decisao

fun main() {
    print("Em que turno você estuda? (M/V/N): ")
    val turno = readln().uppercase()

    when (turno) {
        "M" -> print("Bom dia!")
        "V" -> print("Boa tarde!")
        "N" -> print("Boa noite!")
        else -> print("Valor inválido!")
    }
}