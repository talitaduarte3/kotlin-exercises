package org.example.estrutura_decisao

class ex07 {
    fun run(){
        val numeros = mutableListOf<Int>()

        for(i in 1..3){
            print("Informe um número: ")
            val numero = readln().toInt()
            numeros.add(numero)
        }

        var maior = Int.MIN_VALUE
        var menor = Int.MAX_VALUE

        for (i in numeros){
            maior = if (i > maior) i else maior
            menor = if (i < menor) i else menor
        }

        println("Menor: $menor")
        println("Maior: $maior")
    }
}