package org.example.estrutura_repeticao

fun main(){
    print("Informe um numero: ")
    val n1 = readln().toInt()

    print("Informe um numero: ")
    val n2 = readln().toInt()

    if (n1 < n2){
        for(i in n1..n2)
            print("$i" + if (i == n2) "" else ", ")
    }else{
        for(i in n2..n1)
            print("$i" + if (i == n1) "" else ", ")
    }
}
