package org.example.listas

class Pessoa(
    val idade: Int,
    val altura: Double,
)

fun main(){
    val pessoas = mutableListOf<Pessoa>()

    for(i in 0 until 5){
        print("Informe a idade: ")
        val idade = readln().toInt()
        print("Informe a altura: ")
        val altura = readln().toDouble()

        pessoas.add(Pessoa(idade, altura))
    }

    pessoas.reversed().forEach{
        println("${it.idade} - ${it.altura}")
    }
}