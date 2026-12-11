package org.example.estrutura_decisao

class ex17 {
    fun run(){
        print("Informe um ano: ")
        val ano = readln().toInt()

        if((ano % 400 == 0) || (ano % 4 == 0 && ano % 100 != 0)){
            println("$ano é bissexto.")
        }else{
            println("$ano NÃO é bissexto.")
        }
    }
}