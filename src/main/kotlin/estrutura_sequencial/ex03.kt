package org.example.estrutura_sequencial

class ex03 {
    fun run(){
        print("Informe o primeiro numero: ")
        val numero1 : Int = readln().toInt()

        print("Informe o segundo numero: ")
        val numero2 : Int = readln().toInt()

        println("$numero1 + $numero2 = ${numero1 + numero2}")
    }
}