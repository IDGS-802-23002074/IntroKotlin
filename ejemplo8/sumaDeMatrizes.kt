/*
---Suma de dos matrices 3x3 en Kotlin---
Crear un programa que permita al usuario ingresar por teclado los valores de dos matrices de tamaño 3x3 y posteriormente realiza la suma de ambas matrices, mostrando el resultado en pantalla.

---Explicacion del programa---
Se crean tres matrices:
  . matriz1 para almacenar la primera matriz
  . matriz2 para almacenar la segunda matriz
  . resultado para guardar la suma
*/

fun main() {

    val matriz1 = Array(3) { IntArray(3) }
    val matriz2 = Array(3) { IntArray(3) }
    val resultado = Array(3) { IntArray(3) }

    println("Ingresa los valores de la matriz 1")

    for(i in 0..2) {

        for(j in 0..2) {

            print("Posicion [$i][$j]: ")
            matriz1[i][j] = readln().toInt()
        }
    }

    println("Ingresa los valores de la matriz 2")

    for(i in 0..2) {

        for(j in 0..2) {

            print("Posicion [$i][$j]: ")
            matriz2[i][j] = readln().toInt()
        }
    }

    for(i in 0..2) {

        for(j in 0..2) {

            resultado[i][j] = matriz1[i][j] + matriz2[i][j]
        }
    }

    println("Resultado de la suma")

    for(i in 0..2) {

        for(j in 0..2) {

            print("${resultado[i][j]} ")
        }

        println()
    }
}