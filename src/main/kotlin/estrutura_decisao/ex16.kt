package org.example.estrutura_decisao

import kotlin.math.pow
import kotlin.math.sqrt

class ex16 {
    fun run(){
        print("Informe o valor de A: ")
        val a = readln().toDouble()

        if(a != 0.0){
            print("Informe o valor de B: ")
            val b = readln().toDouble()

            print("Informe o valor de C: ")
            val c = readln().toDouble()

            val delta = b.pow(2) - 4 * a * c

            if(delta < 0)
                println("A equação não possui raízes reais!")
            else if(delta == 0.0){
                val x1 = -b / (2 * a)
                println("A equação possui uma raiz real!")
                println("Raiz 1: $x1")
            }
            else{
                val x1 = (-b + sqrt(delta)) / (2*a)
                val x2 = (-b - sqrt(delta)) / (2*a)
                println("A equação possui duas raízes reais!")
                println("Raiz 1: $x1")
                println("Raiz 2: $x2")
            }
        }
        else{
            println()
        }
    }
}