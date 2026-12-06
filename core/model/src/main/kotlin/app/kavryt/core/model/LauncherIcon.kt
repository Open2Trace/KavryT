package app.kavryt.core.model

/** Saison à laquelle une icône de lanceur est proposée (dossier de conception, section 5.2). */
enum class IconSeason {
    /** Proposée toute l'année. */
    ALL,

    /** Proposée avec la saison Noël. */
    CHRISTMAS,
}

/**
 * Les 10 icônes de lanceur de KAVRYT (dossier de conception, section 5.2).
 *
 * [id] est l'identifiant stable : il sert à enregistrer le choix de l'utilisateur et à nommer
 * l'alias Android correspondant (étape M2). Il ne change jamais d'une version à l'autre.
 * [displayName] est un nom de marque : il n'est pas traduit.
 */
enum class LauncherIcon(
    val id: String,
    val displayName: String,
    val season: IconSeason,
) {
    ORIGINAL("original", "Original KAVRYT", IconSeason.ALL),
    CHRISTMAS_EDITION("christmas_edition", "Christmas Edition", IconSeason.CHRISTMAS),
    CHRISTMAS_NEON("christmas_neon", "Christmas Neon", IconSeason.CHRISTMAS),
    CHRISTMAS_SNOW("christmas_snow", "Christmas Snow", IconSeason.CHRISTMAS),
    CHRISTMAS_RED("christmas_red", "Christmas Red", IconSeason.CHRISTMAS),
    CHRISTMAS_BLUE("christmas_blue", "Christmas Blue", IconSeason.CHRISTMAS),
    MIDNIGHT("midnight", "Midnight Edition", IconSeason.ALL),
    DARK("dark", "Dark Edition", IconSeason.ALL),
    NEON("neon", "Neon Edition", IconSeason.ALL),
    MINIMAL("minimal", "Minimal Edition", IconSeason.ALL),
    ;

    companion object {
        /** Icône active tant que l'utilisateur n'en a pas choisi une autre. */
        val DEFAULT: LauncherIcon = ORIGINAL

        /** Retrouve une icône par son identifiant ; renvoie null si l'identifiant est inconnu. */
        fun fromId(id: String): LauncherIcon? = entries.firstOrNull { it.id == id }
    }
}
