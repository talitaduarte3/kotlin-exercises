package org.example.listas

class Mouse(
    val id: Int,
    val idDefeito: Int,
)

fun main() {
    val defeitos = listOf(
        "necessita da esfera",
        "necessita de limpeza",
        "necessita troca do cabo ou conector",
        "quebrado ou inutilizado"
    )

    val mouses = mutableListOf<Mouse>()

    while (true) {
        print("Informe o ID do mouse ou 0 para encerrar: ")
        val id = readln().trim().toIntOrNull()

        when{
            id == 0 -> break
            id == null || id < 0 -> {
                println("Identificação inválida.")
                continue
            }
        }

        print("Tipo de defeito (1-${defeitos.size}): ")
        val defeito = readln().trim().toIntOrNull()
        if (defeito == null || defeito !in 1..defeitos.size) {
            println("Defeito inválido. Informe um valor entre 1 e ${defeitos.size}.")
            continue
        }
        mouses.add(Mouse(id, defeito))
    }

    exibirRelatorioMouses(mouses, defeitos)
}

private fun exibirRelatorioMouses(mouses: List<Mouse>, defeitos: List<String>) {
    val total = mouses.size

    println("\nQuantidade de mouses: $total")
    println(String.format("\n%-38s %10s %15s", "Situação", "Quantidade", "Percentual"))

    defeitos.forEachIndexed { index, defeito ->
        val quantidade = mouses.count { it.idDefeito == index + 1 }
        val percentual = if (total == 0) 0.0 else quantidade * 100.0 / total

        println(
            String.format(
                "%-38s %10d %14.0f%%",
                "${index + 1}- $defeito",
                quantidade,
                percentual
            )
        )
    }
}
