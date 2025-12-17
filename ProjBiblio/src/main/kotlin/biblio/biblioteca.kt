package biblio

class Biblioteca {

    private val cataleg = mutableListOf<Llibre>()
    private val lectors = mutableListOf<Lector>()

    fun afegirLlibre(llib: Llibre) {
        cataleg.add(llib)
    }

    fun registrarLector(lector: Lector) {
        lectors.add(lector)
    }

    fun llistarDisponibles() {
        val disponibles = cataleg.filter { !it.prestat }

        if (disponibles.isEmpty()) {
            println("No hi ha llibres disponibles.")
        } else {
            println("Llibres disponibles:")
            disponibles.forEach { println(" - ${it.info()}") }
        }
    }

    fun cercarPerAutor(autor: String): List<Llibre> {
        return cataleg.filter { it.autor.equals(autor, ignoreCase = true) }
    }

    fun obtenirCataleg(): List<Llibre> {
        return cataleg.toList()
    }
    fun obtenirLectors(): List<Lector> = lectors.toList()
}
