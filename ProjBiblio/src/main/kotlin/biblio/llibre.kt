package biblio

class Llibre(val titol: String, val autor: String) {

    var prestat: Boolean = false   // sempre comença en false

    fun info(): String {
        val estat = if (prestat) "PRESTAT" else "DISPONIBLE"
        return "Títol: $titol | Autor: $autor | Estat: $estat"
    }

    fun prestar() {
        prestat = true
    }

    fun retornar() {
        prestat = false
    }
}
