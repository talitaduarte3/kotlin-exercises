package org.example.listas

fun main(){
    val notas = mutableListOf<Int>()

    while (true){
        print("Informe a nota ou -1 para encerrar: ")
        when(val nota = readln().toIntOrNull()){
            -1 -> break
            null -> println("Valor inválido!")
            else -> notas.add(nota)
        }
    }

    if (notas.isEmpty()){
        println("Nenhuma nota informada!")
        return
    }

    val media = notas.average()
    println("\n\nTotal de notas: "  + notas.size)
    println("Soma: "  + notas.sum())
    println("Média: $media")
    print("Notas: ")
    notas.forEach { print("$it, ") }
    print("\nNotas inversas: ")
    notas.reversed().forEach {
        print("$it, ")
    }
    print("\nNotas acima da media: ")
    notas.filter { it > media }.forEach { print("$it, ") }
    print("\nNotas abaixo de 7: ")
    notas.filter { it < 7 }.forEach { print("$it, ") }

    println("\n\nPrograma encerrado com sucesso!")
}