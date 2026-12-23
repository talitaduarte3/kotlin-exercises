package org.example.estrutura_repeticao

fun main(){
    var soma = 0

    print("Informe um numero: ")
    val n1 = readln().toInt()

    print("Informe um numero: ")
    val n2 = readln().toInt()

    if (n1 < n2){
        for(i in n1..n2)
            soma+= i
    }else{
        for(i in n2..n1)
            soma+= i
    }

    println("Soma: $soma")
}
