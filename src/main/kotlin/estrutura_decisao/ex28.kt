package org.example.estrutura_decisao

class ex28 {
    fun run(){
        print("Informe o tipo de carne (F - Filé Duplo, A - Alcatra, P - Picanha): ")
        val tipo = readln().uppercase()

        print("Informe a quantidade de carne (em Kg): ")
        val quilos = readln().toDouble()

        print("Pagamento com o cartão Tabajara? (S/N): ")
        val cartao = readln().uppercase()

        var porcentagem = 0.0
        var nomeCarne = ""
        val valorKg = when(tipo){
            "F" -> { nomeCarne = "Filé Duplo"; if(quilos <= 5) 4.90 else 5.80 }
            "A" -> { nomeCarne = "Alcatra"; if(quilos <= 5) 5.90 else 6.80 }
            "P" -> { nomeCarne = "Picanha"; if(quilos <= 5) 6.90 else 7.80 }
            else -> 0.0
        }

        if(cartao == "S")
            porcentagem = 0.05

        if(valorKg == 0.0){
            println("Tipo de carne inválido!")
            return
        }

        val precoTotal = quilos * valorKg
        val desconto = precoTotal * porcentagem
        val pagamento = if(cartao == "S") "Cartão Tabajara" else "Outro"

        println("---- CUPOM FISCAL ----")
        println("Carne: $nomeCarne")
        println("Quantidade: $quilos Kg")
        println("Preço total: R$ ${String.format("%.2f", precoTotal)}")
        println("Tipo de pagamento: $pagamento")
        println("Desconto: R$ ${String.format("%.2f", desconto)}")
        println("Valor a pagar: R$ ${String.format("%.2f", precoTotal - desconto)}")
    }
}