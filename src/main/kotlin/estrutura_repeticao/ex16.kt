package org.example.estrutura_repeticao

fun main(){
    var anterior = 0
    var atual = 1

    print(anterior)
    while (atual <= 500){
        print(", $atual")
        val proximo = anterior + atual
        anterior = atual
        atual = proximo
    }
}
