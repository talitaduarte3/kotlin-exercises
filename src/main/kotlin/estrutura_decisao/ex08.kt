package org.example.estrutura_decisao

class ex08 {
    fun run(){
        val produtos = mutableListOf<Double>()

        for(i in 1..3){
            print("Informe o preço do produto $i: ")
            val produto = readln().toDouble()
            produtos.add(produto)
        }

        var maisBarato = Double.MAX_VALUE
        var indice = 0

        for (i in produtos){
            if(maisBarato > i){
                maisBarato = i
                indice = produtos.indexOf(i)
            }
        }

        println("-> Compre o produto ${indice + 1}.")
    }
}