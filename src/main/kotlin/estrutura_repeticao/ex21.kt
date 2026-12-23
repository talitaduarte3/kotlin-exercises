package org.example.estrutura_repeticao

fun main(){
    print("Informe um numero: ")
    val num = readln().toInt()
    val divisiveis = mutableListOf<Int>()

    var ehPrimo = true
    if(num != 2) {
        for (i in 2 until num) {
            if (num % i == 0) {
                ehPrimo = false
                divisiveis.add(i)
            }
        }
    }
    if(ehPrimo && num != 1)
        println("$num é primo!")
    else{
        println("$num NÃO é primo!")
        print("Divísivel por: ") // ex22
        for(i in divisiveis)
            print("$i"+ if (i == divisiveis.last()) "" else ", ")
    }
}