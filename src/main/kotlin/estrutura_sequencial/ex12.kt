package org.example.estrutura_sequencial

class ex12 {
    fun run(){
        print("Informe o tamanho do arquivo em GB: ")
        val tamGiga = readln().toInt()

        val tamMega = tamGiga * 1024

        println("-> O arquivo tem $tamMega MB")
    }
}