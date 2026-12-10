package org.example.estrutura_sequencial

class ex09 {
    fun run(){
        print("Informe a temperatura em Fahrenheit: ")
        val tempFahrenheit = readln().toDouble()

        val tempCelsius = 5 * ((tempFahrenheit - 32) / 9)

        println("-> $tempFahrenheit graus Fahrenheit é igual a $tempCelsius graus Celsius")
    }
}