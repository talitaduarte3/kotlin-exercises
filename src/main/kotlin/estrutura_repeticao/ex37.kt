package org.example.estrutura_repeticao

fun main(){
    val clientes = mutableListOf<Cliente>()
    while(true) {
        print("Informe o ID: ")
        val id = readln().toInt()

        if(id == 0)
            break

        print("Informe a altura: ")
        val altura = readln().toDouble()

        print("Informe o peso: ")
        val peso = readln().toDouble()

        clientes.add(Cliente(id, altura, peso))
    }

    if (clientes.isEmpty()) {
        println("Nenhum cliente informado.")
        return
    }

    println("Mais alto  : ${clientes.maxByOrNull { it.altura }}")
    println("Mais baixo : ${clientes.minByOrNull { it.altura }}")
    println("Mais gordo : ${clientes.maxByOrNull { it.peso }}")
    println("Mais magro : ${clientes.minByOrNull { it.peso }}")

}

data class Cliente(val id: Int, val altura: Double, val peso: Double)