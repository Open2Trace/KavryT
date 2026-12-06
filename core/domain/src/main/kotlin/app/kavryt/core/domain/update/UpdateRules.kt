package app.kavryt.core.domain.update

/**
 * Ce que l'interface a le droit d'afficher à propos d'une mise à jour.
 *
 * Règle du cahier des charges : ne jamais afficher une mise à jour comme disponible
 * si elle n'existe pas réellement.
 */
sealed interface UpdateState {
    /** Le catalogue vérifié ne propose rien de plus récent que la version installée. */
    data object UpToDate : UpdateState

    /** Une version strictement plus récente existe dans un catalogue vérifié. */
    data class Available(val versionCode: Int) : UpdateState

    /** Pas de catalogue, catalogue non vérifié ou version illisible : on n'affirme rien de faux. */
    data object CannotVerify : UpdateState
}

/** Règles pures sur les mises à jour (aucune dépendance à Android). */
object UpdateRules {

    /**
     * Décide de l'état à afficher.
     *
     * @param installedVersionCode versionCode de la version installée.
     * @param catalogVersionCode versionCode annoncé par le catalogue, ou null s'il n'en annonce pas.
     * @param catalogVerified vrai seulement si la signature et l'intégrité du catalogue ont été vérifiées.
     */
    fun decide(
        installedVersionCode: Int,
        catalogVersionCode: Int?,
        catalogVerified: Boolean,
    ): UpdateState {
        if (!catalogVerified || catalogVersionCode == null) return UpdateState.CannotVerify
        return if (catalogVersionCode > installedVersionCode) {
            UpdateState.Available(catalogVersionCode)
        } else {
            UpdateState.UpToDate
        }
    }
}
