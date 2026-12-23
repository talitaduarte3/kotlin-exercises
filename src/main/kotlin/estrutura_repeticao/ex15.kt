package org.example.estrutura_repeticao

fun main(){
    print("Informe o termo: ")
    val termo = readln().toInt()

    var valor = 1
    var valorAnterior = 1
    var temporaria = 0

    print("$valorAnterior, $valor, ")
    for(i in 1..termo){
        temporaria = valor
        valor += valorAnterior
        valorAnterior = temporaria
        print("$valor" + if (i == termo) "" else ", ")
    }
}