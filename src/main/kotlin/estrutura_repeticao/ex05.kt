package org.example.estrutura_repeticao

fun main(){
    while (true){
        var paisA = lerInteiro("Informe a população do país A: ")
        var paisB = lerInteiro("Informe a população do país B: ")
        val taxaA = lerTaxa("Informe a taxa de crescimento do país A (%): ")
        val taxaB = lerTaxa("Informe a taxa de crescimento do país B (%): ")
        var contador = 0

        if (paisA >= paisB){
            println("A população de A deve ser menor que a de B para a ultrapassagem acontecer.")
        } else if (taxaA <= taxaB){
            println("A taxa de A deve ser maior que a de B para a ultrapassagem acontecer.")
        } else {
            while (paisA < paisB){
                paisA += (paisA * taxaA / 100).toInt().coerceAtLeast(1)
                paisB += (paisB * taxaB / 100).toInt()
                contador++
            }
            println("Anos: $contador")
            println("População pais A: $paisA")
            println("População pais B: $paisB")
        }

        println("\nDeseja repetir a operação? (S/N)")
        if (readln().trim().uppercase() == "N") break
    }
}

private fun lerInteiro(msg: String): Int {
    while (true){
        print(msg)
        val valor = readln().toIntOrNull()
        if (valor != null && valor > 0) return valor
        println("Digite um valor válido!\n")
    }
}

private fun lerTaxa(msg: String): Double {
    while (true){
        print(msg)
        val valor = readln().replace(',', '.').toDoubleOrNull()
        if (valor != null && valor > 0) return valor
        println("Digite uma taxa válida!\n")
    }
}
