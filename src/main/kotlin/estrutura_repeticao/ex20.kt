package org.example.estrutura_repeticao

fun main(){
    println("-- Fatorial --")

    while (true){
        calcularFatorialLimitado()
        println("\n\nDeseja realizar um novo fatorial? (S/N)")
        if (readln().trim().uppercase() == "N") break
    }

    println("Programa encerrado")
}

private fun calcularFatorialLimitado(){
    var num : Int

    while (true){
        print("Informe um numero inteiro positivo menor que 16: ")
        num = readln().toIntOrNull() ?: 0
        if (num in 1..15) break else println("Número inválido!\n")
    }

    var fatorial = 1
    print("$num! =")

    for(i in num downTo 1){
        fatorial *= i
        print(" $i" + if (i == 1) "" else " *")
    }

    print(" = $fatorial")
}
