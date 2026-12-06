package app.kavryt.tools.kvpcli

import kotlin.system.exitProcess

/**
 * Outil en ligne de commande pour les paquets .kvp.
 *
 * M0 : squelette. Construire, signer et vérifier un paquet arrive à l'étape M4.
 */
fun main(args: Array<String>) {
    println("kvp-cli : squelette M0. Construire, signer et vérifier des .kvp arrive à l'étape M4.")
    if (args.isNotEmpty()) {
        System.err.println("Commande indisponible avant M4 : ${args.joinToString(" ")}")
        exitProcess(2)
    }
}
