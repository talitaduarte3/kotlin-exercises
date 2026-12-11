package org.example.estrutura_decisao

class ex06 {
    fun run(){
        val numeros = mutableListOf<Int>()

        for(i in 1..3){
            print("Informe um número: ")
            val numero = readln().toInt()
            numeros.add(numero)
        }

        var maior = Int.MIN_VALUE
        for (i in numeros){
            maior = if (i > maior) i else maior
        }

        print("Maior: $maior")
    }
}