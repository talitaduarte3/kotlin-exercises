package org.example.estrutura_repeticao

fun main(){
    print("Informe o valor da dívida: ")
    val valorDivida = readln().toDouble()

    val juros = listOf(0.0, 10.0, 15.0, 20.0, 25.0)
    var porcentagem: Double

    println("Valor da Dívida | Valor dos Juros | Quantidade de Parcelas | Valor da Parcela")
    for (i in 1..12){
        when{
            i == 3 -> porcentagem = juros[1]/100
            i == 6 -> porcentagem = juros[2]/100
            i == 9 -> porcentagem = juros[3]/100
            i == 12 -> porcentagem = juros[4]/100
            else -> porcentagem = 0.0
        }

        if (porcentagem == 0.0 && i != 1) continue

        val valorJuros = valorDivida * porcentagem
        val valorParcela = (valorDivida + valorJuros) / i
        val valorTotal = valorDivida + valorJuros
        println("%-15.2f | %-15.2f | %-22d | %.2f".format(valorTotal, valorJuros, i, valorParcela))
    }
}