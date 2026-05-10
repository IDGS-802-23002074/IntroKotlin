fun main() {

    var diametro = 0.0

    do {
        println("Ingresa el diametro de la tuberia")
        diametro = readln().toDouble()

    } while (diametro <= 0)

    println("Diametro valido: $diametro")
}