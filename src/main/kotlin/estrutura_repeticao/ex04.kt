package org.example.estrutura_repeticao

fun main(){
    var paisA = 80000
    var paisB = 200000
    var contador = 0

    while (paisA < paisB){
        paisA += (paisA * 0.03).toInt()
        paisB += (paisB * 0.015).toInt()
        contador++
    }

    println("Anos: $contador")
    println("População pais A: $paisA")
    println("População pais B: $paisB")
}