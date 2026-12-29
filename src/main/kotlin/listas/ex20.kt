package org.example.listas

import java.util.Locale

class Funcionario(
    val salario: Double,
) {
    val abono: Double
        get() = maxOf(salario * 0.20, 100.0)
}

fun main() {
    val funcionarios = mutableListOf<Funcionario>()

    println("Projeção de gastos com abono")

    while (true) {
        print("Salário: ")
        val salario = readln().trim().toDoubleOrNull()

        when{
            salario == 0.0 -> break
            salario == null || salario < 0.0 -> {
                println("Salário informado é inválido")
                continue
            }
            else -> funcionarios.add(Funcionario(salario))
        }
    }

    if (funcionarios.isEmpty()) {
        println("Nenhum salário informado")
        return
    }

    println("Salário    - Abono")
    funcionarios.forEach {
        println(String.format(Locale.US, "R$ %7.2f - R$ %7.2f", it.salario, it.abono))
    }

    println("Foram processados ${funcionarios.size} colaboradores")
    println(String.format(Locale.US, "Total gasto com abonos: R$ %.2f", funcionarios.sumOf { it.abono }))
    println("Valor mínimo pago a ${funcionarios.count { it.abono == 100.0 }} colaboradores")
    println(String.format(Locale.US, "Maior valor de abono pago: R$ %.2f", funcionarios.maxOf { it.abono }))
}
