package org.example.estrutura_sequencial

fun main() {
    print("Informe a temperatura em Celsius: ")
    val tempCelsius = readln().toDouble()
    val tempFahrenheit = (tempCelsius * 9 / 5) + 32

    println("-> $tempCelsius graus Celsius é igual a $tempFahrenheit graus Fahrenheit")
}