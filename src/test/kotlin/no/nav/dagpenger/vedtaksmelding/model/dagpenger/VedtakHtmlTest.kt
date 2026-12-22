package no.nav.dagpenger.vedtaksmelding.model.dagpenger

import io.kotest.matchers.shouldBe
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.http.headersOf
import kotlinx.coroutines.runBlocking
import no.nav.dagpenger.saksbehandling.api.models.AutomatiskAvslagDTO
import no.nav.dagpenger.saksbehandling.api.models.BehandlerDTO
import no.nav.dagpenger.saksbehandling.api.models.BehandlerEnhetDTO
import no.nav.dagpenger.saksbehandling.api.models.MeldingOmVedtakDataDTO
import no.nav.dagpenger.vedtaksmelding.lagHttpKlient
import no.nav.dagpenger.vedtaksmelding.model.UtvidetBeskrivelse
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.HJELP_FRA_ANDRE
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.PERSONOPPLYSNINGER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.RETT_TIL_INNSYN
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.RETT_TIL_Å_KLAGE
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.SPØRSMÅL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.VEILEDNING_FRA_NAV
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.avslag.AvslagBrevblokker.AVSLAG_INNLEDNING
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.avslag.AvslagBrevblokker.AVSLAG_MINSTEINNTEKT_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.avslag.AvslagBrevblokker.AVSLAG_MINSTEINNTEKT_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.avslag.AvslagBrevblokker.AVSLAG_URIKTIGE_ELLER_MANGLENDE_OPPLYSNINGER_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.avslag.AvslagBrevblokker.AVSLAG_URIKTIGE_ELLER_MANGLENDE_OPPLYSNINGER_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.avslag.AvslagMelding
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.endring.EndringBrevblokker.ENDRING_AV_BARNETILLEGGET
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.endring.EndringMelding
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.gjenopptak.GjenopptakMelding
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_ARBEIDSTIDEN_DIN
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_DAGPENGEPERIODE
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_3
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_1_GJENSTÅENDE_PERM
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_2_UTEN_FORBRUK
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_3
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_DAGPENGEPERIODE_UTEN_FORBRUK
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_EGENANDEL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_GJENSTAAENDE_SANKSJON_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_GJENSTAAENDE_SANKSJON_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_INNLEDNING_EGENANDEL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_INNLEDNING_GJENSTAAENDE_SANKSJON
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_INNLEDNING_NY_PERIODE_TIDSBEGRENSET_BORTFALL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_INNLEDNING_SAMME_PERIODE
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_INNLEDNING_VIDEREFØR_TIDSBEGRENSET_BORTFALL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_INNLEDNING_VIRKNINGSDATO
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_NY_PERIODE_TIDSBEGRENSET_BORTFALL_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_NY_PERIODE_TIDSBEGRENSET_BORTFALL_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_REBEREGNING_IKKE_RETT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_REBEREGNING_UGUNST
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_REBEREGNING_UTFØRT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_VIDEREFØR_TIDSBEGRENSET_BORTFALL_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_VIDEREFØR_TIDSBEGRENSET_BORTFALL_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_ARBEIDSFORHOLD_AVSLUTT_PERMITTERT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_ARBEIDSTIDEN_DIN
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_ARBEIDSTIDEN_DIN_VERNEPLIKT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_BARNETILLEGG
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_1_GJENSTÅENDE_PERM
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_3
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_FISK_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_FISK_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_VERNEPLIKT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_EGENANDEL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_GRUNNLAG_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_GRUNNLAG_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_GRUNNLAG_VERNEPLIKT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_GRUNNLAG_VERNEPLIKT_IKKE_VALGT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_GRUNNLAG_VERNEPLIKT_VALGT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_HVA_SKJER_ETTER_PERMITTERINGEN
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_MED_EGENANDEL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_MELDEKORT_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_MELDEKORT_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_MELD_FRA_OM_ENDRINGER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_ORDINÆR
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_ORDINÆR_FOM_TOM
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_PERMITTERT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_PERMITTERT_FISK
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SAMORDNET_SYKEPENGER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SANKSJON_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SANKSJON_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SANKSJON_INNLEDNING
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SKATTEKORT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_STANS_ÅRSAKER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_UTBETALING
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_UTEN_EGENANDEL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE_PERMITTERT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE_PERMITTERT_FISK
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseMelding
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.stans.StansBrevblokker.STANS_ARBEID_OVER_TERSKEL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.stans.StansBrevblokker.STANS_IKKE_MELDT_SEG_I_TIDE
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.stans.StansBrevblokker.STANS_INNLEDNING
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.stans.StansBrevblokker.STANS_REELL_ARBEIDSSØKER_GENERELL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.stans.StansBrevblokker.STANS_REELL_ARBEIDSSØKER_SVART_NEI_TIL_Å_STÅ_TILMELDT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.stans.StansBrevblokker.STANS_TRENGER_DU_FORTSATT_DAGPENGER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.stans.StansBrevblokker.STANS_URIKTIGE_ELLER_MANGLENDE_OPPLYSNINGER_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.stans.StansBrevblokker.STANS_URIKTIGE_ELLER_MANGLENDE_OPPLYSNINGER_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.stans.StansMelding
import no.nav.dagpenger.vedtaksmelding.model.klage.KlageBrevBlokker.KLAGE_OPPRETTHOLDELSE_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.klage.KlageBrevBlokker.KLAGE_OPPRETTHOLDELSE_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.klage.KlageBrevBlokker.KLAGE_OPPRETTHOLDELSE_DEL_3
import no.nav.dagpenger.vedtaksmelding.model.klage.KlageMelding
import no.nav.dagpenger.vedtaksmelding.model.klage.KlagevedtakMapper
import no.nav.dagpenger.vedtaksmelding.portabletext.BrevBlokk
import no.nav.dagpenger.vedtaksmelding.portabletext.HtmlConverter
import no.nav.dagpenger.vedtaksmelding.sanity.SanityKlient
import no.nav.dagpenger.vedtaksmelding.util.finnUtvidetBeskrivelseTekst
import no.nav.dagpenger.vedtaksmelding.util.readFile
import no.nav.dagpenger.vedtaksmelding.util.writeStringToFile
import no.nav.dagpenger.vedtaksmelding.uuid.UUIDv7
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.jsoup.nodes.Element
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test
import java.time.LocalDateTime

class VedtakHtmlTest {
    private val sanityKlient =
        SanityKlient(
            "http://localhost:3000",
            lagHttpKlient(
                engine =
                    MockEngine {
                        respond(
                            content = "/json/sanity.json".readFile(),
                            headers = headersOf("Content-Type" to listOf("application/json")),
                        )
                    },
            ),
        )
    private val alleBrevBlokker: List<BrevBlokk> = runBlocking { sanityKlient.hentBrevBlokker() }

    private fun hentVedtak(navn: String): Vedtak = navn.readFile().let { VedtakMapper(it).vedtak() }

    private val meldingOmVedtakData =
        MeldingOmVedtakDataDTO(
            behandlingstype = "SØKNAD",
            fornavn = "Test ForNavn",
            etternavn = "Test EtterNavn",
            fodselsnummer = "12345678901",
            saksbehandler =
                BehandlerDTO(
                    fornavn = "Ola",
                    etternavn = "Nordmann",
                    enhet =
                        BehandlerEnhetDTO(
                            navn = "Enhet Navn",
                            postadresse = "Postadresse 123",
                        ),
                ),
            beslutter =
                BehandlerDTO(
                    fornavn = "Kari",
                    etternavn = "Nordmann",
                    enhet =
                        BehandlerEnhetDTO(
                            navn = "Enhet Navn",
                            postadresse = "Postadresse 123",
                        ),
                ),
        )

    @Test
    fun `Html av klage`() {
        val klageVedtak =
            KlagevedtakMapper(
                vedtakJson = "/json/klage/klagevedtakOpprettholdelse.json".readFile(),
            ).vedtak()

        val klageMelding =
            KlageMelding(
                klagevedtak = klageVedtak,
                alleBrevBlokker = alleBrevBlokker,
            )

        HtmlConverter.toHtml(
            brevBlokker = klageMelding.hentBrevBlokker(),
            opplysninger = klageMelding.hentOpplysninger(),
            meldingOmVedtakData = meldingOmVedtakData,
        ) brevblokkRekkefølgeShouldBe
            listOf(
                KLAGE_OPPRETTHOLDELSE_DEL_1.brevblokkId,
                KLAGE_OPPRETTHOLDELSE_DEL_2.brevblokkId,
                KLAGE_OPPRETTHOLDELSE_DEL_3.brevblokkId,
            ) + KlageMelding.fasteAvsluttendeBlokkerOpprettholdelse
    }

    @Test
    fun `Html av avslag pga mangelende opplysninger`() {
        runBlocking {
            val alleBrevblokker = sanityKlient.hentBrevBlokker()
            requireNotNull(alleBrevblokker) { "alleBrevblokker should not be null" }
            val avslagMelding =
                AvslagMelding(
                    vedtak = hentVedtak("/json/avslag/avslag_mangler_opplysninger.json"),
                    alleBrevblokker = alleBrevblokker,
                )

            avslagMelding.hentOpplysninger()
            val brevBlokker = avslagMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = avslagMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                    utvidetBeskrivelse =
                        setOf(
                            UtvidetBeskrivelse(
                                behandlingId = UUIDv7.ny(),
                                brevblokkId = AVSLAG_URIKTIGE_ELLER_MANGLENDE_OPPLYSNINGER_DEL_1.brevblokkId,
                                tekst = "Fordi du ikke har sendt oss oppsigelse, avslår vi søknaden din.",
                                sistEndretTidspunkt = LocalDateTime.now(),
                                tittel = "Dette er en tittel",
                            ),
                        ),
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    AVSLAG_INNLEDNING.brevblokkId,
                    AVSLAG_URIKTIGE_ELLER_MANGLENDE_OPPLYSNINGER_DEL_1.brevblokkId,
                    AVSLAG_URIKTIGE_ELLER_MANGLENDE_OPPLYSNINGER_DEL_2.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )

            writeStringToFile(
                filePath = "build/temp/avslag_mangler_opplysninger.html",
                content = htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av avslag minsteinntekt`() {
        runBlocking {
            val alleBrevblokker = sanityKlient.hentBrevBlokker()
            requireNotNull(alleBrevblokker) { "alleBrevblokker should not be null" }
            val avslagMelding =
                AvslagMelding(
                    vedtak = hentVedtak("/json/avslag/avslag_minsteinntekt.json"),
                    alleBrevblokker = alleBrevblokker,
                )

            avslagMelding.hentOpplysninger()
            val brevBlokker = avslagMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = avslagMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                    utvidetBeskrivelse =
                        setOf(
                            UtvidetBeskrivelse(
                                behandlingId = UUIDv7.ny(),
                                brevblokkId = AVSLAG_MINSTEINNTEKT_DEL_1.brevblokkId,
                                tekst = "TittenTei",
                                sistEndretTidspunkt = LocalDateTime.now(),
                                tittel = "Dette er en tittel",
                            ),
                        ),
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    AVSLAG_INNLEDNING.brevblokkId,
                    AVSLAG_MINSTEINNTEKT_DEL_1.brevblokkId,
                    AVSLAG_MINSTEINNTEKT_DEL_2.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )

            htmlInnhold finnUtvidetBeskrivelseTekst AVSLAG_MINSTEINNTEKT_DEL_1.brevblokkId shouldBe "TittenTei"

            writeStringToFile(
                filePath = "build/temp/avslag-minsteinntekt.html",
                content = htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av innvilgelse ordinær`() {
        runBlocking {
            val innvilgelseMelding =
                InnvilgelseMelding(
                    vedtak = hentVedtak("/json/innvilgelse/innvilgelse_ordinaer.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            innvilgelseMelding.hentOpplysninger()
            val brevBlokker = innvilgelseMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = innvilgelseMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    INNVILGELSE_ORDINÆR.brevblokkId,
                    INNVILGELSE_MED_EGENANDEL.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_DEL_1.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_DEL_2.brevblokkId,
                    INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_1.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_2.brevblokkId,
                    INNVILGELSE_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_EGENANDEL.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/innvilgelse.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av innvilgelse verneplikt når minsteinntekt også kvalifiserer men verneplikt er valgt`() {
        runBlocking {
            val innvilgelseMelding =
                InnvilgelseMelding(
                    vedtak = hentVedtak("/json/innvilgelse/innvilgelse_verneplikt_valgt_fremfor_minsteinntekt.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            innvilgelseMelding.hentOpplysninger()
            val brevBlokker = innvilgelseMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = innvilgelseMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    INNVILGELSE_ORDINÆR.brevblokkId,
                    INNVILGELSE_MED_EGENANDEL.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_VERNEPLIKT.brevblokkId,
                    INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                    INNVILGELSE_GRUNNLAG_VERNEPLIKT.brevblokkId,
                    INNVILGELSE_GRUNNLAG_VERNEPLIKT_VALGT.brevblokkId,
                    INNVILGELSE_ARBEIDSTIDEN_DIN_VERNEPLIKT.brevblokkId,
                    INNVILGELSE_EGENANDEL.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/innvilgelse_verneplikt_valgt_fremfor_minsteinntekt.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av innvilgelse med minsteinntekt når verneplikt også er oppfylt - minsteinntekt valgt`() {
        runBlocking {
            val innvilgelseMelding =
                InnvilgelseMelding(
                    vedtak = hentVedtak("/json/innvilgelse/innvilgelse_minsteinntekt_valgt_fremfor_verneplikt.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            innvilgelseMelding.hentOpplysninger()
            val brevBlokker = innvilgelseMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = innvilgelseMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    INNVILGELSE_ORDINÆR.brevblokkId,
                    INNVILGELSE_MED_EGENANDEL.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_DEL_1.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_DEL_2.brevblokkId,
                    INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_1.brevblokkId,
                    INNVILGELSE_GRUNNLAG_VERNEPLIKT_IKKE_VALGT.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_2.brevblokkId,
                    INNVILGELSE_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_EGENANDEL.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/innvilgelse_minsteinntekt_valgt_fremfor_verneplikt.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av innvilgelse permittering`() {
        runBlocking {
            val innvilgelseMelding =
                InnvilgelseMelding(
                    vedtak = hentVedtak("/json/innvilgelse/innvilgelse_permittering.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            innvilgelseMelding.hentOpplysninger()
            val brevBlokker = innvilgelseMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = innvilgelseMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    INNVILGELSE_PERMITTERT.brevblokkId,
                    INNVILGELSE_MED_EGENANDEL.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE_PERMITTERT.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_1.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_2.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_3.brevblokkId,
                    INNVILGELSE_ARBEIDSFORHOLD_AVSLUTT_PERMITTERT.brevblokkId,
                    INNVILGELSE_HVA_SKJER_ETTER_PERMITTERINGEN.brevblokkId,
                    INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                    INNVILGELSE_BARNETILLEGG.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_1.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_2.brevblokkId,
                    INNVILGELSE_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_EGENANDEL.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/innvilgelse_permittering.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av innvilgelse permittering med redusert permitteringsperiode`() {
        runBlocking {
            val innvilgelseMelding =
                InnvilgelseMelding(
                    vedtak = hentVedtak("/json/innvilgelse/innvilgelse_permittering_redusert_periode.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            innvilgelseMelding.hentOpplysninger()
            val brevBlokker = innvilgelseMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = innvilgelseMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    INNVILGELSE_PERMITTERT.brevblokkId,
                    INNVILGELSE_MED_EGENANDEL.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE_PERMITTERT.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_1_GJENSTÅENDE_PERM.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_2.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_3.brevblokkId,
                    INNVILGELSE_ARBEIDSFORHOLD_AVSLUTT_PERMITTERT.brevblokkId,
                    INNVILGELSE_HVA_SKJER_ETTER_PERMITTERINGEN.brevblokkId,
                    INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_1.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_2.brevblokkId,
                    INNVILGELSE_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_EGENANDEL.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/innvilgelse_permittering_redusert_periode.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av innvilgelse permittering fra fiskeforedlingsindustrien`() {
        runBlocking {
            val innvilgelseMelding =
                InnvilgelseMelding(
                    vedtak = hentVedtak("/json/innvilgelse/innvilgelse_permittering_fisk.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            innvilgelseMelding.hentOpplysninger()
            val brevBlokker = innvilgelseMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = innvilgelseMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    INNVILGELSE_PERMITTERT_FISK.brevblokkId,
                    INNVILGELSE_UTEN_EGENANDEL.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE_PERMITTERT_FISK.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_FISK_DEL_1.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_FISK_DEL_2.brevblokkId,
                    INNVILGELSE_ARBEIDSFORHOLD_AVSLUTT_PERMITTERT.brevblokkId,
                    INNVILGELSE_HVA_SKJER_ETTER_PERMITTERINGEN.brevblokkId,
                    INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                    INNVILGELSE_BARNETILLEGG.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_1.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_2.brevblokkId,
                    INNVILGELSE_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/innvilgelse_permittering_fisk.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av innvilgelse med sanksjon`() {
        runBlocking {
            val innvilgelseMelding =
                InnvilgelseMelding(
                    vedtak = hentVedtak("/json/innvilgelse/innvilgelse_med_sanksjon.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            innvilgelseMelding.hentOpplysninger()
            val brevBlokker = innvilgelseMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = innvilgelseMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    INNVILGELSE_ORDINÆR.brevblokkId,
                    INNVILGELSE_SANKSJON_INNLEDNING.brevblokkId,
                    INNVILGELSE_MED_EGENANDEL.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                    INNVILGELSE_SANKSJON_DEL_1.brevblokkId,
                    INNVILGELSE_SANKSJON_DEL_2.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_DEL_1.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_DEL_2.brevblokkId,
                    INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_1.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_2.brevblokkId,
                    INNVILGELSE_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_EGENANDEL.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/innvilgelse_med_sanksjon.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av gjenopptak med tidligere sanksjon`() {
        runBlocking {
            val gjenopptakMelding =
                GjenopptakMelding(
                    vedtak = hentVedtak("/json/gjenopptak/gjenopptak_innvilgelse_gjenstaaende_sanksjon.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            gjenopptakMelding.hentOpplysninger()
            val brevBlokker = gjenopptakMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = gjenopptakMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                    GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                    GJENOPPTAK_INNLEDNING_GJENSTAAENDE_SANKSJON.brevblokkId,
                    GJENOPPTAK_INNLEDNING_EGENANDEL.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                    GJENOPPTAK_GJENSTAAENDE_SANKSJON_DEL_1.brevblokkId,
                    GJENOPPTAK_GJENSTAAENDE_SANKSJON_DEL_2.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                    GJENOPPTAK_REBEREGNING_IKKE_RETT.brevblokkId,
                    INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                    INNVILGELSE_BARNETILLEGG.brevblokkId,
                    GJENOPPTAK_ARBEIDSTIDEN_DIN.brevblokkId,
                    GJENOPPTAK_EGENANDEL.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/gjenopptak_innvilgelse_gjenstaaende_sanksjon.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av gjenopptak med ny periode tidsbegrenset bortfall`() {
        runBlocking {
            val gjenopptakMelding =
                GjenopptakMelding(
                    vedtak = hentVedtak("/json/gjenopptak/gjenopptak_med_tidsbegrenset_bortfall.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            gjenopptakMelding.hentOpplysninger()
            val brevBlokker = gjenopptakMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = gjenopptakMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                    GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                    GJENOPPTAK_INNLEDNING_NY_PERIODE_TIDSBEGRENSET_BORTFALL.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                    GJENOPPTAK_NY_PERIODE_TIDSBEGRENSET_BORTFALL_DEL_1.brevblokkId,
                    GJENOPPTAK_NY_PERIODE_TIDSBEGRENSET_BORTFALL_DEL_2.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                    GJENOPPTAK_REBEREGNING_UTFØRT.brevblokkId,
                    INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_1.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_2.brevblokkId,
                    GJENOPPTAK_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/gjenopptak_med_tidsbegrenset_bortfall.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av gjenopptak med videreføring av tidsbegrenset bortfall`() {
        runBlocking {
            val gjenopptakMelding =
                GjenopptakMelding(
                    vedtak = hentVedtak("/json/gjenopptak/gjenopptak_med_viderefoert_tidsbegrenset_bortfall.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            gjenopptakMelding.hentOpplysninger()
            val brevBlokker = gjenopptakMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = gjenopptakMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                    GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                    GJENOPPTAK_INNLEDNING_VIDEREFØR_TIDSBEGRENSET_BORTFALL.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                    GJENOPPTAK_VIDEREFØR_TIDSBEGRENSET_BORTFALL_DEL_1.brevblokkId,
                    GJENOPPTAK_VIDEREFØR_TIDSBEGRENSET_BORTFALL_DEL_2.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                    GJENOPPTAK_REBEREGNING_UGUNST.brevblokkId,
                    GJENOPPTAK_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/gjenopptak_med_viderefoert_tidsbegrenset_bortfall.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av gjenopptak innvilgelse når bruker ikke har hatt forbruk av dagpengeteller`() {
        runBlocking {
            val gjenopptakMelding =
                GjenopptakMelding(
                    vedtak = hentVedtak("/json/gjenopptak/gjenopptak_innvilgelse_ikke_reberegning_ikke_forbruk.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            gjenopptakMelding.hentOpplysninger()
            val brevBlokker = gjenopptakMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = gjenopptakMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                    GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                    INNVILGELSE_MED_EGENANDEL.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE_UTEN_FORBRUK.brevblokkId,
                    GJENOPPTAK_REBEREGNING_IKKE_RETT.brevblokkId,
                    GJENOPPTAK_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/gjenopptak_uten_forbruk.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av gjenopptak innvilgelse når bruker har hatt forbruk av dagpengeteller og ingen egenandel igjen`() {
        runBlocking {
            val gjenopptakMelding =
                GjenopptakMelding(
                    vedtak = hentVedtak("/json/gjenopptak/gjenopptak_innvilgelse_ikke_reberegning_forbruk.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            gjenopptakMelding.hentOpplysninger()
            val brevBlokker = gjenopptakMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = gjenopptakMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                    GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                    GJENOPPTAK_REBEREGNING_IKKE_RETT.brevblokkId,
                    GJENOPPTAK_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/gjenopptak.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av gjenopptak innvilgelse når bruker tidligere har hatt permittering og nå innvilges ordinære dp`() {
        runBlocking {
            val gjenopptakMelding =
                GjenopptakMelding(
                    vedtak = hentVedtak("/json/gjenopptak/gjenopptak_innvilgelse_tidligere_perm_naa_ordinaer.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            gjenopptakMelding.hentOpplysninger()
            val brevBlokker = gjenopptakMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = gjenopptakMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                    GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                    GJENOPPTAK_REBEREGNING_IKKE_RETT.brevblokkId,
                    INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                    INNVILGELSE_BARNETILLEGG.brevblokkId,
                    GJENOPPTAK_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/gjenopptak_innvilgelse_tidligere_perm_naa_ordinaer.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av gjenopptak innvilgelse med samordning når bruker har hatt forbruk av dagpengeteller`() {
        runBlocking {
            val gjenopptakMelding =
                GjenopptakMelding(
                    vedtak = hentVedtak("/json/gjenopptak/gjenopptak_innvilgelse_ikke_reberegning_samordnet.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            gjenopptakMelding.hentOpplysninger()
            val brevBlokker = gjenopptakMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = gjenopptakMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                    GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                    GJENOPPTAK_REBEREGNING_IKKE_RETT.brevblokkId,
                    INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                    INNVILGELSE_BARNETILLEGG.brevblokkId,
                    INNVILGELSE_SAMORDNET_SYKEPENGER.brevblokkId,
                    GJENOPPTAK_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/gjenopptak_samordnet.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av gjenopptak innvilgelse når bruker har fått reberegnet grunnlaget`() {
        runBlocking {
            val gjenopptakMelding =
                GjenopptakMelding(
                    vedtak = hentVedtak("/json/gjenopptak/gjenopptak_innvilgelse_reberegning_og_forbruk.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            gjenopptakMelding.hentOpplysninger()
            val brevBlokker = gjenopptakMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = gjenopptakMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                    GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                    GJENOPPTAK_REBEREGNING_UTFØRT.brevblokkId,
                    INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                    INNVILGELSE_BARNETILLEGG.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_1.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_2.brevblokkId,
                    GJENOPPTAK_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/gjenopptak_med_reberegning.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av gjenopptak innvilgelse med til-og-med-dato når bruker har fått reberegnet grunnlaget`() {
        runBlocking {
            val gjenopptakMelding =
                GjenopptakMelding(
                    vedtak = hentVedtak("/json/gjenopptak/gjenopptak_innvilgelse_reberegning_og_til_og_med_dato.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            gjenopptakMelding.hentOpplysninger()
            val brevBlokker = gjenopptakMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = gjenopptakMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    INNVILGELSE_ORDINÆR_FOM_TOM.brevblokkId,
                    GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_1.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_2.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_3.brevblokkId,
                    GJENOPPTAK_REBEREGNING_UTFØRT.brevblokkId,
                    INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                    INNVILGELSE_BARNETILLEGG.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_1.brevblokkId,
                    INNVILGELSE_GRUNNLAG_DEL_2.brevblokkId,
                    GJENOPPTAK_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/gjenopptak_med_reberegning_tom_dato.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av gjenopptak permittering når bruker har hatt forbruk av dagpengeteller og ingen egenandel igjen`() {
        runBlocking {
            val gjenopptakMelding =
                GjenopptakMelding(
                    vedtak = hentVedtak("/json/gjenopptak/gjenopptak_innvilgelse_permittert.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            gjenopptakMelding.hentOpplysninger()
            val brevBlokker = gjenopptakMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = gjenopptakMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    INNVILGELSE_PERMITTERT.brevblokkId,
                    GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE_PERMITTERT.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_1_GJENSTÅENDE_PERM.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_2.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_3.brevblokkId,
                    GJENOPPTAK_REBEREGNING_IKKE_RETT.brevblokkId,
                    GJENOPPTAK_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/gjenopptak_innvilgelse_permittert.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av gjenopptak permittering når antall permitteringsdager er endret, men ikke forbruk`() {
        runBlocking {
            val gjenopptakMelding =
                GjenopptakMelding(
                    vedtak = hentVedtak("/json/gjenopptak/gjenopptak_innvilgelse_endret_permitteringsdager_ikke_forbruk.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            gjenopptakMelding.hentOpplysninger()
            val brevBlokker = gjenopptakMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = gjenopptakMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    INNVILGELSE_PERMITTERT.brevblokkId,
                    GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                    INNVILGELSE_MED_EGENANDEL.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE_PERMITTERT.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_1.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_2_UTEN_FORBRUK.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_3.brevblokkId,
                    GJENOPPTAK_REBEREGNING_IKKE_RETT.brevblokkId,
                    GJENOPPTAK_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/gjenopptak_innvilgelse_endret_permitteringsdager_ikke_forbruk.html",
                content =
                htmlInnhold,
            )
        }
    }

    // Disablet fordi gjenstående permitteringsdager bare ser ut til å gjelde for hver enkelt dag i en beregnet meldeperiode. Usikker på om den kan brukes.
    @Disabled
    @Test
    fun `Html av gjenopptak permittering når permitteringsperioden har forbruk`() {
        runBlocking {
            val gjenopptakMelding =
                GjenopptakMelding(
                    vedtak = hentVedtak("/json/gjenopptak/gjenopptak_innvilgelse_permittert_har_forbruk.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            gjenopptakMelding.hentOpplysninger()
            val brevBlokker = gjenopptakMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = gjenopptakMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    INNVILGELSE_PERMITTERT.brevblokkId,
                    GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE_PERMITTERT.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_1_GJENSTÅENDE_PERM.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_2.brevblokkId,
                    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_3.brevblokkId,
                    GJENOPPTAK_REBEREGNING_IKKE_RETT.brevblokkId,
                    GJENOPPTAK_ARBEIDSTIDEN_DIN.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/gjenopptak_innvilgelse_permittert_har_forbruk.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av stans når bruker har svart Nei på spørsmål om å stå tilmeldt som arbeidssøker`() {
        runBlocking {
            val stansMelding =
                StansMelding(
                    vedtak = hentVedtak("/json/stans/stans_svarte_nei_paa_aa_staa_tilmeldt.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            stansMelding.hentOpplysninger()
            val brevBlokker = stansMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toAutomatiskAvslagHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = stansMelding.hentOpplysninger(),
                    automatiskAvslag =
                        AutomatiskAvslagDTO(
                            fornavn = "Minni",
                            etternavn = "Mus",
                            fodselsnummer = "12345612345",
                            sakId = "019dafe9-a736-7f5a-8e57-ce14d939caf1",
                        ),
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    STANS_INNLEDNING.brevblokkId,
                    STANS_REELL_ARBEIDSSØKER_SVART_NEI_TIL_Å_STÅ_TILMELDT.brevblokkId,
                    STANS_TRENGER_DU_FORTSATT_DAGPENGER.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/stans_svarte_nei_paa_aa_staa_tilmeldt.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av stans når bruker har blitt meldt ut av arbeidssøkerregisteret - ikke manglende meldeplikt`() {
        runBlocking {
            val stansMelding =
                StansMelding(
                    vedtak = hentVedtak("/json/stans/stans_ikke_registrert_arbeidssoker.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            stansMelding.hentOpplysninger()
            val brevBlokker = stansMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toAutomatiskAvslagHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = stansMelding.hentOpplysninger(),
                    automatiskAvslag =
                        AutomatiskAvslagDTO(
                            fornavn = "Minni",
                            etternavn = "Mus",
                            fodselsnummer = "12345612345",
                            sakId = "019dafe9-a736-7f5a-8e57-ce14d939caf1",
                        ),
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    STANS_INNLEDNING.brevblokkId,
                    STANS_REELL_ARBEIDSSØKER_GENERELL.brevblokkId,
                    STANS_TRENGER_DU_FORTSATT_DAGPENGER.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/stans_ikke_registrert_arbeidssoker.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av stans når bruker har arbeidet over terskel tre perioder på rad`() {
        runBlocking {
            val stansMelding =
                StansMelding(
                    vedtak = hentVedtak("/json/stans/stans_arbeid_over_terskel_tre_perioder.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            stansMelding.hentOpplysninger()
            val brevBlokker = stansMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toAutomatiskAvslagHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = stansMelding.hentOpplysninger(),
                    automatiskAvslag =
                        AutomatiskAvslagDTO(
                            fornavn = "Minni",
                            etternavn = "Mus",
                            fodselsnummer = "12345612345",
                            sakId = "019dafe9-a736-7f5a-8e57-ce14d939caf1",
                        ),
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    STANS_INNLEDNING.brevblokkId,
                    STANS_ARBEID_OVER_TERSKEL.brevblokkId,
                    STANS_TRENGER_DU_FORTSATT_DAGPENGER.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/stans_arbeid_over_terskel_tre_perioder.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av stans når bruker ikke har levert meldekort i tide`() {
        runBlocking {
            val stansMelding =
                StansMelding(
                    vedtak = hentVedtak("/json/stans/stans_ikke_opprettholdt_meldeplikt.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            stansMelding.hentOpplysninger()
            val brevBlokker = stansMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toAutomatiskAvslagHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = stansMelding.hentOpplysninger(),
                    automatiskAvslag =
                        AutomatiskAvslagDTO(
                            fornavn = "Minni",
                            etternavn = "Mus",
                            fodselsnummer = "12345612345",
                            sakId = "019dafe9-a736-7f5a-8e57-ce14d939caf1",
                        ),
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    STANS_INNLEDNING.brevblokkId,
                    STANS_IKKE_MELDT_SEG_I_TIDE.brevblokkId,
                    STANS_TRENGER_DU_FORTSATT_DAGPENGER.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/stans_ikke_opprettholdt_meldeplikt.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av stans når bruker har fylt 67`() {
        runBlocking {
            val stansMelding =
                StansMelding(
                    vedtak = hentVedtak("/json/stans/stans_ikke_opprettholdt_meldeplikt.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            stansMelding.hentOpplysninger()
            val brevBlokker = stansMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toAutomatiskAvslagHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = stansMelding.hentOpplysninger(),
                    automatiskAvslag =
                        AutomatiskAvslagDTO(
                            fornavn = "Minni",
                            etternavn = "Mus",
                            fodselsnummer = "12345612345",
                            sakId = "019dafe9-a736-7f5a-8e57-ce14d939caf1",
                        ),
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    STANS_INNLEDNING.brevblokkId,
                    STANS_IKKE_MELDT_SEG_I_TIDE.brevblokkId,
                    STANS_TRENGER_DU_FORTSATT_DAGPENGER.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/stans_ikke_opprettholdt_meldeplikt.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av stans når bruker har oppgitt uriktige eller manglende opplysninger`() {
        runBlocking {
            val stansMelding =
                StansMelding(
                    vedtak = hentVedtak("/json/stans/stans_uriktige_eller_manglende_opplysninger.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            stansMelding.hentOpplysninger()
            val brevBlokker = stansMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = stansMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    STANS_INNLEDNING.brevblokkId,
                    STANS_URIKTIGE_ELLER_MANGLENDE_OPPLYSNINGER_DEL_1.brevblokkId,
                    STANS_URIKTIGE_ELLER_MANGLENDE_OPPLYSNINGER_DEL_2.brevblokkId,
                    STANS_TRENGER_DU_FORTSATT_DAGPENGER.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/stans_uriktige_eller_manglende_opplysninger.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av stans når bruker ikke har gitt alle nødvendige opplysninger`() {
        runBlocking {
            val stansMelding =
                StansMelding(
                    vedtak = hentVedtak("/json/stans/stans_ikke_gitt_alle_nodvendige_opplysninger.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            stansMelding.hentOpplysninger()
            val brevBlokker = stansMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = stansMelding.hentOpplysninger(),
                    meldingOmVedtakData = meldingOmVedtakData,
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    STANS_INNLEDNING.brevblokkId,
                    STANS_URIKTIGE_ELLER_MANGLENDE_OPPLYSNINGER_DEL_1.brevblokkId,
                    STANS_URIKTIGE_ELLER_MANGLENDE_OPPLYSNINGER_DEL_2.brevblokkId,
                    STANS_TRENGER_DU_FORTSATT_DAGPENGER.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/stans_ikke_gitt_alle_nodvendige_opplysninger.html",
                content =
                htmlInnhold,
            )
        }
    }

    @Test
    fun `Html av endring når sats for barnetillegg endres`() {
        runBlocking {
            val endringMelding =
                EndringMelding(
                    vedtak = hentVedtak("/json/endring/endring_sats_barnetillegg.json"),
                    alleBrevblokker = sanityKlient.hentBrevBlokker(),
                )
            endringMelding.hentOpplysninger()
            val brevBlokker = endringMelding.hentBrevBlokker()
            val htmlInnhold =
                HtmlConverter.toAutomatiskAvslagHtml(
                    brevBlokker = brevBlokker,
                    opplysninger = endringMelding.hentOpplysninger(),
                    automatiskAvslag =
                        AutomatiskAvslagDTO(
                            fornavn = "Minni",
                            etternavn = "Mus",
                            fodselsnummer = "12345612345",
                            sakId = "019dafe9-a736-7f5a-8e57-ce14d939caf1",
                        ),
                )

            htmlInnhold brevblokkRekkefølgeShouldBe
                listOf(
                    ENDRING_AV_BARNETILLEGGET.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    RETT_TIL_Å_KLAGE.brevBlokkId,
                    RETT_TIL_INNSYN.brevBlokkId,
                    PERSONOPPLYSNINGER.brevBlokkId,
                    HJELP_FRA_ANDRE.brevBlokkId,
                    VEILEDNING_FRA_NAV.brevBlokkId,
                    SPØRSMÅL.brevBlokkId,
                )
            writeStringToFile(
                filePath = "build/temp/endring_sats_barnetillegg.html",
                content =
                htmlInnhold,
            )
        }
    }

    private infix fun String.brevblokkRekkefølgeShouldBe(expectedOrder: List<String>) {
        val document: Document = Jsoup.parse(this)
        val elements: List<Element> = document.select("[data-brevblokk-id]")

        val actualOrder = elements.map { it.attr("data-brevblokk-id") }
        actualOrder shouldBe expectedOrder
    }
}
