package org.example.estrutura_decisao

class ex04 {
    fun run(){
        print("Informe uma letra: ")
        val letra = readln().uppercase()

        val vogais = listOf("A", "E", "I", "O", "U")

        if(vogais.contains(letra))
            print("$letra é uma vogal!")
        else
            print("$letra não é uma vogal!")
    }
}