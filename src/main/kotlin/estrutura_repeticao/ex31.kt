package org.example.estrutura_repeticao

fun main(){
    var contador = 1
    var total = 0.0

    println("Lojas Tabajara\n")
    while (true){
        print("Produto $contador: R$ ")
        val valor = readln().toDouble()

        if(valor == 0.0)
            break

        total += valor
        contador++
    }

    println("\n\nTotal: R$ " + "%.2f".format(total))
    print("Dinheiro: R$ ")
    val dinheiro = readln().toDouble()
    println("Troco: R$ " + "%.2f".format(dinheiro - total))
}