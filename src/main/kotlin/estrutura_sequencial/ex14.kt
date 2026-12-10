package org.example.estrutura_sequencial

class ex14 {
    fun run(){
        print("Informe a quantidade de peixes em kg: ")
        val kgPeixe = readln().toDouble()

        var excesso = 0.0
        var multa = 0.0

        val limiteKg = 50
        val multaPorKg = 4

        if(kgPeixe > limiteKg){
            excesso = kgPeixe - limiteKg
            multa = excesso * multaPorKg
        }

        println("----")
        println("Peixe: $kgPeixe Kg")
        println("Excesso: $excesso Kg")
        println("Multa: R$ ${String.format("%.2f", multa)}")
    }
}