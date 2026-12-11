package org.example.estrutura_decisao

class ex11 {
    fun run(){
        print("Informe o salário: ")
        val salario = readln().toDouble()

        val porcentagem = if(salario <= 280){
            0.2
        }
        else if(salario > 280 && salario <= 700){
            0.15
        }
        else if(salario > 700 && salario <= 1500){
            0.1
        }
        else{
            0.05
        }

        println("Salário atual: R$ ${String.format("%.2f", salario)}")
        println("Percentual: ${porcentagem * 100}%")
        println("Valor de aumento: R$ ${String.format("%.2f", (salario * porcentagem))}")
        println("Novo salário: R$ ${String.format("%.2f", (salario * (porcentagem + 1)))}")
    }
}