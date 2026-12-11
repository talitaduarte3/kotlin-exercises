package org.example.estrutura_decisao

class ex14 {
    fun run(){
        print("Informe a primeira nota: ")
        val nota1 = readln().toDouble()
        print("Informe a segunda nota: ")
        val nota2 = readln().toDouble()

        val media = (nota1 + nota2) / 2

        if (media< 4)
            resultado(media, "E", "Reprovado")
        else if(media < 6)
            resultado(media, "D", "Reprovado")
        else if(media < 7.5)
            resultado(media, "C", "Aprovado")
        else if(media < 9)
            resultado(media, "B", "Aprovado")
        else
            resultado(media, "A", "Aprovado")
    }

    fun resultado(media:Double, conceito: String, resultado:String){
        println("---")
        println("Média: $media")
        println("Conceito: $conceito")
        println("Resultado: $resultado")
    }
}

