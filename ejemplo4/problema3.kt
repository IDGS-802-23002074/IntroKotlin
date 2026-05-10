fun main() {

    val claveCorrecta = "1234"
    var intentos = 0

    while (intentos < 3) {

        println("Ingresa la clave")
        val clave = readln()

        if (clave == claveCorrecta) {
            println("Acceso permitido")
            break
        } else {
            println("Clave incorrecta")
        }

        intentos++
    }

    if (intentos == 3) {
        println("Acceso bloqueado")
    }
}