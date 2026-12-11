package org.example.estrutura_decisao

class ex22 {
    fun run(){
        print("Informe um número: ")
        val numero = readln().toInt()

        if(numero % 2 == 0)
            println("$numero é PAR")
        else
            println("$numero é ÍMPAR")
    }
}