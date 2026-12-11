package org.example.estrutura_decisao

class ex02 {
    fun run(){
        print("Informe um numero: ")
        val num = readln().toInt()

        val resultado = if(num > 0 ) "positivo" else "negativo"

        print("$num é $resultado.")
    }
}