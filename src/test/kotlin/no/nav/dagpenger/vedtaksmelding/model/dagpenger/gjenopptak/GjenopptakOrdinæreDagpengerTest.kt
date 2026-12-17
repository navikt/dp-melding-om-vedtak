package no.nav.dagpenger.vedtaksmelding.model.dagpenger.gjenopptak

import io.kotest.assertions.throwables.shouldNotThrowAny
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.DagpengerOpplysning
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Opprinnelse
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Periode
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtak
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.HJELP_FRA_ANDRE
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.PERSONOPPLYSNINGER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.RETT_TIL_INNSYN
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.RETT_TIL_Å_KLAGE
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.SPØRSMÅL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.FasteBrevblokker.VEILEDNING_FRA_NAV
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding.ManglerBrevstøtte
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_ARBEIDSTIDEN_DIN
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_DAGPENGEPERIODE
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_3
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
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_REBEREGNING_UTFØRT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_VIDEREFØR_TIDSBEGRENSET_BORTFALL_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.GJENOPPTAK_VIDEREFØR_TIDSBEGRENSET_BORTFALL_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_BARNETILLEGG
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_GODKJENT_LOKAL_ELLER_DELTID_ARBEIDSSØKER_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_GODKJENT_LOKAL_ELLER_DELTID_ARBEIDSSØKER_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_GRUNNLAG_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_GRUNNLAG_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_MED_EGENANDEL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_MELDEKORT_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_MELDEKORT_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_MELD_FRA_OM_ENDRINGER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_NITTI_PROSENT_REGEL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_ORDINÆR_FOM_TOM
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SAMORDNET_GENERISK
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SAMORDNET_OMSORGSPENGER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SAMORDNET_PLEIEPENGER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SANKSJON_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SANKSJON_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SANKSJON_INNLEDNING
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SKATTEKORT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_STANS_ÅRSAKER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_UTBETALING
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE
import no.nav.dagpenger.vedtaksmelding.uuid.UUIDv7
import org.junit.jupiter.api.Test
import java.time.LocalDate

class GjenopptakOrdinæreDagpengerTest {
    private val behandlingId = UUIDv7.ny()

    @Test
    fun `Kriterier for å lage gjenopptak-brev`() {
        shouldThrow<ManglerBrevstøtte> {
            GjenopptakMelding(
                vedtak =
                    Vedtak(
                        behandlingId = behandlingId,
                        utfall = Vedtak.Utfall.AVSLÅTT,
                        automatiskBehandling = false,
                        opplysninger = emptySet(),
                        behandletHendelseType = "SØKNAD",
                    ),
                alleBrevblokker = emptyList(),
            )
        }
        shouldThrow<ManglerBrevstøtte> {
            GjenopptakMelding(
                vedtak =
                    Vedtak(
                        behandlingId = behandlingId,
                        utfall = Vedtak.Utfall.INNVILGET,
                        automatiskBehandling = false,
                        opplysninger = emptySet(),
                        behandletHendelseType = "SØKNAD",
                    ),
                alleBrevblokker = emptyList(),
            )
        }
        shouldThrow<ManglerBrevstøtte> {
            GjenopptakMelding(
                vedtak =
                    Vedtak(
                        behandlingId = behandlingId,
                        utfall = Vedtak.Utfall.STANS,
                        automatiskBehandling = true,
                        opplysninger = emptySet(),
                        behandletHendelseType = "SØKNAD",
                    ),
                alleBrevblokker = emptyList(),
            )
        }
        shouldNotThrowAny {
            GjenopptakMelding(
                vedtak =
                    Vedtak(
                        behandlingId = behandlingId,
                        utfall = Vedtak.Utfall.GJENOPPTAK,
                        automatiskBehandling = false,
                        opplysninger = emptySet(),
                        behandletHendelseType = "SØKNAD",
                    ),
                alleBrevblokker = emptyList(),
            )
        }
    }

    @Test
    fun `Riktige brevblokker når det ikke er reberegnet grunnlag og ikke forbrukt av dagpengeperioden`() {
        val forventedeBrevblokkIder =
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
        GjenopptakMelding(
            vedtak =
                Vedtak(
                    behandlingId = behandlingId,
                    utfall = Vedtak.Utfall.GJENOPPTAK,
                    automatiskBehandling = false,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.Egenandel(3000, listOf(Periode(3000, Opprinnelse.NY))),
                            DagpengerOpplysning.GrunnlagErReberegnet(verdi = false),
                        ),
                    behandletHendelseType = "SØKNAD",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }

    @Test
    fun `Riktige brevblokker ved sanksjon når det ikke er reberegnet grunnlag og ikke forbrukt av dagpengeperioden`() {
        val forventedeBrevblokkIder =
            listOf(
                GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                INNVILGELSE_SANKSJON_INNLEDNING.brevblokkId,
                INNVILGELSE_MED_EGENANDEL.brevblokkId,
                INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                INNVILGELSE_SANKSJON_DEL_1.brevblokkId,
                INNVILGELSE_SANKSJON_DEL_2.brevblokkId,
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
        GjenopptakMelding(
            vedtak =
                Vedtak(
                    behandlingId = behandlingId,
                    utfall = Vedtak.Utfall.GJENOPPTAK,
                    automatiskBehandling = false,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.Egenandel(3000, listOf(Periode(3000, Opprinnelse.NY))),
                            DagpengerOpplysning.GrunnlagErReberegnet(verdi = false),
                            DagpengerOpplysning.ErIlagtSanksjonsperiodeVedSelvforskyldtArbeidsløshet(
                                true,
                                listOf(Periode(true, Opprinnelse.NY)),
                            ),
                            DagpengerOpplysning.AntallUkerMedSanksjon(18, listOf(Periode(18, Opprinnelse.NY))),
                        ),
                    behandletHendelseType = "SØKNAD",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }

    @Test
    fun `Riktige brevblokker ved sanksjon når det gjenstår noe fra tidligere sanksjon`() {
        val forventedeBrevblokkIder =
            listOf(
                GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                GJENOPPTAK_INNLEDNING_GJENSTAAENDE_SANKSJON.brevblokkId,
                INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                GJENOPPTAK_GJENSTAAENDE_SANKSJON_DEL_1.brevblokkId,
                GJENOPPTAK_GJENSTAAENDE_SANKSJON_DEL_2.brevblokkId,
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
        GjenopptakMelding(
            vedtak =
                Vedtak(
                    behandlingId = behandlingId,
                    utfall = Vedtak.Utfall.GJENOPPTAK,
                    automatiskBehandling = false,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.EgenandelGjenstående(verdi = 0, listOf(Periode(verdi = 0, Opprinnelse.ARVET))),
                            DagpengerOpplysning.GrunnlagErReberegnet(verdi = false),
                            DagpengerOpplysning.ErIlagtSanksjonsperiodeVedSelvforskyldtArbeidsløshet(
                                true,
                                listOf(Periode(true, Opprinnelse.ARVET)),
                            ),
                            DagpengerOpplysning.AntallUkerMedSanksjon(18, listOf(Periode(18, Opprinnelse.ARVET))),
                            DagpengerOpplysning.AntallSanksjonsdagerSomGjenstår(23, listOf(Periode(23, Opprinnelse.ARVET))),
                        ),
                    behandletHendelseType = "SØKNAD",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }

    @Test
    fun `Riktige brevblokker ved ny periode tidsbegrenset bortfall`() {
        val forventedeBrevblokkIder =
            listOf(
                GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                GJENOPPTAK_INNLEDNING_NY_PERIODE_TIDSBEGRENSET_BORTFALL.brevblokkId,
                INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                GJENOPPTAK_NY_PERIODE_TIDSBEGRENSET_BORTFALL_DEL_1.brevblokkId,
                GJENOPPTAK_NY_PERIODE_TIDSBEGRENSET_BORTFALL_DEL_2.brevblokkId,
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
        GjenopptakMelding(
            vedtak =
                Vedtak(
                    behandlingId = behandlingId,
                    utfall = Vedtak.Utfall.GJENOPPTAK,
                    automatiskBehandling = false,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.Egenandel(verdi = 3000, listOf(Periode(verdi = 3000, Opprinnelse.ARVET))),
                            DagpengerOpplysning.EgenandelGjenstående(verdi = 0, listOf(Periode(verdi = 0, Opprinnelse.ARVET))),
                            DagpengerOpplysning.GrunnlagErReberegnet(verdi = false),
                            DagpengerOpplysning.AntallStønadsdagerSomGjenstår(verdi = 100, listOf(Periode(verdi = 100, Opprinnelse.ARVET))),
                            DagpengerOpplysning.ErIlagtTidsbegrensetBortfall(verdi = true, listOf(Periode(verdi = true, Opprinnelse.NY))),
                            DagpengerOpplysning.ErIlagtNyPeriodeTidsbegrensetBortfall(verdi = true),
                            DagpengerOpplysning.AntallUkerMedTidsbegrensetBortfall(verdi = 12, listOf(Periode(verdi = 12, Opprinnelse.NY))),
                        ),
                    behandletHendelseType = "SØKNAD",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }

    @Test
    fun `Riktige brevblokker ved videreføring av periode med tidsbegrenset bortfall`() {
        val forventedeBrevblokkIder =
            listOf(
                GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                GJENOPPTAK_INNLEDNING_VIDEREFØR_TIDSBEGRENSET_BORTFALL.brevblokkId,
                INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                GJENOPPTAK_VIDEREFØR_TIDSBEGRENSET_BORTFALL_DEL_1.brevblokkId,
                GJENOPPTAK_VIDEREFØR_TIDSBEGRENSET_BORTFALL_DEL_2.brevblokkId,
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
        GjenopptakMelding(
            vedtak =
                Vedtak(
                    behandlingId = behandlingId,
                    utfall = Vedtak.Utfall.GJENOPPTAK,
                    automatiskBehandling = false,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.Egenandel(verdi = 3000, perioder = listOf(Periode(verdi = 3000, Opprinnelse.ARVET))),
                            DagpengerOpplysning.EgenandelGjenstående(verdi = 0, perioder = listOf(Periode(verdi = 0, Opprinnelse.ARVET))),
                            DagpengerOpplysning.GrunnlagErReberegnet(verdi = false),
                            DagpengerOpplysning.AntallStønadsdagerSomGjenstår(
                                verdi = 100,
                                perioder = listOf(Periode(verdi = 100, Opprinnelse.ARVET)),
                            ),
                            DagpengerOpplysning.ErIlagtTidsbegrensetBortfall(
                                verdi = true,
                                perioder = listOf(Periode(verdi = true, Opprinnelse.ARVET)),
                            ),
                            DagpengerOpplysning.ErIlagtNyPeriodeTidsbegrensetBortfall(verdi = false),
                            DagpengerOpplysning.AntallUkerMedTidsbegrensetBortfall(
                                verdi = 12,
                                perioder = listOf(Periode(verdi = 12, Opprinnelse.ARVET)),
                            ),
                            DagpengerOpplysning.AntallDagerMedTidsbegrensetBortfallSomGjenstår(
                                verdi = 23,
                                perioder = listOf(Periode(verdi = 23, Opprinnelse.ARVET)),
                            ),
                        ),
                    behandletHendelseType = "SØKNAD",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }

    @Test
    fun `Riktige brevblokker når det ikke er reberegnet grunnlag og ikke forbrukt av dagpengeperioden og til-dato har verdi`() {
        val forventedeBrevblokkIder =
            listOf(
                INNVILGELSE_ORDINÆR_FOM_TOM.brevblokkId,
                GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                INNVILGELSE_MED_EGENANDEL.brevblokkId,
                INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                GJENOPPTAK_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_1.brevblokkId,
                GJENOPPTAK_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_2.brevblokkId,
                GJENOPPTAK_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_3.brevblokkId,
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
        GjenopptakMelding(
            vedtak =
                Vedtak(
                    behandlingId = behandlingId,
                    utfall = Vedtak.Utfall.GJENOPPTAK,
                    automatiskBehandling = false,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.Egenandel(3000, listOf(Periode(3000, Opprinnelse.NY))),
                            DagpengerOpplysning.GrunnlagErReberegnet(verdi = false),
                            DagpengerOpplysning.SisteDagMedRett(LocalDate.of(2026, 7, 10)),
                        ),
                    behandletHendelseType = "SØKNAD",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }

    @Test
    fun `Riktige brevblokker når det ikke er reberegnet grunnlag og forbruk av periode`() {
        val forventedeBrevblokkIder =
            listOf(
                GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                GJENOPPTAK_INNLEDNING_EGENANDEL.brevblokkId,
                INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                GJENOPPTAK_REBEREGNING_IKKE_RETT.brevblokkId,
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
        GjenopptakMelding(
            vedtak =
                Vedtak(
                    behandlingId = behandlingId,
                    utfall = Vedtak.Utfall.GJENOPPTAK,
                    automatiskBehandling = false,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.Egenandel(verdi = 3000, listOf(Periode(verdi = 3000, Opprinnelse.NY))),
                            DagpengerOpplysning.EgenandelGjenstående(verdi = 2000, listOf(Periode(verdi = 2000, Opprinnelse.NY))),
                            DagpengerOpplysning.GrunnlagErReberegnet(verdi = false),
                            DagpengerOpplysning.AntallStønadsdagerSomGjenstår(verdi = 259, listOf(Periode(verdi = 259, Opprinnelse.NY))),
                        ),
                    behandletHendelseType = "SØKNAD",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }

    @Test
    fun `Riktige brevblokker ved reberegnet grunnlag og forbruk av periode`() {
        val forventedeBrevblokkIder =
            listOf(
                GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                GJENOPPTAK_INNLEDNING_EGENANDEL.brevblokkId,
                INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                GJENOPPTAK_REBEREGNING_UTFØRT.brevblokkId,
                INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                INNVILGELSE_GRUNNLAG_DEL_1.brevblokkId,
                INNVILGELSE_GRUNNLAG_DEL_2.brevblokkId,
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
        GjenopptakMelding(
            vedtak =
                Vedtak(
                    behandlingId = behandlingId,
                    utfall = Vedtak.Utfall.GJENOPPTAK,
                    automatiskBehandling = false,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.Egenandel(verdi = 3000, listOf(Periode(verdi = 3000, Opprinnelse.NY))),
                            DagpengerOpplysning.EgenandelGjenstående(verdi = 2000, listOf(Periode(verdi = 2000, Opprinnelse.NY))),
                            DagpengerOpplysning.GrunnlagErReberegnet(verdi = true),
                            DagpengerOpplysning.AntallStønadsdagerSomGjenstår(verdi = 259, listOf(Periode(verdi = 259, Opprinnelse.NY))),
                        ),
                    behandletHendelseType = "SØKNAD",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }

    @Test
    fun `Riktige brevblokker ved reberegnet grunnlag, forbruk av periode og barnetillegg`() {
        val forventedeBrevblokkIder =
            listOf(
                GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                GJENOPPTAK_INNLEDNING_EGENANDEL.brevblokkId,
                INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                GJENOPPTAK_REBEREGNING_UTFØRT.brevblokkId,
                INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                INNVILGELSE_BARNETILLEGG.brevblokkId,
                INNVILGELSE_GRUNNLAG_DEL_1.brevblokkId,
                INNVILGELSE_GRUNNLAG_DEL_2.brevblokkId,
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
        GjenopptakMelding(
            vedtak =
                Vedtak(
                    behandlingId = behandlingId,
                    utfall = Vedtak.Utfall.GJENOPPTAK,
                    automatiskBehandling = false,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.Egenandel(verdi = 3000, listOf(Periode(verdi = 3000, Opprinnelse.NY))),
                            DagpengerOpplysning.EgenandelGjenstående(verdi = 2000, listOf(Periode(verdi = 2000, Opprinnelse.NY))),
                            DagpengerOpplysning.GrunnlagErReberegnet(verdi = true),
                            DagpengerOpplysning.AntallStønadsdagerSomGjenstår(verdi = 259, listOf(Periode(verdi = 259, Opprinnelse.NY))),
                            DagpengerOpplysning.AntallBarnSomGirRettTilBarnetillegg(verdi = 3, listOf(Periode(verdi = 3, Opprinnelse.NY))),
                        ),
                    behandletHendelseType = "SØKNAD",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }

    @Test
    fun `Riktige brevblokker ved reberegnet grunnlag, forbruk av periode, barnetillegg og bruk av nittiprosentregel`() {
        val forventedeBrevblokkIder =
            listOf(
                GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                GJENOPPTAK_INNLEDNING_EGENANDEL.brevblokkId,
                INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                GJENOPPTAK_REBEREGNING_UTFØRT.brevblokkId,
                INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                INNVILGELSE_BARNETILLEGG.brevblokkId,
                INNVILGELSE_NITTI_PROSENT_REGEL.brevblokkId,
                INNVILGELSE_GRUNNLAG_DEL_1.brevblokkId,
                INNVILGELSE_GRUNNLAG_DEL_2.brevblokkId,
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
        GjenopptakMelding(
            vedtak =
                Vedtak(
                    behandlingId = behandlingId,
                    utfall = Vedtak.Utfall.GJENOPPTAK,
                    automatiskBehandling = false,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.Egenandel(verdi = 3000, listOf(Periode(verdi = 3000, Opprinnelse.NY))),
                            DagpengerOpplysning.EgenandelGjenstående(verdi = 2000, listOf(Periode(verdi = 2000, Opprinnelse.NY))),
                            DagpengerOpplysning.GrunnlagErReberegnet(verdi = true),
                            DagpengerOpplysning.AntallStønadsdagerSomGjenstår(verdi = 259, listOf(Periode(verdi = 259, Opprinnelse.NY))),
                            DagpengerOpplysning.AntallBarnSomGirRettTilBarnetillegg(verdi = 3, listOf(Periode(verdi = 3, Opprinnelse.NY))),
                            DagpengerOpplysning.AndelAvDagsatsMedBarnetilleggSomOverstigerMaksAndelAvDagpengegrunnlaget(
                                verdi = 50,
                                listOf(Periode(verdi = 50, Opprinnelse.NY)),
                            ),
                        ),
                    behandletHendelseType = "SØKNAD",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }

    @Test
    fun `Riktige brevblokker ved reberegnet grunnlag, forbruk av periode og samordning med pleiepenger`() {
        val forventedeBrevblokkIder =
            listOf(
                GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                GJENOPPTAK_REBEREGNING_UTFØRT.brevblokkId,
                INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                INNVILGELSE_SAMORDNET_PLEIEPENGER.brevblokkId,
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
        GjenopptakMelding(
            vedtak =
                Vedtak(
                    behandlingId = behandlingId,
                    utfall = Vedtak.Utfall.GJENOPPTAK,
                    automatiskBehandling = false,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.GrunnlagErReberegnet(verdi = true),
                            DagpengerOpplysning.EgenandelGjenstående(verdi = 0, listOf(Periode(verdi = 0, Opprinnelse.NY))),
                            DagpengerOpplysning.AntallStønadsdagerSomGjenstår(verdi = 259, listOf(Periode(verdi = 259, Opprinnelse.NY))),
                            DagpengerOpplysning.HarSamordnet(verdi = true, listOf(Periode(verdi = true, Opprinnelse.NY))),
                            DagpengerOpplysning.PleiepengerDagsats(verdi = 260, listOf(Periode(verdi = 260, Opprinnelse.NY))),
                        ),
                    behandletHendelseType = "SØKNAD",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }

    @Test
    fun `Riktige brevblokker ved reberegnet grunnlag, forbruk av periode og samordning med flere ytelser`() {
        val forventedeBrevblokkIder =
            listOf(
                GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                GJENOPPTAK_INNLEDNING_EGENANDEL.brevblokkId,
                INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                GJENOPPTAK_REBEREGNING_UTFØRT.brevblokkId,
                INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                INNVILGELSE_BARNETILLEGG.brevblokkId,
                INNVILGELSE_SAMORDNET_GENERISK.brevblokkId,
                INNVILGELSE_GRUNNLAG_DEL_1.brevblokkId,
                INNVILGELSE_GRUNNLAG_DEL_2.brevblokkId,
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
        GjenopptakMelding(
            vedtak =
                Vedtak(
                    behandlingId = behandlingId,
                    utfall = Vedtak.Utfall.GJENOPPTAK,
                    automatiskBehandling = false,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.Egenandel(verdi = 3000, listOf(Periode(verdi = 3000, Opprinnelse.NY))),
                            DagpengerOpplysning.EgenandelGjenstående(verdi = 2000, listOf(Periode(verdi = 2000, Opprinnelse.NY))),
                            DagpengerOpplysning.GrunnlagErReberegnet(verdi = true),
                            DagpengerOpplysning.AntallStønadsdagerSomGjenstår(verdi = 259, listOf(Periode(verdi = 259, Opprinnelse.NY))),
                            DagpengerOpplysning.AntallBarnSomGirRettTilBarnetillegg(verdi = 3, listOf(Periode(verdi = 3, Opprinnelse.NY))),
                            DagpengerOpplysning.HarSamordnet(verdi = true, listOf(Periode(verdi = true, Opprinnelse.NY))),
                            DagpengerOpplysning.PleiepengerDagsats(verdi = 260, listOf(Periode(verdi = 260, Opprinnelse.NY))),
                            DagpengerOpplysning.SykepengerDagsats(verdi = 100, listOf(Periode(verdi = 100, Opprinnelse.NY))),
                        ),
                    behandletHendelseType = "SØKNAD",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }

    @Test
    fun `Riktige brevblokker ved reberegnet grunnlag, barnetillegg, nittiprosentregel og samordning`() {
        val forventedeBrevblokkIder =
            listOf(
                GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                GJENOPPTAK_REBEREGNING_UTFØRT.brevblokkId,
                INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId,
                INNVILGELSE_BARNETILLEGG.brevblokkId,
                INNVILGELSE_NITTI_PROSENT_REGEL.brevblokkId,
                INNVILGELSE_SAMORDNET_OMSORGSPENGER.brevblokkId,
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
        GjenopptakMelding(
            vedtak =
                Vedtak(
                    behandlingId = behandlingId,
                    utfall = Vedtak.Utfall.GJENOPPTAK,
                    automatiskBehandling = false,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.GrunnlagErReberegnet(verdi = true),
                            DagpengerOpplysning.EgenandelGjenstående(verdi = 0, listOf(Periode(verdi = 0, Opprinnelse.NY))),
                            DagpengerOpplysning.AntallStønadsdagerSomGjenstår(verdi = 259, listOf(Periode(verdi = 259, Opprinnelse.NY))),
                            DagpengerOpplysning.AntallBarnSomGirRettTilBarnetillegg(verdi = 3, listOf(Periode(verdi = 3, Opprinnelse.NY))),
                            DagpengerOpplysning.HarSamordnet(verdi = true, listOf(Periode(verdi = true, Opprinnelse.NY))),
                            DagpengerOpplysning.OmsorgspengerDagsats(verdi = 260, listOf(Periode(verdi = 260, Opprinnelse.NY))),
                            DagpengerOpplysning.AndelAvDagsatsMedBarnetilleggSomOverstigerMaksAndelAvDagpengegrunnlaget(
                                verdi = 100,
                                listOf(Periode(verdi = 100, Opprinnelse.NY)),
                            ),
                        ),
                    behandletHendelseType = "SØKNAD",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }

    @Test
    fun `Riktige brevblokker når det ikke er reberegnet grunnlag, forbruk av periode og godkjent lokal arbeidssøker`() {
        val forventedeBrevblokkIder =
            listOf(
                GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                GJENOPPTAK_INNLEDNING_EGENANDEL.brevblokkId,
                INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                GJENOPPTAK_REBEREGNING_IKKE_RETT.brevblokkId,
                GJENOPPTAK_ARBEIDSTIDEN_DIN.brevblokkId,
                INNVILGELSE_GODKJENT_LOKAL_ELLER_DELTID_ARBEIDSSØKER_DEL_1.brevblokkId,
                INNVILGELSE_GODKJENT_LOKAL_ELLER_DELTID_ARBEIDSSØKER_DEL_2.brevblokkId,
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
        GjenopptakMelding(
            vedtak =
                Vedtak(
                    behandlingId = behandlingId,
                    utfall = Vedtak.Utfall.GJENOPPTAK,
                    automatiskBehandling = false,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.Egenandel(verdi = 3000, listOf(Periode(verdi = 3000, Opprinnelse.NY))),
                            DagpengerOpplysning.EgenandelGjenstående(verdi = 2000, listOf(Periode(verdi = 2000, Opprinnelse.NY))),
                            DagpengerOpplysning.GrunnlagErReberegnet(verdi = false),
                            DagpengerOpplysning.AntallStønadsdagerSomGjenstår(verdi = 259, listOf(Periode(verdi = 259, Opprinnelse.NY))),
                            DagpengerOpplysning.GodkjentLokalArbeidssøker(true, listOf(Periode(true, Opprinnelse.NY))),
                        ),
                    behandletHendelseType = "SØKNAD",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }

    @Test
    fun `Riktige brevblokker når det ikke er reberegnet grunnlag, forbruk av periode og godkjent deltidssøker`() {
        val forventedeBrevblokkIder =
            listOf(
                GJENOPPTAK_INNLEDNING_VIRKNINGSDATO.brevblokkId,
                GJENOPPTAK_INNLEDNING_SAMME_PERIODE.brevblokkId,
                GJENOPPTAK_INNLEDNING_EGENANDEL.brevblokkId,
                INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId,
                GJENOPPTAK_DAGPENGEPERIODE.brevblokkId,
                GJENOPPTAK_REBEREGNING_IKKE_RETT.brevblokkId,
                GJENOPPTAK_ARBEIDSTIDEN_DIN.brevblokkId,
                INNVILGELSE_GODKJENT_LOKAL_ELLER_DELTID_ARBEIDSSØKER_DEL_1.brevblokkId,
                INNVILGELSE_GODKJENT_LOKAL_ELLER_DELTID_ARBEIDSSØKER_DEL_2.brevblokkId,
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
        GjenopptakMelding(
            vedtak =
                Vedtak(
                    behandlingId = behandlingId,
                    utfall = Vedtak.Utfall.GJENOPPTAK,
                    automatiskBehandling = false,
                    opplysninger =
                        setOf(
                            DagpengerOpplysning.Egenandel(verdi = 3000, listOf(Periode(verdi = 3000, Opprinnelse.NY))),
                            DagpengerOpplysning.EgenandelGjenstående(verdi = 2000, listOf(Periode(verdi = 2000, Opprinnelse.NY))),
                            DagpengerOpplysning.GrunnlagErReberegnet(verdi = false),
                            DagpengerOpplysning.AntallStønadsdagerSomGjenstår(verdi = 259, listOf(Periode(verdi = 259, Opprinnelse.NY))),
                            DagpengerOpplysning.GodkjentKunDeltidssøker(true, listOf(Periode(true, Opprinnelse.NY))),
                        ),
                    behandletHendelseType = "SØKNAD",
                ),
            alleBrevblokker = emptyList(),
        ).brevBlokkIder() shouldBe forventedeBrevblokkIder
    }
}
