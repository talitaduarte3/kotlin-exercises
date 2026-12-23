package org.example.estrutura_repeticao

fun main(){
    print("Informe um número: ")
    val num = readln().toInt()

    var contador = 0

    print("1 ")

    for (i in 2..num){
        var validar = 0
        for(j in 1..i){
            if (i % j == 0)
                validar ++
            if (j == i && validar == 2)
                print("$i ")
            contador++
        }
    }

    println("\nNúmero de divisões: $contador")
}