package org.example.estrutura_decisao

class ex25 {
    fun run(){
        val respotas = mutableListOf<String>()

        print("Telefonou para a vítima? (S/N): ")
        respotas.add(readln().uppercase())

        print("Esteve no local do crime? (S/N): ")
        respotas.add(readln().uppercase())

        print("Mora perto da vítima? (S/N): ")
        respotas.add(readln().uppercase())

        print("Devia para a vítima? (S/N): ")
        respotas.add(readln().uppercase())

        print("Já trabalhou com a vítima?(S/N): ")
        respotas.add(readln().uppercase())

        val positivos = respotas.count {it == "S"}
        var resultado = ""
        if(positivos == 5)
            resultado = "Assassino"
        else if (positivos in 2..<3)
            resultado = "Suspeita"
        else if (positivos in 3..<5)
            resultado = "Cúmplice"
        else
            resultado = "Inocente"

        println("Resultado: $resultado")
    }
}