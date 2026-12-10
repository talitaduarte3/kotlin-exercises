package org.example.estrutura_sequencial

class ex06 {
    fun run(){
        print("Informe o raio do circulo: ")
        val raio = readln().toDouble()

        val area = 3.14 * raio * raio

       println("A area do circulo é $area")
    }
}