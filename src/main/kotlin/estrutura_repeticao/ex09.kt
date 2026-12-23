package org.example.estrutura_repeticao

fun main(){
    for(i in 1..50){
        if(i%2!=0)
            print("$i" + if (i == 49) "" else ", ")
    }
}