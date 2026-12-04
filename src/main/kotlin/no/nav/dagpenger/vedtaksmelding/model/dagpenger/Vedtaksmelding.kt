package no.nav.dagpenger.vedtaksmelding.model.dagpenger

import io.github.oshai.kotlinlogging.KotlinLogging
import no.nav.dagpenger.vedtaksmelding.model.Opplysning
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.HJELP_FRA_ANDRE
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.PERSONOPPLYSNINGER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.RETT_TIL_INNSYN
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.RETT_TIL_Å_KLAGE
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.SPØRSMÅL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.VEILEDNING_FRA_NAV
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.avslag.AvslagMelding
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.endring.EndringMelding
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.gjenopptak.GjenopptakMelding
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseMelding
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.stans.StansMelding
import no.nav.dagpenger.vedtaksmelding.model.vedtak.BrevKomponenter
import no.nav.dagpenger.vedtaksmelding.portabletext.BrevBlokk
import no.nav.dagpenger.vedtaksmelding.portabletext.Child

private val logger = KotlinLogging.logger {}

inline fun <reified T : DagpengerOpplysning<*, Boolean>> Vedtak.ikkOppfyltBlokker(brevblokkIder: () -> List<String>): List<String> =
    when (this.ikkeOppfylt<T>()) {
        true -> brevblokkIder()
        false -> emptyList()
    }

abstract class Vedtaksmelding(
    protected open val vedtak: Vedtak,
) : BrevKomponenter {
    abstract val harBrevstøtte: Boolean

    protected abstract val brevBlokkIder: List<String>
    protected abstract val brevBlokker: List<BrevBlokk>

    override fun brevBlokkIder(): List<String> = brevBlokkIder + fasteAvsluttendeBlokker

    override fun hentBrevBlokker(): List<BrevBlokk> = brevBlokker

    override fun hentOpplysninger(): List<Opplysning> =
        brevBlokker
            .asSequence()
            .filter { it.textId in brevBlokkIder() }
            .flatMap { it.innhold }
            .flatMap { it.children }
            .filterIsInstance<Child.OpplysningReference>()
            .map { it.behandlingOpplysning.textId }
            .map { vedtak.hentOpplysning(it) }
            .toList()

    companion object {
        val fasteAvsluttendeBlokker =
            listOf(
                RETT_TIL_Å_KLAGE.brevBlokkId,
                RETT_TIL_INNSYN.brevBlokkId,
                PERSONOPPLYSNINGER.brevBlokkId,
                HJELP_FRA_ANDRE.brevBlokkId,
                VEILEDNING_FRA_NAV.brevBlokkId,
                SPØRSMÅL.brevBlokkId,
            )

        fun byggVedtaksmelding(
            vedtak: Vedtak,
            alleBrevblokker: List<BrevBlokk>,
        ): Vedtaksmelding =
            try {
                mutableSetOf<Result<Vedtaksmelding>>()
                    .apply {
                        add(kotlin.runCatching { AvslagMelding(vedtak, alleBrevblokker) })
                        add(kotlin.runCatching { InnvilgelseMelding(vedtak, alleBrevblokker) })
                        add(kotlin.runCatching { GjenopptakMelding(vedtak, alleBrevblokker) })
                        add(kotlin.runCatching { StansMelding(vedtak, alleBrevblokker) })
                        add(kotlin.runCatching { EndringMelding(vedtak, alleBrevblokker) })
                    }.single { it.isSuccess }
                    .getOrThrow()
            } catch (e: Exception) {
                logger.error(e) { "Feil ved oppbygging av vedtaksmelding. BehandlingId ${vedtak.behandlingId}" }
                when (e) {
                    is NoSuchElementException -> throw UkjentVedtakException(
                        "Kunne ikke bygge vedtaksmelding ut fra vedtak: $vedtak. Feil: ${e.message}",
                        e,
                    )

                    is IllegalArgumentException -> throw UkjentVedtakException(
                        "Alvorlig feil: Vedtak er gyldig for flere type vedtaksmeldinger: $vedtak. Feil: ${e.message}",
                        e,
                    )

                    else -> throw e
                }
            }
    }

    enum class FasteBrevblokker(
        val brevBlokkId: String,
    ) {
        RETT_TIL_INNSYN("brev.blokk.rett-til-innsyn"),
        RETT_TIL_Å_KLAGE("brev.blokk.rett-til-aa-klage"),
        PERSONOPPLYSNINGER("brev.blokk.personopplysninger"),
        HJELP_FRA_ANDRE("brev.blokk.hjelp-fra-andre"),
        VEILEDNING_FRA_NAV("brev.blokk.veiledning-fra-nav"),
        SPØRSMÅL("brev.blokk.sporsmaal"),
    }

    class UkjentVedtakException(
        override val message: String,
        override val cause: Throwable? = null,
    ) : RuntimeException(message, cause)

    class ManglerBrevstøtte(
        override val message: String,
    ) : RuntimeException(message)
}
