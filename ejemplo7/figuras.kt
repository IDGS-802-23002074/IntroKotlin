fun areaCuadrado() {

    println("Ingresa el lado")
    val lado = readln().toDouble()

    val area = lado * lado

    println("Area: $area")
}

fun areaRectangulo() {

    println("Ingresa la base")
    val base = readln().toDouble()

    println("Ingresa la altura")
    val altura = readln().toDouble()

    val area = base * altura

    println("Area: $area")
}

fun areaTriangulo() {

    println("Ingresa la base")
    val base = readln().toDouble()

    println("Ingresa la altura")
    val altura = readln().toDouble()

    val area = (base * altura) / 2

    println("Area: $area")
}

fun areaCirculo() {

    println("Ingresa el radio")
    val radio = readln().toDouble()

    val area = 3.1416 * radio * radio

    println("Area: $area")
}

fun main() {

    var opcion: Int

    do {

        println("MENU")
        println("1. Area de cuadrado")
        println("2. Area de rectangulo")
        println("3. Area de triangulo")
        println("4. Area de circulo")
        println("5. Salir")

        opcion = readln().toInt()

        when(opcion) {

            1 -> areaCuadrado()

            2 -> areaRectangulo()

            3 -> areaTriangulo()

            4 -> areaCirculo()

            5 -> println("Programa terminado")

            else -> println("Opcion no valida")
        }

    } while(opcion != 5)
}