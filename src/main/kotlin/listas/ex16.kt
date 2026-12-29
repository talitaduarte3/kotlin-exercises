package org.example.listas

const val TAMANHO = 9
const val SALARIO_BASE = 200
const val COMISSAO = 0.09
const val FAIXA = 100

fun main() {
    val contador = IntArray(TAMANHO)

    while (true) {
        print("Venda bruta ou 0 para encerrar: ")
        val vendaBruta = readln().toDoubleOrNull()

        when{
            vendaBruta == 0.0 -> break
            vendaBruta == null || vendaBruta < 0 -> println("Valor inválido!")
            else -> {
                val indice = calcularIndice(calcularSalario(vendaBruta))
                contador[indice]++
            }
        }
    }

    contador.forEachIndexed { i, valor ->
        val inicio = i * FAIXA + SALARIO_BASE
        if (i == contador.lastIndex)
            println("$$inicio em diante: $valor")
        else
            println("$$inicio - $${inicio + 99}: $valor")
    }
}

fun calcularSalario(vendaBruta: Double) = SALARIO_BASE + vendaBruta * COMISSAO

fun calcularIndice(salario: Double): Int {
    val indice = (salario / FAIXA - 2).toInt()
    return minOf(indice, TAMANHO - 1)
}