package org.example.estrutura_decisao

class ex26 {
    fun run(){
        print("Informe a quantidade de litros: ")
        val litros = readln().toDouble()

        print("Informe o tipo de combustível (A - álcool, G - gasolina): ")
        val tipo = readln().uppercase()
        var porcentagem = 0.0
        var valorLitros = 0.0

        if (tipo == "G"){
            porcentagem = if(litros <= 20) 0.04 else 0.06
            valorLitros = 2.5
        }else if (tipo == "A"){
            porcentagem = if(litros <= 20) 0.03 else 0.05
            valorLitros = 1.9
        }else{
            println("Tipo inválido!")
        }

        if (valorLitros > 0) {
            val valorTotal = litros * (valorLitros * (1 - porcentagem))
            println("Valor a pagar: R$ ${String.format("%.2f", valorTotal)}")
        }
    }
}