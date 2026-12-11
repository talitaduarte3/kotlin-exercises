package org.example.estrutura_decisao

class ex03 {
    fun run(){
        print("Informe uma letra: ")
        val letra = readln().uppercase()

        when (letra) {
            "F" -> print("Feminino.")
            "M" -> print("Masculino.")
            else -> print("Sexo inválido.")
        }
    }
}