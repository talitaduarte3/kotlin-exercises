package org.example.estrutura_decisao

class ex19 {
    fun run(){
        print("Informe um número: ")
        val numero = readln().toInt()

        if(numero > 999){
            println("Número inválido!")
        }else{
            val centenas = numero / 100
            val dezenas = (numero - 100 * centenas)  / 10
            val unidades = numero - 100 * centenas - 10 * dezenas

            print("$numero = ")
            if(centenas > 0)
                print("$centenas centena" + (if(centenas > 1) "s" else "") + ", ")
            if(dezenas > 0)
                print("$dezenas dezena" + (if(dezenas > 1) "s" else "") + ", ")
            print("$unidades unidade" + if(unidades > 1) "s" else "")
        }
    }
}