package org.example.estrutura_decisao

class ex21 {
    fun run(){
        print("Informe o valor do saque: ")
        val saque = readln().toInt()

        if(saque in 10..600) {
            var valorNotas = 0

            val notas100 = saque/100
            valorNotas += notas100 * 100
            val notas50 = (saque - valorNotas) / 50
            valorNotas += notas50 * 50
            val notas10 = (saque - valorNotas) / 10
            valorNotas += notas10 * 10
            val notas5 = (saque - valorNotas) / 5
            valorNotas += notas5 * 5
            val notas1 = saque - valorNotas

            if(notas100 != 0)
                println("Notas de R$ 100,00: $notas100")
            if(notas50 != 0)
                println("Notas de R$ 50,00: $notas50")
            if(notas10 != 0)
                println("Notas de R$ 10,00: $notas10")
            if(notas5 != 0)
                println("Notas de R$ 5,00: $notas5")
            if(notas1 != 0)
                println("Notas de R$ 1,00: $notas1")

        }else{
            println("Valor inválido! O valor mínimo é de 10 reais e o máximo é de 600 reais.")
        }
    }
}