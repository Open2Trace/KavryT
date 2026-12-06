package app.kavryt.core.domain.update

import org.junit.Assert.assertEquals
import org.junit.Test

class UpdateRulesTest {

    @Test
    fun uneVersionPlusRecenteEtVerifieeEstDisponible() {
        val state = UpdateRules.decide(installedVersionCode = 3, catalogVersionCode = 4, catalogVerified = true)
        assertEquals(UpdateState.Available(4), state)
    }

    @Test
    fun laMemeVersionEstAJour() {
        val state = UpdateRules.decide(installedVersionCode = 4, catalogVersionCode = 4, catalogVerified = true)
        assertEquals(UpdateState.UpToDate, state)
    }

    @Test
    fun uneVersionPlusAncienneNEstJamaisProposee() {
        val state = UpdateRules.decide(installedVersionCode = 5, catalogVersionCode = 2, catalogVerified = true)
        assertEquals(UpdateState.UpToDate, state)
    }

    @Test
    fun uncatalogueNonVerifieNAnnonceJamaisDeMiseAJour() {
        val state = UpdateRules.decide(installedVersionCode = 1, catalogVersionCode = 99, catalogVerified = false)
        assertEquals(UpdateState.CannotVerify, state)
    }

    @Test
    fun sansVersionDansLeCatalogueOnNAffirmeRien() {
        val state = UpdateRules.decide(installedVersionCode = 1, catalogVersionCode = null, catalogVerified = true)
        assertEquals(UpdateState.CannotVerify, state)
    }
}
