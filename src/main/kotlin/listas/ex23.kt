package org.example.listas

import java.util.Locale

fun main() {
    val funcionarios = mapOf(
        "alexandre" to 456123789L,
        "anderson" to 1245698456L,
        "antonio" to 123456456L,
        "carlos" to 91257581L,
        "cesar" to 987458L,
        "rosemary" to 789456125L
    )

    exibirResultado(funcionarios)
}

fun calcularPercentual(total: Long, valor: Long) = valor.toDouble() / total * 100
fun converterBytesMb(bytes: Long) = bytes / 1024.0 / 1024.0

fun exibirResultado(funcionarios: Map<String, Long>) {
    val total = funcionarios.values.sum()
    val media = funcionarios.values.average()

    println("ACME Inc.               Uso do espaço em disco pelos usuários")
    println("-".repeat(72))
    println(String.format(Locale.US, "%-4s %-15s %18s %10s", "Nr.", "Usuário", "Espaço utilizado", "% do uso"))

    var contador = 1
    for ((nome, espaco) in funcionarios) {
        println(
            String.format(
                "%-4d %-15s %15.2f MB %9.2f%%",
                contador, nome, converterBytesMb(espaco), calcularPercentual(total, espaco)
            )
        )
        contador++
    }

    println()
    println(String.format(Locale.US, "Espaço total ocupado: %.2f MB", converterBytesMb(total)))
    println(String.format(Locale.US, "Espaço médio ocupado: %.2f MB", media / 1024.0 / 1024.0))
}
