package no.nav.dagpenger.vedtaksmelding.model.dagpenger

import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.DagpengerOpplysning.AndelAvDagsatsMedBarnetilleggSomOverstigerMaksAndelAvDagpengegrunnlaget
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.DagpengerOpplysning.FørsteMånedAvOpptjeningsperiode.FørsteMånedOgÅrForInntektsperiode1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.DagpengerOpplysning.FørsteMånedAvOpptjeningsperiode.FørsteMånedOgÅrForInntektsperiode2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.DagpengerOpplysning.FørsteMånedAvOpptjeningsperiode.FørsteMånedOgÅrForInntektsperiode3
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.DagpengerOpplysning.SisteMånedAvOpptjeningsperiode.SisteMånedOgÅrForInntektsperiode1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.DagpengerOpplysning.SisteMånedAvOpptjeningsperiode.SisteMånedOgÅrForInntektsperiode2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.DagpengerOpplysning.SisteMånedAvOpptjeningsperiode.SisteMånedOgÅrForInntektsperiode3
import no.nav.dagpenger.vedtaksmelding.util.readFile
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test
import java.util.UUID

class VedtakMapperTest {
    @Test
    fun `Skal kunne hente opplysninger for permittering`() {
        val vedtak = VedtakMapper("/json/innvilgelse/innvilgelse_permittering.json".readFile()).vedtak()
        vedtak.behandlingId shouldBe UUID.fromString("01a0ec86-754b-752e-a1c9-9a3631014177")
        vedtak.utfall shouldBe Vedtak.Utfall.INNVILGET
        vedtak.also {
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravetTilPermittering>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.LovfestetFritaksperiodePermittering>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.LangDagpengeperiode>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.MinstEllerUnder2GInntekt>() shouldNotBe null
        }
    }

    @Test
    fun `Skal kunne hente opplysninger om kort dagpengperiode`() {
        val vedtak = VedtakMapper("/json/innvilgelse/innvilgelse_kort_dagpengeperiode.json".readFile()).vedtak()
        vedtak.behandlingId shouldBe UUID.fromString("01a1813d-127b-71d5-84a5-4727701648a2")
        vedtak.utfall shouldBe Vedtak.Utfall.INNVILGET
        vedtak.also {
            it.hentOpplysning<DagpengerOpplysning.AntallStønadsuker>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.KortDagpengeperiode>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.MinstEllerUnder2GInntekt>() shouldNotBe null
        }
    }

    @Test
    @Disabled("Må ha testdata")
    fun `Skal kunne hente opplysninger for permittering i fiskeindustri`() {
        val vedtak = VedtakMapper("/json/innvilgelse/innvilgelse_permittering.json".readFile()).vedtak()
        vedtak.behandlingId shouldBe UUID.fromString("0198c683-0770-734f-8ae2-34dfa8a714e5")
        vedtak.utfall shouldBe Vedtak.Utfall.INNVILGET
        vedtak.also {
            it.hentOpplysning<DagpengerOpplysning.AntallPermitteringsukerFisk>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravetTilPermitteringFiskeindustri>() shouldNotBe null
        }
    }

    @Test
    fun `Skal kunne lage alle type ordinære opplysninger, behandlingId og utfall for innvigelse ordinær`() {
        val vedtak = VedtakMapper("/json/innvilgelse/innvilgelse_ordinaer_til_og_med_dato.json".readFile()).vedtak()
        vedtak.behandlingId shouldBe UUID.fromString("0198eba3-b1c3-7d50-a7ee-f0f8cd1cbf6b")
        vedtak.utfall shouldBe Vedtak.Utfall.INNVILGET
        vedtak.also {
            it.hentOpplysning<DagpengerOpplysning.KravTilProsentvisTapAvArbeidstid>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.InntektskravSiste12Måneder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.InntektskravSiste36Måneder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.TerskelFor12Måneder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.ArbeidsinntektSiste12Måneder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.ArbeidsinntektSiste36Måneder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.AntallGSomGisSomGrunnlagVedVerneplikt>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.BruktBeregningsregelGrunnlag>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.HarBruktBeregningsregelArbeidstidSiste6Måneder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.HarBruktBeregningsregelArbeidstidSiste12Måneder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.HarBruktBeregningsregelArbeidstidSiste36Måneder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.UtbetaltArbeidsinntektPeriode1>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.UtbetaltArbeidsinntektPeriode2>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.UtbetaltArbeidsinntektPeriode3>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.AntallStønadsukerSomGisVedOrdinæreDagpenger>() shouldNotBe null
            it.hentOpplysning<AndelAvDagsatsMedBarnetilleggSomOverstigerMaksAndelAvDagpengegrunnlaget>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.AntallBarnSomGirRettTilBarnetillegg>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.BarnetilleggIKroner>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.FørsteMånedAvOpptjeningsperiode>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.SisteMånedAvOpptjeningsperiode>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.SeksGangerGrunnbeløp>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.Aldersgrense>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.Grunnlag>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.DagsatsMedBarnetilleggEtterSamordningOg90ProsentRegel>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.Virkningsdato>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.FastsattVanligArbeidstidPerUke>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.FastsattNyArbeidstidPerUke>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.HarSamordnet>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.SykepengerDagsats>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.PleiepengerDagsats>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OmsorgspengerDagsats>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OpplæringspengerDagsats>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.UføreDagsats>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.ForeldrepengerDagsats>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.SvangerskapspengerDagsats>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravTilMinsteinntekt>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.PeriodeSomGisVedVerneplikt>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.Egenandel>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.KravTilArbeidssøker>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravTilMobilitet>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravTilArbeidsfør>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravTilArbeidssøker>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravetTilEthvertArbeid>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppyllerKravTilRegistrertArbeidssøker>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravetTilIkkeUtestengt>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravetTilOpphold>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.IkkeFulleYtelser>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.KravTilTapAvArbeidsinntektOgArbeidstid>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerVilkåretOmTapAvArbeidstid>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.KravTilTapAvArbeidsinntekt>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.IkkeStreikEllerLockout>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.KravTilAlder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.KravTilUtdanning>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerMedlemskap>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.AntallStønadsuker>() shouldNotBe null

            // Deriverte opplysninger
            it.hentOpplysning<FørsteMånedOgÅrForInntektsperiode1>() shouldNotBe null
            it.hentOpplysning<FørsteMånedOgÅrForInntektsperiode2>() shouldNotBe null
            it.hentOpplysning<FørsteMånedOgÅrForInntektsperiode3>() shouldNotBe null

            it.hentOpplysning<SisteMånedOgÅrForInntektsperiode1>() shouldNotBe null
            it.hentOpplysning<SisteMånedOgÅrForInntektsperiode2>() shouldNotBe null
            it.hentOpplysning<SisteMånedOgÅrForInntektsperiode3>() shouldNotBe null

            // nullable opplysninger
            it.hentOpplysning<DagpengerOpplysning.GrunnlagetForVernepliktErHøyereEnnDagpengegrunnlaget>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.SisteDagMedRett>() shouldNotBe null
        }
    }

    @Test
    fun `Skal kunne lage alle type opplysninger, behandlingId og utfall for innvigelse av gjenopptak ordinær`() {
        val vedtak = VedtakMapper("/json/gjenopptak/gjenopptak_innvilgelse_ikke_reberegning_ikke_forbruk.json".readFile()).vedtak()
        vedtak.behandlingId shouldBe UUID.fromString("019cb369-13ae-70d4-a61f-07d53216c198")
        vedtak.utfall shouldBe Vedtak.Utfall.GJENOPPTAK
        vedtak.also {
            it.hentOpplysning<DagpengerOpplysning.KravTilProsentvisTapAvArbeidstid>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.InntektskravSiste12Måneder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.InntektskravSiste36Måneder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.ArbeidsinntektSiste12Måneder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.ArbeidsinntektSiste36Måneder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.BruktBeregningsregelGrunnlag>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.HarBruktBeregningsregelArbeidstidSiste6Måneder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.HarBruktBeregningsregelArbeidstidSiste12Måneder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.HarBruktBeregningsregelArbeidstidSiste36Måneder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.UtbetaltArbeidsinntektPeriode1>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.UtbetaltArbeidsinntektPeriode2>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.UtbetaltArbeidsinntektPeriode3>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.AntallStønadsukerSomGisVedOrdinæreDagpenger>() shouldNotBe null
            it.hentOpplysning<AndelAvDagsatsMedBarnetilleggSomOverstigerMaksAndelAvDagpengegrunnlaget>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.AntallBarnSomGirRettTilBarnetillegg>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.BarnetilleggIKroner>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.FørsteMånedAvOpptjeningsperiode>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.SisteMånedAvOpptjeningsperiode>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.SeksGangerGrunnbeløp>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.Aldersgrense>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.Grunnlag>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.DagsatsMedBarnetilleggEtterSamordningOg90ProsentRegel>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.Virkningsdato>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.FastsattVanligArbeidstidPerUke>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.FastsattNyArbeidstidPerUke>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.HarSamordnet>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.SykepengerDagsats>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.PleiepengerDagsats>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OmsorgspengerDagsats>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OpplæringspengerDagsats>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.ForeldrepengerDagsats>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.SvangerskapspengerDagsats>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravTilMinsteinntekt>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.Egenandel>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.KravTilArbeidssøker>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravTilMobilitet>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravTilArbeidsfør>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravTilArbeidssøker>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravetTilEthvertArbeid>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppyllerKravTilRegistrertArbeidssøker>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravetTilIkkeUtestengt>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerKravetTilOpphold>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.IkkeFulleYtelser>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.KravTilTapAvArbeidsinntektOgArbeidstid>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerVilkåretOmTapAvArbeidstid>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.KravTilTapAvArbeidsinntekt>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.IkkeStreikEllerLockout>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.KravTilAlder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.KravTilUtdanning>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerMedlemskap>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.AntallStønadsuker>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.KravetTilAntallUkerFørGjenopptak>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.KravetTilAntallUkerArbeidForReberegningAvGrunnlag>() shouldNotBe null

            // Deriverte opplysninger
            it.hentOpplysning<FørsteMånedOgÅrForInntektsperiode1>() shouldNotBe null
            it.hentOpplysning<FørsteMånedOgÅrForInntektsperiode2>() shouldNotBe null
            it.hentOpplysning<FørsteMånedOgÅrForInntektsperiode3>() shouldNotBe null

            it.hentOpplysning<SisteMånedOgÅrForInntektsperiode1>() shouldNotBe null
            it.hentOpplysning<SisteMånedOgÅrForInntektsperiode2>() shouldNotBe null
            it.hentOpplysning<SisteMånedOgÅrForInntektsperiode3>() shouldNotBe null

            // nullable opplysninger
            it.hentOpplysning<DagpengerOpplysning.GrunnlagetForVernepliktErHøyereEnnDagpengegrunnlaget>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.GrunnlagErReberegnet>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.EndretSatsForBarnetillegg>() shouldNotBe null
        }
    }

    @Test
    fun `Skal kunne lage opplysninger til bruk ved automatisk stans`() {
        val vedtak = VedtakMapper("/json/stans/stans_ikke_opprettholdt_meldeplikt.json".readFile()).vedtak()
        vedtak.behandlingId shouldBe UUID.fromString("019db00a-8079-7594-ac86-e1bf0cdf5fe5")
        vedtak.utfall shouldBe Vedtak.Utfall.STANS
        vedtak.also {
            it.hentOpplysning<DagpengerOpplysning.KravTilProsentvisTapAvArbeidstid>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerVilkåretOmTapAvArbeidstid>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.FastsattVanligArbeidstidPerUke>() shouldNotBe null
        }
    }

    @Test
    fun `Skal kunne lage opplysninger til bruk ved stans`() {
        val vedtak = VedtakMapper("/json/stans/stans_ikke_gitt_alle_nodvendige_opplysninger.json".readFile()).vedtak()
        vedtak.behandlingId shouldBe UUID.fromString("01a1a717-e3b8-7678-94fa-1cd9350e5a33")
        vedtak.utfall shouldBe Vedtak.Utfall.STANS
        vedtak.also {
            it.hentOpplysning<DagpengerOpplysning.OppfyllerVilkåretOmTapAvArbeidstid>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppyllerKravTilRegistrertArbeidssøker>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.OppfyllerMeldeplikt>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.KravTilAlder>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.HarGittFullstendigeOgRiktigeOpplysninger>() shouldNotBe null
            it.hentOpplysning<DagpengerOpplysning.HarGittAlleNødvendigeOpplysninger>() shouldNotBe null
        }
    }
}
