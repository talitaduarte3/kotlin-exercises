package org.example.estrutura_sequencial

class ex13 {
    fun run(){
        print("Informe o tamanho do arquivo em GBs: ")
        val tamGiga = readln().toInt()

        val tamMega = tamGiga * 1024
        val tamKilo = tamGiga * 1024 * 1024

        println("-> O arquivo tem $tamMega MBs")
        println("-> O arquivo tem $tamKilo KBs")
    }
}