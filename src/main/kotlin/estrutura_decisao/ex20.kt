package org.example.estrutura_decisao

class ex20 {
    fun run(){
        print("Informe a nota 1: ")
        val nota1 = readln().toDouble()

        print("Informe a nota 2: ")
        val nota2 = readln().toDouble()

        print("Informe a nota 3: ")
        val nota3 = readln().toDouble()

        val media = (nota1 + nota2 + nota3) / 2

        if (media < 7)
            print("Reprovado!")
        else if(media.equals(10.0))
            print("Aprovado com Distinção!")
        else
            print("Aprovado!")
    }
}