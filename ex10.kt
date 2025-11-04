fun main() {
    print("Escribe la primera palabra: ")
    val texto1 = readLine()!!.lowercase().toCharArray()

    print("Escribe la segunda palabra: ")
    val texto2 = readLine()!!.lowercase().toCharArray()

    if (texto1.contentEquals(texto2)) {
        println("Són iguals")
    } else {
        println("No són iguals")
    }
}
