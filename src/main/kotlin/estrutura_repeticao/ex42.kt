package org.example.estrutura_repeticao

fun main(){
    val numeros =  mutableListOf<Int>()
    val intervalos = mutableListOf(0, 0, 0, 0)

    while (true){
        print("Informe um número: ")
        val num = readln().toInt()

        if (num < 0) break

        numeros.add(num)
    }

    if (numeros.isEmpty())
        return

    for(i in numeros){
        when{
            i in 0..25 -> intervalos[0]++
            i in 26..50 -> intervalos[1]++
            i in 51..75 -> intervalos[2]++
            i in 76..100 -> intervalos[3]++
        }
    }

    println("\nIntervalo [0-25]   : ${intervalos[0]}")
    println("Intervalo [26-50]  : ${intervalos[1]}")
    println("Intervalo [51-75]  : ${intervalos[2]}")
    println("Intervalo [76-100] : ${intervalos[3]}")
}
