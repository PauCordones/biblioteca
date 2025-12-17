import biblio.*
import kotlin.system.exitProcess

fun main() {

    val biblioteca = Biblioteca()

    while (true) {
        println("\n========= MENÚ DE LA BIBLIOTECA =========")
        println("1. Afegir un llibre")
        println("2. Registrar un lector")
        println("3. Prestar un llibre a un lector")
        println("4. Llistar llibres disponibles")
        println("5. Cercar llibres per autor")
        println("6. Comptar llibres prestats (Utils)")
        println("7. Comptar llibres per autor (Utils)")
        println("8. Mostrar préstecs d’un lector")
        println("9. Retornar llibre d'un lector")
        println("0. Sortir")
        print("Opció: ")

        when (readln().trim()) {

            "1" -> {   // AFEGIR LLIBRE
                print("Títol del llibre: ")
                val titol = readln()

                print("Autor del llibre: ")
                val autor = readln()

                biblioteca.afegirLlibre(Llibre(titol, autor))
                println("Llibre afegit correctament.")
            }

            "2" -> {   // REGISTRAR LECTOR
                print("Nom del lector: ")
                val nom = readln()

                biblioteca.registrarLector(Lector(nom))
                println("Lector registrat.")
            }

            "3" -> {   // PRESTAR LLIBRE
                print("Nom del lector: ")
                val nomLector = readln()

                print("Títol del llibre a prestar: ")
                val titolLlibre = readln()

                val lector = buscarLector(biblioteca, nomLector)
                val llibre = buscarLlibre(biblioteca, titolLlibre)

                if (lector == null) {
                    println("Lector no trobat.")
                } else if (llibre == null) {
                    println("Llibre no trobat.")
                } else if (llibre.prestat) {
                    println("El llibre ja està prestat.")
                } else {
                    lector.prestarLlibre(llibre)
                    println("Llibre prestat correctament.")
                }
            }

            "4" -> {   // LLISTAR DISPONIBLES
                biblioteca.llistarDisponibles()
            }

            "5" -> {   // CERCAR PER AUTOR
                print("Autor: ")
                val autor = readln()

                val resultats = biblioteca.cercarPerAutor(autor)

                if (resultats.isEmpty()) {
                    println("No s'han trobat llibres d’aquest autor.")
                } else {
                    println("Llibres trobats:")
                    resultats.forEach { println(" - ${it.info()}") }
                }
            }

            "6" -> {   // COMPTAR PRESTATS
                val total = Utils.comptarPrestats(biblioteca.obtenirCataleg())
                println("Hi ha $total llibres prestats.")
            }

            "7" -> {   // COMPTAR PER AUTOR
                print("Autor: ")
                val autor = readln()

                val total = Utils.comptarPerAutor(biblioteca.obtenirCataleg(), autor)
                println("Hi ha $total llibres de $autor.")
            }

            "8" -> {   // MOSTRAR PRÉSTECS D’UN LECTOR
                print("Nom del lector: ")
                val nom = readln()

                val lector = buscarLector(biblioteca, nom)

                if (lector == null) {
                    println("Lector no trobat.")
                } else {
                    lector.llistarPrestecs()
                }
            }
            "9" -> {   // RETORNAR LLIBRE
                print("Nom del lector: ")
                val nomLector = readln()

                print("Títol del llibre a retornar: ")
                val titolLlibre = readln()

                val lector = buscarLector(biblioteca, nomLector)
                val llibre = buscarLlibre(biblioteca, titolLlibre)

                if (lector == null) {
                    println("Lector no trobat.")
                } else if (llibre == null) {
                    println("Llibre no trobat.")
                } else if (llibre.prestat == false) {
                    println("El llibre no està prestat.")
                } else {
                    llibre.retornar()
                    println("Llibre retornat correctament.")
                }
            }


            "0" -> {
                println("Sortint...")
                exitProcess(0)
            }

            else -> println("Opció no vàlida, torna-ho a intentar.")
        }
    }
}

// ------- Funcions auxiliars -------

fun buscarLector(biblio: Biblioteca, nom: String): Lector? {
    return biblio
        .obtenirLectors()
        .find { it.nom.equals(nom, ignoreCase = true) }
}

fun buscarLlibre(biblio: Biblioteca, titol: String): Llibre? {
    return biblio
        .obtenirCataleg()
        .find { it.titol.equals(titol, ignoreCase = true) }
}
