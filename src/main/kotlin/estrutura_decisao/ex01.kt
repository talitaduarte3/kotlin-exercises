package org.example.estrutura_decisao

class ex01 {
    fun run(){
        print("Informe um número: ")
        val num1 = readln().toInt()

        print("Informe um número: ")
        val num2 = readln().toInt()

        if(num1 > num2)
            print("$num1 é maior que $num2.")
        else if(num1 == num2)
            print("$num1 é igual a $num2.")
        else
            print("$num2 é maior que $num1.")
    }
}