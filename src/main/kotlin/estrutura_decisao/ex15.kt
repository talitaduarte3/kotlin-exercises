package org.example.estrutura_decisao

class ex15 {
    fun run() {
        val lados = mutableListOf<Int>()

        for (i in 1..3) {
            print("Informe o ${i}º lado: ")
            val numero = readln().toInt()
            lados.add(numero)
        }

        val triangulo =
            !(lados[0] + lados[1] < lados[2] || lados[0] + lados[2] < lados[1] || lados[1] + lados[2] < lados[0])

        print("---")
        if (triangulo) {
            if (lados[0] == lados[1]) {
                if (lados[1] == lados[2]) {
                    print("Triângulo equilátero.")
                } else {
                    print("Triângulo isósceles.")
                }
            } else if (lados[1] == lados[2] || lados[0] == lados[2])
                print("Triângulo isósceles.")
            else
                print("Triângulo escaleno.")
        } else {
            println("Os três lados NÃO formam um triângulo.")
        }
    }
}