package org.example.estrutura_decisao

class ex27 {
    fun run(){
        print("Informe a quantidade de morangos (em Kg): ")
        val qtMorangos = readln().toDouble()

        print("Informe a quantidade de maçãs (em Kg): ")
        val qtMacas = readln().toDouble()

        var valorPagar = 0.0

        if (qtMorangos <= 5) {
            valorPagar += qtMorangos * 2.50
        }else{
            valorPagar += qtMorangos * 2.20
        }

        if (qtMacas <= 5) {
            valorPagar += qtMacas * 1.80
        }else{
            valorPagar += qtMacas * 1.50
        }

        if((qtMacas + qtMorangos) > 8 || valorPagar > 25){
            valorPagar -= valorPagar * 0.1
        }

        println("Valor a pagar: R$ ${String.format("%.2f", valorPagar)}")
    }
}