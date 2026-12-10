package org.example.estrutura_sequencial

class ex07 {
    fun run(){
        print("Informe a medida do lado do quadrado: ")
        val lado = readln().toDouble()

        val resultado = lado * lado * 2

       println("O dobro da area do quadrado é $resultado")
    }
}