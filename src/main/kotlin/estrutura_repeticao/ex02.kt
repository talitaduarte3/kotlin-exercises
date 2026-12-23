package org.example.estrutura_repeticao

fun main(){
    var usuario: String
    var senha: String

    while(true){
        print("Informe o usuário: ")
        usuario = readln()
        print("Informe a senha: ")
        senha = readln()

        if((usuario != senha)) break

        println("Usuário e senha não pode ser igual!")
    }
}