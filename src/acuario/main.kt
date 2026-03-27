package acuario

fun construirAcuario() {
    // Acuario Rectangular
    val miAcuario = Acuario(ancho = 25, largo = 25, alto = 40)
    miAcuario.imprimirTamano()

    // Acuario Cilíndrico (TanqueTorre)
    val miTorre = TanqueTorre(diametro = 25, alto = 40)
    miTorre.imprimirTamano()
}

fun main() {
    construirAcuario()
}