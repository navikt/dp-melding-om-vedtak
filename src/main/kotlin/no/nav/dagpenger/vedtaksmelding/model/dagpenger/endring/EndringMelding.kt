package no.nav.dagpenger.vedtaksmelding.model.dagpenger.endring

import no.nav.dagpenger.vedtaksmelding.model.dagpenger.DagpengerOpplysning
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Opprinnelse
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Periode
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtak
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtak.Utfall.ENDRING
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.finnOpplysning
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_MELD_FRA_OM_ENDRINGER
import no.nav.dagpenger.vedtaksmelding.portabletext.BrevBlokk

class EndringMelding(
    override val vedtak: Vedtak,
    alleBrevblokker: List<BrevBlokk>,
) : Vedtaksmelding(vedtak) {
    companion object {
        private fun List<Periode<Boolean>>.ikkeOppfyltNy(): Boolean =
            this.any { periode -> periode.opprinnelse == Opprinnelse.NY && !periode.verdi }
    }

    override val harBrevstøtte: Boolean =
        vedtak.utfall == ENDRING &&
            vedtak.behandletHendelseType in setOf("MELDEKORT") &&
            vedtak.finnOpplysning<DagpengerOpplysning.EndretSatsForBarnetillegg>() != null &&
            vedtak.automatiskBehandling

    init {
        require(this.harBrevstøtte) {
            throw ManglerBrevstøtte("Endring for behandling ${this.vedtak.behandlingId}. Mangler brevstøtte.")
        }
    }

    override val brevBlokkIder: List<String>
        get() {
            val fasteBrevblokkerEndring =
                listOf(
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                )
            return endringBrevblokker() + fasteBrevblokkerEndring
        }

    override val brevBlokker: List<BrevBlokk> =
        run {
            val brevBlokkMap = alleBrevblokker.associateBy { it.textId }
            brevBlokkIder().mapNotNull { id -> brevBlokkMap[id] }
        }

    private fun endringBrevblokker(): List<String> =
        when {
            vedtak.finnOpplysning<DagpengerOpplysning.EndretSatsForBarnetillegg>() != null ->
                listOf(
                    EndringBrevblokker.ENDRING_AV_BARNETILLEGGET.brevblokkId,
                )
            else -> emptyList()
        }
}
