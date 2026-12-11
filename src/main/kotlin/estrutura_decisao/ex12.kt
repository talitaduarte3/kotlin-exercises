package org.example.estrutura_decisao

class ex12 {
    fun run(){
        print("Informe o valor da hora: ")
        val vlHora = readln().toDouble()

        print("Informe as horas trabalhadas: ")
        val hrTrabalhadas = readln().toDouble()

        val salario = hrTrabalhadas * vlHora
        val porcentagemIr = if(salario <= 900){
            0.0
        }
        else if(salario <= 1500){
            0.05
        }
        else if(salario <= 2500){
            0.1
        }
        else{
            0.2
        }

        val descontos = (salario * porcentagemIr) + (salario * 0.03) + (salario * 0.1)

        println("----")
        println("(+) Salário Bruto ($hrTrabalhadas X $vlHora) : R$ ${String.format("%.2f", salario)}")
        println("(-) IR (${porcentagemIr * 100}%) : R$ ${String.format("%.2f", (salario * porcentagemIr))}")
        println("(-) Sindicato (3%) : R$ ${String.format("%.2f", (salario * 0.03))}")
        println("(-) INSS (10%) : R$ ${String.format("%.2f", (salario * 0.1))}")
        println("FGTS (11%) : R$ ${String.format("%.2f", (salario * 0.11))}")
        println("Total de descontos : R$ ${String.format("%.2f", descontos)}")
        println("= Salário Líquido : R$ ${String.format("%.2f", salario - descontos)}")
    }
}