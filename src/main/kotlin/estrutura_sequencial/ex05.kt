package org.example.estrutura_sequencial

fun main() {
    print("Informe o valor em metros: ")
    val valM : Double = readln().toDouble()

    val valCm : Double = valM * 100;

    println("$valM M é igual a $valCm cm")
}