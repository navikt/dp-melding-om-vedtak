package no.nav.dagpenger.vedtaksmelding.model.dagpenger.endring

import io.kotest.matchers.shouldBe
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.DagpengerOpplysning
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtak
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.endring.EndringBrevblokker.ENDRING_AV_BARNETILLEGGET
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_MELD_FRA_OM_ENDRINGER
import no.nav.dagpenger.vedtaksmelding.uuid.UUIDv7
import org.junit.jupiter.api.Test

class EndringBarnetilleggTest {
    @Test
    fun `Rikig brevblokker for endring barnetillegg`() {
        val forventedeBrevblokkIder =
            listOf(
                ENDRING_AV_BARNETILLEGGET.brevblokkId,
                INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
            ) + Vedtaksmelding.fasteAvsluttendeBlokker

        EndringMelding(
            vedtak =
                Vedtak(
                    behandlingId = UUIDv7.ny(),
                    utfall = Vedtak.Utfall.ENDRING,
                    automatiskBehandling = true,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.EndretSatsForBarnetillegg(39),
                        ),
                    behandletHendelseType = "MELDEKORT",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }
}
