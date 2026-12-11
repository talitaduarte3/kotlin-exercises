package org.example.estrutura_decisao

import kotlin.math.floor

class ex24 {
    fun run(){
        print("Informe um número: ")
        val num = readln().toDouble()

        print("""
        
        -- Calcular --
        
        1) Par ou ímpar
        2) Positivo ou negativo
        3) Inteiro ou decimal
        
        Informe a opção desejada: """.trimIndent())

        val opcao = readln().toInt()

        when(opcao){
            1 -> imparPar(num)
            2 -> positivoNegativo(num)
            3 -> decimal(num)
            else ->  print("Opção inválida!")
        }
    }

    fun imparPar(numero:Double){
        if(numero % 2 == 0.0)
            println("$numero é PAR")
        else
            println("$numero é ÍMPAR")
    }

    fun decimal(numero:Double){
        if((numero - floor(numero)) == 0.0)
            println("$numero não é decimal!")
        else
            println("$numero é decimal!")
    }

    fun positivoNegativo(numero: Double){
        val resultado = if(numero > 0 ) "positivo" else "negativo"

        print("$numero é $resultado.")

    }
}