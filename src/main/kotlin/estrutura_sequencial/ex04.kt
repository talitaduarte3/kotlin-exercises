package org.example.estrutura_sequencial

class ex04 {
    fun run(){
        print("Informe a primeira nota: ")
        val nota1 = readln().toInt()

        print("Informe a segunda nota: ")
        val nota2 = readln().toInt()

        print("Informe a terceira nota: ")
        val nota3 = readln().toInt()

        print("Informe a quarta nota: ")
        val nota4 = readln().toInt()

        val media = (nota1 + nota2 + nota3 + nota4) / 4.0

        println("media = $media")
    }
}