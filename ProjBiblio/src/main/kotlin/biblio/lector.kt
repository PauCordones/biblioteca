package biblio

class Lector(val nom: String) {

    private val llibresPrestats = mutableListOf<Llibre>()

    fun prestarLlibre(llib: Llibre) {
        llibresPrestats.add(llib)
        llib.prestar()
    }

    fun llistarPrestecs() {
        if (llibresPrestats.isEmpty()) {
            println("$nom no té llibres prestats.")
        } else {
            println("Llibres prestats per $nom:")
            llibresPrestats.forEach { println(" - ${it.info()}") }
        }
    }
}
