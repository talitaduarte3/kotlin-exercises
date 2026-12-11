package org.example.estrutura_decisao

class ex13 {
    fun run(){
        print("Informe um número: ")
        val numero = readln()

        when(numero){
            "1" -> print("Domingo.")
            "2" -> print("Segunda")
            "3" -> print("Terça")
            "4" -> print("Quarta")
            "5" -> print("Quinta")
            "6" -> print("Sexta")
            "7" -> print("Sábado")
            else -> print("Valor inválido!")
        }
    }
}