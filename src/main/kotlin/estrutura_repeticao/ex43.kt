package org.example.estrutura_repeticao

fun main(){
    var total = 0.0
    val itens =  mapOf(100 to 1.20, 101 to 1.30, 102 to 1.50, 103 to 1.20, 104 to 1.30, 105 to 1.0)

    while (true){
        print("Código do item: ")
        val codigo = readln().toInt()

        print("Quantidade: ")
        val quantidade = readln().toInt()

        if(codigo in itens.keys)
            total += quantidade * (itens[codigo] ?: 0.0)
        else
            println("Código inválido!")

        print("Deseja encerrar o pedido (S/N): ")
        if(readln().trim().uppercase() == "S") break
    }

    println("\n-- Pedido --")
    println("Total geral: R$ %.2f".format(total))
}
