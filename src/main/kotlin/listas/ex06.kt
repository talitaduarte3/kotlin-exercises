package org.example.listas

const val ALUNOS = 10
const val NOTAS = 4
const val MEDIA = 7.0


fun main(){
    val alunos = Array (ALUNOS) { DoubleArray(NOTAS) }
    val medias = DoubleArray(ALUNOS)

    for(i in 0 until ALUNOS){
        for(j in 0 until NOTAS){
            print("${i + 1} - Informe a nota ${j + 1}: ")
            alunos[i][j] = readln().toDouble()
        }

        medias[i] = alunos[i].average()
    }

    println("Alunos com média a partir de $MEDIA: " + medias.count{ it >= MEDIA})
}