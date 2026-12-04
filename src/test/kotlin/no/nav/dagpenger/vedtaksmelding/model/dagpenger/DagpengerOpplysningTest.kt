package no.nav.dagpenger.vedtaksmelding.model.dagpenger

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import no.nav.dagpenger.vedtaksmelding.util.readFile
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test
import java.time.LocalDate
import java.time.YearMonth

@Suppress("ktlint:standard:max-line-length")
class DagpengerOpplysningTest {
    @Test
    fun `Skal kunne lage alle type opplysninger ordninær`() {
        val behandlingsresultatData =
            BehandlingsresultatData("/json/innvilgelse/innvilgelse_ordinaer.json".readFile())
        setOf(
            DagpengerOpplysning.KravTilProsentvisTapAvArbeidstid(behandlingsresultatData),
            DagpengerOpplysning.InntektskravSiste12Måneder(behandlingsresultatData),
            DagpengerOpplysning.InntektskravSiste36Måneder(behandlingsresultatData),
            DagpengerOpplysning.TerskelFor12Måneder(behandlingsresultatData),
            DagpengerOpplysning.ArbeidsinntektSiste12Måneder(behandlingsresultatData),
            DagpengerOpplysning.ArbeidsinntektSiste36Måneder(behandlingsresultatData),
            DagpengerOpplysning.BruktBeregningsregelGrunnlag(behandlingsresultatData),
            DagpengerOpplysning.HarBruktBeregningsregelArbeidstidSiste6Måneder(behandlingsresultatData),
            DagpengerOpplysning.HarBruktBeregningsregelArbeidstidSiste12Måneder(behandlingsresultatData),
            DagpengerOpplysning.HarBruktBeregningsregelArbeidstidSiste36Måneder(behandlingsresultatData),
            DagpengerOpplysning.UtbetaltArbeidsinntektPeriode1(behandlingsresultatData),
            DagpengerOpplysning.UtbetaltArbeidsinntektPeriode2(behandlingsresultatData),
            DagpengerOpplysning.UtbetaltArbeidsinntektPeriode3(behandlingsresultatData),
            DagpengerOpplysning.AntallStønadsukerSomGisVedOrdinæreDagpenger(behandlingsresultatData),
            DagpengerOpplysning.AndelAvDagsatsMedBarnetilleggSomOverstigerMaksAndelAvDagpengegrunnlaget(
                behandlingsresultatData,
            ),
            DagpengerOpplysning.BarnetilleggIKroner(behandlingsresultatData),
            DagpengerOpplysning.FørsteMånedAvOpptjeningsperiode(behandlingsresultatData),
            DagpengerOpplysning.SisteMånedAvOpptjeningsperiode(behandlingsresultatData),
            DagpengerOpplysning.SeksGangerGrunnbeløp(behandlingsresultatData),
            DagpengerOpplysning.Aldersgrense(behandlingsresultatData),
            DagpengerOpplysning.Grunnlag(behandlingsresultatData),
            DagpengerOpplysning.DagsatsMedBarnetilleggEtterSamordningOg90ProsentRegel(behandlingsresultatData),
            DagpengerOpplysning.Virkningsdato(behandlingsresultatData),
            DagpengerOpplysning.FastsattVanligArbeidstidPerUke(behandlingsresultatData),
            DagpengerOpplysning.FastsattNyArbeidstidPerUke(behandlingsresultatData),
            DagpengerOpplysning.HarSamordnet(behandlingsresultatData),
            DagpengerOpplysning.SykepengerDagsats(behandlingsresultatData),
            DagpengerOpplysning.PleiepengerDagsats(behandlingsresultatData),
            DagpengerOpplysning.OmsorgspengerDagsats(behandlingsresultatData),
            DagpengerOpplysning.OpplæringspengerDagsats(behandlingsresultatData),
            DagpengerOpplysning.UføreDagsats(behandlingsresultatData),
            DagpengerOpplysning.ForeldrepengerDagsats(behandlingsresultatData),
            DagpengerOpplysning.SvangerskapspengerDagsats(behandlingsresultatData),
            DagpengerOpplysning.OppfyllerKravTilMinsteinntekt(behandlingsresultatData),
            DagpengerOpplysning.Egenandel(behandlingsresultatData),
            DagpengerOpplysning.KravTilArbeidssøker(behandlingsresultatData),
            DagpengerOpplysning.OppfyllerKravTilMobilitet(behandlingsresultatData),
            DagpengerOpplysning.OppfyllerKravTilArbeidsfør(behandlingsresultatData),
            DagpengerOpplysning.OppfyllerKravTilArbeidssøker(behandlingsresultatData),
            DagpengerOpplysning.OppfyllerKravetTilEthvertArbeid(behandlingsresultatData),
            DagpengerOpplysning.OppyllerKravTilRegistrertArbeidssøker(behandlingsresultatData),
            DagpengerOpplysning.OppfyllerKravetTilIkkeUtestengt(behandlingsresultatData),
            DagpengerOpplysning.OppfyllerKravetTilOpphold(behandlingsresultatData),
            DagpengerOpplysning.IkkeFulleYtelser(behandlingsresultatData),
            DagpengerOpplysning.KravTilTapAvArbeidsinntektOgArbeidstid(behandlingsresultatData),
            DagpengerOpplysning.OppfyllerVilkåretOmTapAvArbeidstid(behandlingsresultatData),
            DagpengerOpplysning.KravTilTapAvArbeidsinntekt(behandlingsresultatData),
            DagpengerOpplysning.IkkeStreikEllerLockout(behandlingsresultatData),
            DagpengerOpplysning.KravTilAlder(behandlingsresultatData),
            DagpengerOpplysning.KravTilUtdanning(behandlingsresultatData),
            DagpengerOpplysning.OppfyllerMedlemskap(behandlingsresultatData),
            DagpengerOpplysning.GrunnlagetForVernepliktErHøyereEnnDagpengegrunnlaget(behandlingsresultatData),
            DagpengerOpplysning.GrunnlagetForVernepliktErHøyereEnnDagpengegrunnlaget(behandlingsresultatData),
        ).also {
            DagpengerOpplysning.AntallStønadsuker.fra(it)
        }

        shouldThrow<BehandlingsresultatData.BehandlingResultatOpplysningIkkeFunnet> {
            DagpengerOpplysning.OppfyllerKravetTilPermitteringFiskeindustri(behandlingsresultatData)
        }

        shouldThrow<BehandlingsresultatData.BehandlingResultatOpplysningIkkeFunnet> {
            DagpengerOpplysning.LovfestetFritaksperiodePermittering(behandlingsresultatData)
        }

        shouldThrow<BehandlingsresultatData.BehandlingResultatOpplysningIkkeFunnet> {
            DagpengerOpplysning.AntallPermitteringsukerFisk(behandlingsresultatData)
        }

        shouldThrow<BehandlingsresultatData.BehandlingResultatOpplysningIkkeFunnet> {
            DagpengerOpplysning.OppfyllerKravetTilPermittering(behandlingsresultatData)
        }
    }

    @Test
    fun `Opplysning endring i barnetillegg sats`() {
        requireNotNull(
            DagpengerOpplysning.EndretSatsForBarnetillegg.fra(
                BehandlingsresultatData("/json/endring/barnetillegg_sats_ny.json".readFile()),
            ),
        ).verdi shouldBe 37

        DagpengerOpplysning.EndretSatsForBarnetillegg.fra(
            BehandlingsresultatData("/json/endring/barnetillegg_sats_arvet.json".readFile()),
        ) shouldBe null
    }

    @Test
    fun `Opplysninger ved permittering`() {
        val behandlingsresultatLangDagpengeperiode =
            BehandlingsresultatData("/json/innvilgelse/innvilgelse_permittering.json".readFile())
        DagpengerOpplysning.OppfyllerKravetTilPermittering(behandlingsresultatLangDagpengeperiode).verdi shouldBe true
        DagpengerOpplysning.LovfestetFritaksperiodePermittering(behandlingsresultatLangDagpengeperiode).verdi shouldBe 26
        DagpengerOpplysning.LangDagpengeperiode(behandlingsresultatLangDagpengeperiode).verdi shouldBe 104
        DagpengerOpplysning.TerskelFor12Måneder(behandlingsresultatLangDagpengeperiode).verdi shouldBe 273098

        setOf(
            DagpengerOpplysning.LangDagpengeperiode(behandlingsresultatLangDagpengeperiode),
            DagpengerOpplysning.AntallStønadsuker(104),
        ).also {
            DagpengerOpplysning.MinstEllerUnder2GInntekt.fra(opplysninger = it)!!.verdi shouldBe "minst"
        }
    }

    @Test
    fun `Lang dagpengeperiode skal vise minst 2G inntekt`() {
        val behandlingsresultatKortDagpengeperiode =
            BehandlingsresultatData("/json/innvilgelse/innvilgelse_ordinaer.json".readFile())
        setOf(
            DagpengerOpplysning.LangDagpengeperiode(behandlingsresultatKortDagpengeperiode),
            DagpengerOpplysning.AntallStønadsuker(104),
        ).also {
            DagpengerOpplysning.MinstEllerUnder2GInntekt.fra(opplysninger = it)!!.verdi shouldBe "minst"
        }
    }

    @Test
    fun `Kort dagpengeperiode skal vise under 2G inntekt`() {
        val behandlingsresultatKortDagpengeperiode =
            BehandlingsresultatData("/json/innvilgelse/innvilgelse_kort_dagpengeperiode.json".readFile())
        setOf(
            DagpengerOpplysning.KortDagpengeperiode(behandlingsresultatKortDagpengeperiode),
            DagpengerOpplysning.AntallStønadsuker(52),
        ).also {
            DagpengerOpplysning.MinstEllerUnder2GInntekt.fra(opplysninger = it)!!.verdi shouldBe "under"
        }
    }

    @Test
    @Disabled("Trenger ny testdata med fisk")
    fun `Opplysninger ved permittering fisk`() {
        val behandlingsresultatData =
            BehandlingsresultatData("/json/innvilgelse/innvilgelse_permittering.json".readFile())
        DagpengerOpplysning.OppfyllerKravetTilPermitteringFiskeindustri(behandlingsresultatData) shouldBe
            true
        DagpengerOpplysning
            .AntallPermitteringsukerFisk(behandlingsresultatData)
            .verdi shouldBe
            26
    }

    @Test
    fun `AntallStønadsuker blir satt basert på andre opplysninger`() {
        DagpengerOpplysning.AntallStønadsuker.fra(
            setOf<DagpengerOpplysning<*, *>>(
                DagpengerOpplysning.GrunnlagetForVernepliktErHøyereEnnDagpengegrunnlaget(
                    true,
                    listOf(Periode(true, Opprinnelse.NY)),
                ),
                DagpengerOpplysning.PeriodeSomGisVedVerneplikt(26, listOf(Periode(26, Opprinnelse.NY))),
                DagpengerOpplysning.AntallStønadsukerSomGisVedOrdinæreDagpenger(
                    104,
                    listOf(Periode(104, Opprinnelse.NY)),
                ),
            ),
        ) shouldBe DagpengerOpplysning.AntallStønadsuker(26)

        DagpengerOpplysning.AntallStønadsuker.fra(
            setOf<DagpengerOpplysning<*, *>>(
                DagpengerOpplysning.PeriodeSomGisVedVerneplikt(26, listOf(Periode(26, Opprinnelse.NY))),
                DagpengerOpplysning.AntallStønadsukerSomGisVedOrdinæreDagpenger(
                    104,
                    listOf(Periode(104, Opprinnelse.NY)),
                ),
            ),
        ) shouldBe DagpengerOpplysning.AntallStønadsuker(104)
    }

    @Test
    fun `AntallStønadsuker kan være null`() {
        DagpengerOpplysning.AntallStønadsuker.fra(
            setOf<DagpengerOpplysning<*, *>>(
                DagpengerOpplysning.GrunnlagetForVernepliktErHøyereEnnDagpengegrunnlaget(
                    true,
                    listOf(Periode(true, Opprinnelse.NY)),
                ),
                DagpengerOpplysning.AntallStønadsukerSomGisVedOrdinæreDagpenger(
                    104,
                    listOf(Periode(104, Opprinnelse.NY)),
                ),
            ),
        ) shouldBe null

        DagpengerOpplysning.AntallStønadsuker.fra(
            setOf<DagpengerOpplysning<*, *>>(
                DagpengerOpplysning.PeriodeSomGisVedVerneplikt(26, listOf(Periode(26, Opprinnelse.NY))),
            ),
        ) shouldBe null
    }

    @Test
    fun `Siste dag med rett kan være null`() {
        val behandlingsresultatData =
            BehandlingsresultatData("/json/innvilgelse/innvilgelse_ordinaer.json".readFile())
        DagpengerOpplysning.SisteDagMedRett.fra(behandlingsresultatData) shouldBe null
    }

    @Test
    fun `Siste dag med rett blir satt på bakgrunn av rettighetsperiode`() {
        val behandlingsresultatData =
            BehandlingsresultatData("/json/innvilgelse/innvilgelse_ordinaer_til_og_med_dato.json".readFile())
        DagpengerOpplysning.SisteDagMedRett.fra(behandlingsresultatData).also {
            requireNotNull(it) { "Forventet ikke null" }
            it.verdi shouldBe LocalDate.of(2025, 9, 9)
        }
    }

    @Test
    fun `GrunnlagErReberegnet kan være null`() {
        val behandlingsresultatData =
            BehandlingsresultatData(
                // language=json
                """
                {
                  "behandlingId": "0194b207-d65a-7aa4-9fb1-b22189a404d8",
                  "førteTil": "Avslag",
                  "rettighetsperioder": [
                    {
                      "fraOgMed": "2025-06-15",
                      "harRett": false,
                      "opprinnelse": "Ny"
                    }
                  ],
                  "opplysninger": []
                }
                """.trimIndent(),
            )
        DagpengerOpplysning.GrunnlagErReberegnet.fra(behandlingsresultatData) shouldBe null
    }

    @Test
    fun `GrunnlagErReberegnet blir satt på bakgrunn av opprinnelse Ny`() {
        val behandlingsresultatData =
            BehandlingsresultatData("/json/gjenopptak/gjenopptak_innvilgelse_reberegning_og_forbruk.json".readFile())
        DagpengerOpplysning.GrunnlagErReberegnet.fra(behandlingsresultatData).also {
            requireNotNull(it) { "Forventet ikke null" }
            it.verdi shouldBe true
        }
    }

    @Test
    fun `Skal kunne lage alle type opplysninger med verdi`() {
        val behandlingsresultatData = BehandlingsresultatData("/json/avslag/avslag_resultat.json".readFile())

        DagpengerOpplysning
            .KravTilProsentvisTapAvArbeidstid(behandlingsresultatData)
            .verdi shouldBe
            50.0
        DagpengerOpplysning
            .InntektskravSiste12Måneder(behandlingsresultatData)
            .verdi shouldBe
            186042
        DagpengerOpplysning
            .InntektskravSiste36Måneder(behandlingsresultatData)
            .verdi shouldBe
            372084
        DagpengerOpplysning
            .ArbeidsinntektSiste12Måneder(behandlingsresultatData)
            .verdi shouldBe
            0
        DagpengerOpplysning
            .ArbeidsinntektSiste36Måneder(behandlingsresultatData)
            .verdi shouldBe
            55550
        DagpengerOpplysning
            .AntallGSomGisSomGrunnlagVedVerneplikt(behandlingsresultatData)
            .verdi shouldBe
            3
        DagpengerOpplysning
            .BruktBeregningsregelGrunnlag(behandlingsresultatData)
            .verdi shouldBe
            "Gjennomsnittlig arbeidsinntekt siste 36 måneder"
        DagpengerOpplysning
            .HarBruktBeregningsregelArbeidstidSiste6Måneder(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning
            .HarBruktBeregningsregelArbeidstidSiste12Måneder(behandlingsresultatData)
            .verdi shouldBe
            false
        DagpengerOpplysning
            .HarBruktBeregningsregelArbeidstidSiste36Måneder(behandlingsresultatData)
            .verdi shouldBe
            false
        DagpengerOpplysning
            .UtbetaltArbeidsinntektPeriode1(behandlingsresultatData)
            .verdi shouldBe
            0
        DagpengerOpplysning
            .UtbetaltArbeidsinntektPeriode2(behandlingsresultatData)
            .verdi shouldBe
            5555
        DagpengerOpplysning
            .UtbetaltArbeidsinntektPeriode3(behandlingsresultatData)
            .verdi shouldBe
            49995
        DagpengerOpplysning
            .AntallStønadsukerSomGisVedOrdinæreDagpenger(behandlingsresultatData)
            .verdi shouldBe
            0
        DagpengerOpplysning
            .AndelAvDagsatsMedBarnetilleggSomOverstigerMaksAndelAvDagpengegrunnlaget(
                behandlingsresultatData,
            ).verdi shouldBe 0
        DagpengerOpplysning
            .AntallBarnSomGirRettTilBarnetillegg(behandlingsresultatData)
            .verdi shouldBe
            1
        DagpengerOpplysning
            .BarnetilleggIKroner(behandlingsresultatData)
            .verdi shouldBe
            37
        DagpengerOpplysning
            .FørsteMånedAvOpptjeningsperiode(behandlingsresultatData)
            .also {
                it.verdi shouldBe LocalDate.of(2022, 1, 1)
                it.deriverteOpplysninger shouldBe
                    setOf(
                        DagpengerOpplysning.FørsteMånedAvOpptjeningsperiode.FørsteMånedOgÅrForInntektsperiode1(
                            YearMonth.of(
                                2024,
                                1,
                            ),
                        ),
                        DagpengerOpplysning.FørsteMånedAvOpptjeningsperiode.FørsteMånedOgÅrForInntektsperiode2(
                            YearMonth.of(
                                2023,
                                1,
                            ),
                        ),
                        DagpengerOpplysning.FørsteMånedAvOpptjeningsperiode.FørsteMånedOgÅrForInntektsperiode3(
                            YearMonth.of(
                                2022,
                                1,
                            ),
                        ),
                    )
            }
        DagpengerOpplysning
            .SisteMånedAvOpptjeningsperiode(behandlingsresultatData)
            .also {
                it.verdi shouldBe LocalDate.of(2024, 12, 31)
                it.deriverteOpplysninger shouldBe
                    setOf(
                        DagpengerOpplysning.SisteMånedAvOpptjeningsperiode.SisteMånedOgÅrForInntektsperiode1(
                            YearMonth.of(
                                2024,
                                12,
                            ),
                        ),
                        DagpengerOpplysning.SisteMånedAvOpptjeningsperiode.SisteMånedOgÅrForInntektsperiode2(
                            YearMonth.of(
                                2023,
                                12,
                            ),
                        ),
                        DagpengerOpplysning.SisteMånedAvOpptjeningsperiode.SisteMånedOgÅrForInntektsperiode3(
                            YearMonth.of(
                                2022,
                                12,
                            ),
                        ),
                    )
            }
        DagpengerOpplysning
            .GrunnlagetForVernepliktErHøyereEnnDagpengegrunnlaget(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning
            .SeksGangerGrunnbeløp(behandlingsresultatData)
            .verdi shouldBe
            744168
        DagpengerOpplysning.Aldersgrense(behandlingsresultatData).verdi shouldBe
            67
        DagpengerOpplysning.Grunnlag(behandlingsresultatData).verdi shouldBe
            372084
        DagpengerOpplysning
            .DagsatsMedBarnetilleggEtterSamordningOg90ProsentRegel(behandlingsresultatData)
            .verdi shouldBe
            930
        DagpengerOpplysning.Virkningsdato(behandlingsresultatData).verdi shouldBe LocalDate.of(2025, 1, 29)
        DagpengerOpplysning
            .FastsattVanligArbeidstidPerUke(behandlingsresultatData)
            .verdi shouldBe
            37.5
        DagpengerOpplysning
            .FastsattNyArbeidstidPerUke(behandlingsresultatData)
            .verdi shouldBe
            0
        DagpengerOpplysning.HarSamordnet(behandlingsresultatData).verdi shouldBe
            false
        DagpengerOpplysning
            .SykepengerDagsats(behandlingsresultatData)
            .verdi shouldBe
            0
        DagpengerOpplysning
            .PleiepengerDagsats(behandlingsresultatData)
            .verdi shouldBe
            0
        DagpengerOpplysning
            .OmsorgspengerDagsats(behandlingsresultatData)
            .verdi shouldBe
            0
        DagpengerOpplysning
            .OpplæringspengerDagsats(behandlingsresultatData)
            .verdi shouldBe
            0
        DagpengerOpplysning.UføreDagsats(behandlingsresultatData).verdi shouldBe 0
        DagpengerOpplysning
            .ForeldrepengerDagsats(behandlingsresultatData)
            .verdi shouldBe
            0
        DagpengerOpplysning
            .SvangerskapspengerDagsats(behandlingsresultatData)
            .verdi shouldBe
            0
        DagpengerOpplysning
            .OppfyllerKravTilMinsteinntekt(behandlingsresultatData)
            .verdi shouldBe
            false
        DagpengerOpplysning
            .PeriodeSomGisVedVerneplikt(behandlingsresultatData)
            .verdi shouldBe
            26
        DagpengerOpplysning.Egenandel(behandlingsresultatData).verdi shouldBe 2790
        DagpengerOpplysning
            .KravTilArbeidssøker(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning
            .OppfyllerKravTilMobilitet(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning
            .OppfyllerKravTilArbeidsfør(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning
            .OppfyllerKravTilArbeidssøker(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning
            .OppfyllerKravetTilEthvertArbeid(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning
            .OppyllerKravTilRegistrertArbeidssøker(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning
            .OppfyllerKravetTilIkkeUtestengt(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning
            .OppfyllerKravetTilOpphold(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning
            .IkkeFulleYtelser(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning
            .KravTilTapAvArbeidsinntektOgArbeidstid(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning
            .OppfyllerVilkåretOmTapAvArbeidstid(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning
            .KravTilTapAvArbeidsinntekt(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning
            .IkkeStreikEllerLockout(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning.KravTilAlder(behandlingsresultatData).verdi shouldBe
            true
        DagpengerOpplysning
            .KravTilUtdanning(behandlingsresultatData)
            .verdi shouldBe
            true
        DagpengerOpplysning
            .OppfyllerMedlemskap(behandlingsresultatData)
            .verdi shouldBe
            true
    }
}
