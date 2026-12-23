package org.example.estrutura_repeticao

fun main(){
    println("-- Fatorial --")

    while (true){
        calcularFatorial()
        println("\n\nDeseja realizar um novo fatorial? (S/N)") // ex 20
        val opcao = readln().trim().uppercase()
        if (opcao == "N") break else continue
    }

    println("Programa encerrado")
}

fun calcularFatorial(){
    print("Informe um numero: ")
    val num = readln().toInt()

    if(num !in 1..16){
        println("Número inválido!")
        return
    }

    var fatorial = 1L
    print("$num! =")

    for(i in num downTo 1){
        fatorial *= i
        print(" $i" + if (i == 1) "" else " *")
    }

    print(" = $fatorial")
}