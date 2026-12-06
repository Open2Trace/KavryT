package app.kavryt.core.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class LauncherIconTest {

    @Test
    fun ilYAExactementDixIcones() {
        assertEquals(10, LauncherIcon.entries.size)
    }

    @Test
    fun lesIdentifiantsSontUniques() {
        val ids = LauncherIcon.entries.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
    }

    @Test
    fun lesIdentifiantsSontEnMinusculesAvecTiretsBas() {
        val format = Regex("[a-z]+(_[a-z]+)*")
        LauncherIcon.entries.forEach { assertTrue(it.id, format.matches(it.id)) }
    }

    @Test
    fun lIconeParDefautEstOriginal() {
        assertSame(LauncherIcon.ORIGINAL, LauncherIcon.DEFAULT)
        assertEquals("original", LauncherIcon.DEFAULT.id)
    }

    @Test
    fun fromIdRetrouveChaqueIcone() {
        LauncherIcon.entries.forEach { icon ->
            assertSame(icon, LauncherIcon.fromId(icon.id))
        }
    }

    @Test
    fun fromIdRenvoieNullPourUnIdentifiantInconnu() {
        assertNull(LauncherIcon.fromId("inconnu"))
        assertNull(LauncherIcon.fromId(""))
        assertNull(LauncherIcon.fromId("ORIGINAL"))
    }

    @Test
    fun cinqIconesDeNoelEtCinqIconesToutesSaisons() {
        val noel = LauncherIcon.entries.count { it.season == IconSeason.CHRISTMAS }
        val toutes = LauncherIcon.entries.count { it.season == IconSeason.ALL }
        assertEquals(5, noel)
        assertEquals(5, toutes)
    }

    @Test
    fun lesIconesDeNoelCommencentParChristmas() {
        LauncherIcon.entries
            .filter { it.season == IconSeason.CHRISTMAS }
            .forEach { assertTrue(it.id, it.id.startsWith("christmas_")) }
    }
}
