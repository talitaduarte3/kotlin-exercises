package org.example.estrutura_repeticao

fun main(){
    val cidades = Array(5) { DoubleArray(3) }

    for (c in cidades){
        print("Informe o código da cidade: ")
        c[0] = readln().toDouble()

        print("Informe o número de veiculos: ")
        c[1] = readln().toDouble()

        print("Informe o número de acidentes: ")
        c[2] = readln().toDouble()
    }

    var somaAcidentes = 0.0
    var somaVeiculos = 0.0
    var contador = 0
    var menorIndice = Double.MAX_VALUE
    var maiorIndice = -Double.MAX_VALUE

    for (c in cidades){
        somaVeiculos += c[1]

        if (c[1] < 2000){
            somaAcidentes += c[2]
            contador++
        }

        val indice = c[2] / c[1]
        if (indice > maiorIndice) {
            maiorIndice = indice
        }
        if (indice < menorIndice) {
            menorIndice = indice
        }
    }
    val mediaVeiculos = somaVeiculos / cidades.size

    println("\nMaior índice de acidentes: %.2f".format(maiorIndice))
    println("Menor índice de acidentes: %.4f".format(menorIndice))
    println("Média de veículos nas cinco cidades: %.2f".format(mediaVeiculos))

    if (contador > 0) {
        val mediaAcidentes = somaAcidentes / contador
        println("Média de acidentes nas cidades com menos de 2000 veículos: %.2f".format(mediaAcidentes))
    } else {
        println("Nenhuma cidade com menos de 2000 veículos de passeio.")
    }
}