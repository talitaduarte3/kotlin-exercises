package org.example.estrutura_sequencial

class ex08 {
    fun run(){
        print("Informe o valor por hora: ")
        val valorHora = readln().toDouble()

        print("Informe as horas trabalhadas: ")
        val horas = readln().toInt()

        val salario = valorHora * horas

       println("O salario é R$ ${String.format("%.2f", salario)}")
    }
}