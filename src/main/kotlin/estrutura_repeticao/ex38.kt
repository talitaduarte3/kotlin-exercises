package org.example.estrutura_repeticao

fun main(){
    val anoInicio = 1995
    val salarioInicial = 1000.0
    var porcentagemAumento = 0.015
    val anoAtual = 2026
    var salarioAtual = salarioInicial * (porcentagemAumento + 1)

    for(i in anoInicio + 2..anoAtual){
        porcentagemAumento *= 2
        salarioAtual += salarioAtual * porcentagemAumento
    }
}