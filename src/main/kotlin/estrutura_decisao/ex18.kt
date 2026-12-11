package org.example.estrutura_decisao

class ex18 {
    fun run(){
        print("Informe uma data (dd/mm/aaaa): ")
        val data = readln()

        val dataSeparada = data.split("/")

        val dia = dataSeparada[0].toInt()
        val mes = dataSeparada[1].toInt()
        val ano = dataSeparada[2].toInt()
        var dataValida = false

        if(dia in 1..<32){
            if(mes in 1..<13){
                if(ano > 0){
                    dataValida = true
                }
            }
        }

        if(dataValida)
            println("Data válida!")
        else
            println("Data inválida!")
    }
}