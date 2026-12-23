package org.example.estrutura_repeticao

fun main(){
    var nome : String
    var idade : Int?
    var salario : Double?
    var estadoCivil : String

    while (true){
        print("Informe o nome: ")
        nome = readln().trim()
        if (nome.length > 3) break else println("Digite um nome válido!\n")
    }

    while (true){
        print("Informe a idade: ")
        idade = readln().toIntOrNull()
        if (idade != null && idade in 0..150) break else println("Digite uma idade válida!\n")
    }

    while (true){
        print("Informe o salário: ")
        salario = readln().toDoubleOrNull()
        if (salario != null && salario > 0) break else println("Digite um salário válido!\n")
    }

    val estadosCivis = mapOf("s" to "Solteiro", "c" to "Casado", "v" to "Viúvo", "d" to "Divorciado")
    while (true){
        print("Informe o estado civil (s, c, v, d): ")
        estadoCivil = readln().trim().lowercase()
        if (estadoCivil in estadosCivis) break else println("Digite um estado civil válido!\n")
    }

    println("\n-- Cadastro concluído --")
    println("Nome        : $nome")
    println("Idade       : $idade")
    println("Salário     : R$ " + "%.2f".format(salario))
    println("Estado civil: ${estadosCivis[estadoCivil]}")
}