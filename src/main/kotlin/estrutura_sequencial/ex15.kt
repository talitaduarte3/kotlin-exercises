package org.example.estrutura_sequencial

class ex15 {
    fun run() {
        print("Informe o valor por hora: ")
        val valorHora = readln().toDouble()

        print("Informe as horas trabalhadas: ")
        val horas = readln().toDouble()

        val salario = valorHora * horas
        val valIr = salario * 0.11
        val valInss = salario * 0.08
        val valSindicato = salario * 0.05
        val salarioLiquido = salario - valIr - valInss - valSindicato

        println("----")
        println("+ Salário Bruto : R$ ${String.format("%.2f", salario)}")
        println("- IR (11%) : R$ ${String.format("%.2f", valIr)}")
        println("- INSS (8%) : R$ ${String.format("%.2f", valInss)}")
        println("- Sindicato ( 5%) : R$ ${String.format("%.2f", valSindicato)}")
        println("= Salário Liquido : R$ ${String.format("%.2f", salarioLiquido)}")
    }
}