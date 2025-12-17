package biblio

class Utils {
    companion object {

        fun comptarPrestats(llista: List<Llibre>): Int {
            return llista.count { it.prestat }
        }

        fun comptarPerAutor(llista: List<Llibre>, autor: String): Int {
            return llista.count { it.autor.equals(autor, ignoreCase = true) }
        }
    }
}
