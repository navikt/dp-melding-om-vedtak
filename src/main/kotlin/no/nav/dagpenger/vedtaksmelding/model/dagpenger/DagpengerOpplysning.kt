package no.nav.dagpenger.vedtaksmelding.model.dagpenger

import io.github.oshai.kotlinlogging.KotlinLogging
import no.nav.dagpenger.vedtaksmelding.model.Enhet
import no.nav.dagpenger.vedtaksmelding.model.Opplysning
import java.time.LocalDate
import java.time.YearMonth
import java.util.UUID

interface DeriverbarOpplysning {
    val deriverteOpplysninger: Set<DagpengerOpplysning<*, *>>
}

sealed class DagpengerOpplysning<E : Enhet, V : Any>(
    open val verdi: V,
) : Opplysning {
    companion object {
        val logger = KotlinLogging.logger {}
    }

    protected abstract val enhet: E

    override fun formatertVerdi(): String = enhet.formatertVerdi(verdi)

    sealed class Periodisert<E : Enhet, V : Any>(
        verdi: V,
        val perioder: List<Periode<V>>,
    ) : DagpengerOpplysning<E, V>(verdi) {
        init {
            require(perioder.isNotEmpty()) { "Periodisert opplysning må ha minst én periode" }
        }
    }

    class KravTilProsentvisTapAvArbeidstid(
        override val verdi: Double,
        perioder: List<Periode<Double>>,
    ) : Periodisert<Enhet.ENHETSLØS, Double>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9435-72a8-b1ce-9575cbc2a762")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.krav-til-prosentvis-tap-av-arbeidstid"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.flyttall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderFlyttall(opplysningTypeId),
        )
    }

    class InntektskravSiste12Måneder(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9413-77ce-92ec-d29700f04248")
        }

        override val opplysningTekstId: String = "opplysning.inntektskrav-for-siste-12-mnd"
        override val enhet: Enhet.KRONER = Enhet.KRONER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class InntektskravSiste36Måneder(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9413-77ce-92ec-d29700f04249")
        }

        override val opplysningTekstId: String = "opplysning.inntektskrav-for-siste-36-mnd"
        override val enhet: Enhet.KRONER = Enhet.KRONER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class ArbeidsinntektSiste12Måneder(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9413-77ce-92ec-d29700f04241")
        }

        override val enhet: Enhet.KRONER = Enhet.KRONER
        override val opplysningTekstId: String = "opplysning.arbeidsinntekt-siste-12-mnd"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class TerskelFor12Måneder(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-943d-77a7-969c-147999f1544c")
        }

        override val enhet: Enhet.KRONER = Enhet.KRONER
        override val opplysningTekstId: String = "opplysning.terskel-for-12-mnd"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class ArbeidsinntektSiste36Måneder private constructor(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9413-77ce-92ec-d29700f04242")
        }

        override val enhet: Enhet.KRONER = Enhet.KRONER
        override val opplysningTekstId: String = "opplysning.arbeidsinntekt-siste-36-mnd"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class AntallGSomGisSomGrunnlagVedVerneplikt(
        override val verdi: Double,
        perioder: List<Periode<Double>>,
    ) : Periodisert<Enhet.ENHETSLØS, Double>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9421-766c-9dc6-41fe6c9a1dff")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.antall-g-som-gis-som-grunnlag-ved-verneplikt"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.flyttall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderFlyttall(opplysningTypeId),
        )
    }

    class BruktBeregningsregelGrunnlag(
        override val verdi: String,
        perioder: List<Periode<String>>,
    ) : Periodisert<Enhet.ENHETSLØS, String>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9410-7481-b263-4606fdd10cba")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.brukt-beregningsregel-grunnlag"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.tekst(opplysningTypeId),
            perioder = behandlingsresultatData.perioderTekst(opplysningTypeId),
        )

        override fun formatertVerdi(): String = this.verdi.lowercase()
    }

    class HarBruktBeregningsregelArbeidstidSiste6Måneder(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9435-72a8-b1ce-9575cbc2a764")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.har-brukt-beregningsregel-arbeidstid-siste-6-mnd"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class HarBruktBeregningsregelArbeidstidSiste12Måneder(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9435-72a8-b1ce-9575cbc2a765")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.har-brukt-beregningsregel-arbeidstid-siste-12-mnd"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class HarBruktBeregningsregelArbeidstidSiste36Måneder(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9435-72a8-b1ce-9575cbc2a766")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.har-brukt-beregningsregel-arbeidstid-siste-36-mnd"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class UtbetaltArbeidsinntektPeriode1(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9410-7481-b263-4606fdd10cad")
        }

        override val enhet: Enhet.KRONER = Enhet.KRONER
        override val opplysningTekstId: String = "opplysning.utbetalt-arbeidsinntekt-periode-1"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class UtbetaltArbeidsinntektPeriode2(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9410-7481-b263-4606fdd10cae")
        }

        override val enhet: Enhet.KRONER = Enhet.KRONER
        override val opplysningTekstId: String = "opplysning.utbetalt-arbeidsinntekt-periode-2"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class UtbetaltArbeidsinntektPeriode3(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9410-7481-b263-4606fdd10caf")
        }

        override val enhet: Enhet.KRONER = Enhet.KRONER
        override val opplysningTekstId: String = "opplysning.utbetalt-arbeidsinntekt-periode-3"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class AntallStønadsukerSomGisVedOrdinæreDagpenger(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.UKER, Int>(verdi, perioder) {
        companion object {
            // TODO: Denne er ikke lenger riktig. Skal den erstattes med en annen opplysning?
            val opplysningTypeId: UUID = UUID.fromString("0194881f-943d-77a7-969c-147999f15459")
        }

        override val enhet: Enhet.UKER = Enhet.UKER
        override val opplysningTekstId: String = "opplysning.antall-stonadsuker-som-gis-ved-ordinare-dagpenger"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class KravetTilAntallUkerFørGjenopptak(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.UKER, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("019a2ff0-1674-716f-91dd-a454cbff8b19")
        }

        override val enhet: Enhet.UKER = Enhet.UKER
        override val opplysningTekstId: String = "opplysning.kravet-til-antall-uker-foer-gjenopptak"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class KravetTilAntallUkerArbeidForReberegningAvGrunnlag(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.UKER, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("019cf5e9-6e7e-7988-9ae5-b91341d5cef0")
        }

        override val enhet: Enhet.UKER = Enhet.UKER
        override val opplysningTekstId: String = "opplysning.kravet-til-antall-uker-arbeid-for-reberegning-av-grunnlag"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class AndelAvDagsatsMedBarnetilleggSomOverstigerMaksAndelAvDagpengegrunnlaget(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9428-74d5-b160-f63a4c61a242")
        }

        override val enhet: Enhet.KRONER = Enhet.KRONER
        override val opplysningTekstId: String =
            "opplysning.andel-av-dagsats-med-barnetillegg-som-overstiger-maks-andel-av-dagpengegrunnlaget"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class AntallBarnSomGirRettTilBarnetillegg(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.BARN, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9428-74d5-b160-f63a4c61a23c")
        }

        override val enhet: Enhet.BARN = Enhet.BARN
        override val opplysningTekstId = "opplysning.antall-barn-som-gir-rett-til-barnetillegg"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class BarnetilleggIKroner(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9428-74d5-b160-f63a4c61a244")
        }

        override val opplysningTekstId = "opplysning.barnetillegg-i-kroner"
        override val enhet: Enhet.KRONER = Enhet.KRONER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class AntallUkerMedSanksjon(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.UKER, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("019e82fd-f97c-7395-be5c-7de504871871")
        }

        override val enhet: Enhet.UKER = Enhet.UKER
        override val opplysningTekstId = "opplysning.antall-uker-med-sanksjon"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class AntallUkerMedTidsbegrensetBortfall(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.UKER, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("019e8300-20f7-7cba-b8dc-7bebfd86dcf3")
        }

        override val enhet: Enhet.UKER = Enhet.UKER
        override val opplysningTekstId = "opplysning.antall-uker-med-tidsbegrenset-bortfall"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class AntallSanksjonsdagerSomGjenstår(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.DAGER, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("17ca728c-1994-438d-acbf-4098bc1c0dcd")
        }

        override val enhet: Enhet.DAGER = Enhet.DAGER
        override val opplysningTekstId: String = "opplysning.antall-sanksjonsdager-som-gjenstaar"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltallLast(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class AntallDagerMedTidsbegrensetBortfallSomGjenstår(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.DAGER, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("019df7d6-515b-79c5-9c80-6ee2bc4b951b")
        }

        override val enhet: Enhet.DAGER = Enhet.DAGER
        override val opplysningTekstId: String = "opplysning.antall-dager-tidsbegrenset-bortfall-som-gjenstaar"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltallLast(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class FørsteMånedAvOpptjeningsperiode(
        override val verdi: LocalDate,
        perioder: List<Periode<LocalDate>>,
    ) : Periodisert<Enhet.ENHETSLØS, LocalDate>(verdi, perioder),
        DeriverbarOpplysning {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9413-77ce-92ec-d29700f04247")
        }

        override val opplysningTekstId: String = "opplysning.første-måned-av-opptjeningsperiode"
        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.dato(opplysningTypeId),
            perioder = behandlingsresultatData.perioderDato(opplysningTypeId),
        )

        override val deriverteOpplysninger: Set<DagpengerOpplysning<Enhet.ENHETSLØS, YearMonth>> =
            setOf(
                FørsteMånedOgÅrForInntektsperiode1(YearMonth.from(verdi.plusYears(2))),
                FørsteMånedOgÅrForInntektsperiode2(YearMonth.from(verdi.plusYears(1))),
                FørsteMånedOgÅrForInntektsperiode3(YearMonth.from(verdi)),
            )

        class FørsteMånedOgÅrForInntektsperiode1(
            override val verdi: YearMonth,
        ) : DagpengerOpplysning<Enhet.ENHETSLØS, YearMonth>(verdi) {
            override val opplysningTekstId = "opplysning.forste-maaned-aar-for-inntektsperiode-1"
            override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        }

        class FørsteMånedOgÅrForInntektsperiode2(
            override val verdi: YearMonth,
        ) : DagpengerOpplysning<Enhet.ENHETSLØS, YearMonth>(verdi) {
            override val opplysningTekstId = "opplysning.forste-maaned-aar-for-inntektsperiode-2"
            override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        }

        class FørsteMånedOgÅrForInntektsperiode3(
            override val verdi: YearMonth,
        ) : DagpengerOpplysning<Enhet.ENHETSLØS, YearMonth>(verdi) {
            override val opplysningTekstId = "opplysning.forste-maaned-aar-for-inntektsperiode-3"
            override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        }
    }

    class SisteMånedAvOpptjeningsperiode(
        override val verdi: LocalDate,
        perioder: List<Periode<LocalDate>>,
    ) : Periodisert<Enhet.ENHETSLØS, LocalDate>(verdi, perioder),
        DeriverbarOpplysning {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9414-7823-8d29-0e25b7feb7d0")
        }

        override val opplysningTekstId: String = "opplysning.siste-avsluttende-kalendermaaned"
        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.dato(opplysningTypeId),
            perioder = behandlingsresultatData.perioderDato(opplysningTypeId),
        )

        override val deriverteOpplysninger: Set<DagpengerOpplysning<Enhet.ENHETSLØS, YearMonth>> =
            setOf(
                SisteMånedOgÅrForInntektsperiode1(YearMonth.from(verdi)),
                SisteMånedOgÅrForInntektsperiode2(YearMonth.from(verdi.minusYears(1))),
                SisteMånedOgÅrForInntektsperiode3(YearMonth.from(verdi.minusYears(2))),
            )

        class SisteMånedOgÅrForInntektsperiode1(
            override val verdi: YearMonth,
        ) : DagpengerOpplysning<Enhet.ENHETSLØS, YearMonth>(verdi) {
            override val opplysningTekstId = "opplysning.siste-maaned-aar-for-inntektsperiode-1"
            override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        }

        class SisteMånedOgÅrForInntektsperiode2(
            override val verdi: YearMonth,
        ) : DagpengerOpplysning<Enhet.ENHETSLØS, YearMonth>(verdi) {
            override val opplysningTekstId = "opplysning.siste-maaned-aar-for-inntektsperiode-2"
            override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        }

        class SisteMånedOgÅrForInntektsperiode3(
            override val verdi: YearMonth,
        ) : DagpengerOpplysning<Enhet.ENHETSLØS, YearMonth>(verdi) {
            override val opplysningTekstId = "opplysning.siste-maaned-aar-for-inntektsperiode-3"
            override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        }
    }

    class SeksGangerGrunnbeløp(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9410-7481-b263-4606fdd10ca8")
        }

        override val opplysningTekstId = "opplysning.6-ganger-grunnbelop"
        override val enhet = Enhet.KRONER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class Aldersgrense(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.ENHETSLØS, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-940b-76ff-acf5-ba7bcb367234")
        }

        override val opplysningTekstId: String = "opplysning.aldersgrense"
        override val enhet = Enhet.ENHETSLØS

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class Grunnlag(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9410-7481-b263-4606fdd10cbd")
        }

        override val opplysningTekstId = "opplysning.grunnlag"
        override val enhet = Enhet.KRONER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class DagsatsMedBarnetilleggEtterSamordningOg90ProsentRegel(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9428-74d5-b160-f63a4c61a24f")
        }

        override val opplysningTekstId = "opplysning.dagsats-med-barnetillegg-etter-samordning-og-90-prosent-regel"
        override val enhet = Enhet.KRONER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class FastsattVanligArbeidstidPerUke(
        override val verdi: Double,
        perioder: List<Periode<Double>>,
    ) : Periodisert<Enhet.TIMER, Double>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9435-72a8-b1ce-9575cbc2a76a")
        }

        override val opplysningTekstId = "opplysning.fastsatt-arbeidstid-per-uke-for-tap"
        override val enhet = Enhet.TIMER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.flyttall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderFlyttall(opplysningTypeId),
        )
    }

    class FastsattNyArbeidstidPerUke(
        override val verdi: Double,
        perioder: List<Periode<Double>>,
    ) : Periodisert<Enhet.TIMER, Double>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9435-72a8-b1ce-9575cbc2a76b")
        }

        override val opplysningTekstId = "opplysning.fastsatt-ny-arbeidstid-per-uke"
        override val enhet = Enhet.TIMER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.flyttall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderFlyttall(opplysningTypeId),
        )
    }

    class HarSamordnet(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9428-74d5-b160-f63a4c61a250")
        }

        override val opplysningTekstId = "opplysning.har-samordnet"
        override val enhet = Enhet.ENHETSLØS

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class SykepengerDagsats(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9433-70e9-a85b-c246150c45d4")
        }

        override val opplysningTekstId = "opplysning.sykepenger-dagsats"
        override val enhet = Enhet.KRONER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class PleiepengerDagsats(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9433-70e9-a85b-c246150c45d5")
        }

        override val opplysningTekstId = "opplysning.pleiepenger-dagsats"
        override val enhet = Enhet.KRONER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class OmsorgspengerDagsats(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9433-70e9-a85b-c246150c45d6")
        }

        override val opplysningTekstId = "opplysning.omsorgspenger-dagsats"
        override val enhet = Enhet.KRONER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class OpplæringspengerDagsats(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9433-70e9-a85b-c246150c45d7")
        }

        override val opplysningTekstId = "opplysning.opplaeringspenger-dagsats"
        override val enhet = Enhet.KRONER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class UføreDagsats(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9433-70e9-a85b-c246150c45d8")
        }

        override val opplysningTekstId = "opplysning.ufore-dagsats"
        override val enhet = Enhet.KRONER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class ForeldrepengerDagsats(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9433-70e9-a85b-c246150c45d9")
        }

        override val opplysningTekstId = "opplysning.foreldrepenger-dagsats"
        override val enhet = Enhet.KRONER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class SvangerskapspengerDagsats(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9433-70e9-a85b-c246150c45da")
        }

        override val opplysningTekstId = "opplysning.svangerskapspenger-dagsats"
        override val enhet = Enhet.KRONER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class LangDagpengeperiode(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.UKER, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-943d-77a7-969c-147999f1544b")
        }

        override val opplysningTekstId = "opplysning.lang-dagpengeperiode"
        override val enhet = Enhet.UKER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class KortDagpengeperiode(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.UKER, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-943d-77a7-969c-147999f1544a")
        }

        override val opplysningTekstId = "opplysning.kort-dagpengeperiode"
        override val enhet = Enhet.UKER

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class AntallStønadsuker(
        override val verdi: Int,
    ) : DagpengerOpplysning<Enhet.UKER, Int>(verdi) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-943d-77a7-969c-147999f15459")
        }

        override val enhet: Enhet.UKER = Enhet.UKER
        override val opplysningTekstId: String = "opplysning.antall-stonadsuker"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
        )
    }

    class AntallStønadsukerBasertPåMinsteinntekt(
        override val verdi: Int,
    ) : DagpengerOpplysning<Enhet.UKER, Int>(verdi) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("01a235df-a3f9-7d34-be3a-592f1e3d142c")
        }

        override val enhet: Enhet.UKER = Enhet.UKER
        override val opplysningTekstId: String = "opplysning.antall-stonadsuker-minsteinntekt"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
        )
    }

    class OppfyllerKravTilMinsteinntekt(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9413-77ce-92ec-d29700f0424c")
        }

        override val opplysningTekstId = "opplysning.oppfyller-krav-til-minsteinntekt"
        override val enhet = Enhet.ENHETSLØS

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class OppfyllerKravetTilVerneplikt(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("01948d43-e218-76f1-b29b-7e604241d98a")
        }

        override val opplysningTekstId = "opplysning.oppfyller-kravet-til-verneplikt"
        override val enhet = Enhet.ENHETSLØS

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class BrukerHarValgtVernepliktsregler(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("01a23604-6d0c-7a2d-8f35-9c1b7e4a52d1")
        }

        override val opplysningTekstId = "opplysning.bruker-har-valgt-vernepliktsregler"
        override val enhet = Enhet.ENHETSLØS

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class ErIlagtSanksjonsperiodeVedSelvforskyldtArbeidsløshet(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("019e82fc-04e7-7f8d-bd52-6a7041ebb15f")
        }

        override val opplysningTekstId = "opplysning.er-ilagt-sanksjonsperiode-ved-selvforskyldt-arbeidsloshet"
        override val enhet = Enhet.ENHETSLØS

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class ErIlagtTidsbegrensetBortfall(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("019df9b1-7052-72e9-9232-547f7cb6ba60")
        }

        override val opplysningTekstId = "opplysning.er-ilagt-tidsbegrenset-bortfall"
        override val enhet = Enhet.ENHETSLØS

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class ErIlagtNyPeriodeTidsbegrensetBortfall(
        override val verdi: Boolean,
    ) : DagpengerOpplysning<Enhet.ENHETSLØS, Boolean>(verdi) {
        override val opplysningTekstId = "opplysning.er-ilagt-ny-periode-tidsbegrenset-bortfall"
        override val enhet = Enhet.ENHETSLØS

        companion object {
            val opplysningTypeId: UUID = UUID.fromString("019df9b1-7052-72e9-9232-547f7cb6ba60")

            fun fra(behandlingsresultatData: BehandlingsresultatData): ErIlagtNyPeriodeTidsbegrensetBortfall? {
                val periodeNyFinnes = behandlingsresultatData.periodeMedOpprinnelseNyFinnes(opplysningTypeId) ?: false
                return if (periodeNyFinnes) {
                    behandlingsresultatData
                        .perioderBoolsk(opplysningTypeId)
                        .first {
                            it.opprinnelse == Opprinnelse.NY
                        }.let {
                            ErIlagtNyPeriodeTidsbegrensetBortfall(it.verdi)
                        }
                } else {
                    ErIlagtNyPeriodeTidsbegrensetBortfall(false)
                }
            }
        }
    }

    // TODO: Ikke i bruk. Kan slettes
    class PeriodeSomGisVedVerneplikt(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.UKER, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9421-766c-9dc6-41fe6c9a1e01")
        }

        override val enhet: Enhet.UKER = Enhet.UKER
        override val opplysningTekstId: String = "opplysning.periode-som-gis-ved-verneplikt"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class SkalPermitteringVurderes(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9444-7a73-a458-0af81c034d86")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.skal-permittering-vurderes"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class SkalPermitteringFiskeindustriVurderes(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9444-7a73-a458-0af81c034d88")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.skal-permittering-fisk-vurderes"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class LovfestetFritaksperiodePermittering(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.UKER, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0195042d-918e-7fae-8fb7-7f38eed42710")
        }

        override val enhet: Enhet.UKER = Enhet.UKER
        override val opplysningTekstId: String = "opplysning.antall-permitteringsuker"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class BeregningsperiodeForDagpengerUnderPermitteringHosSammeArbeidsgiver(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.MÅNEDER, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("01a25505-b989-7591-9fe2-785cf13b8c07")
        }

        override val enhet: Enhet.MÅNEDER = Enhet.MÅNEDER
        override val opplysningTekstId: String = "opplysning.beregningsperiode-for-dp-under-perm-hos-samme-arbeidsgiver"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    // Må være enhetsløs for å unngå formattering som uker
    class ArbeidsgiversLønnspliktPeriode1(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.ENHETSLØS, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("01a25505-b989-759e-9edb-831c742f7133")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.arbeidsgivers-lonnspliktperiode-1"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    // Denne baserer seg på om oppfyllerKravetTilPermitteringFiskeindustriId ("019522b0-c722-76d4-8d7f-78f556c51f72") er true i PJ.
    // nullable
    class AntallPermitteringsukerFisk(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.UKER, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0195235a-599b-7b27-97a8-bc6142066a87")
        }

        override val enhet: Enhet.UKER = Enhet.UKER
        override val opplysningTekstId: String = "opplysning.antall-permitteringsuker-fisk"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltall(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class Egenandel(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-943f-78d9-b874-00a4944c54ef")
        }

        override val enhet: Enhet.KRONER = Enhet.KRONER
        override val opplysningTekstId: String = "opplysning.egenandel"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.penger(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class EgenandelGjenstående(
        override val verdi: Number,
        perioder: List<Periode<Number>>,
    ) : Periodisert<Enhet.KRONER, Number>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("01997b70-a12c-7622-bff8-82a20687e640")
        }

        override val enhet: Enhet.KRONER = Enhet.KRONER
        override val opplysningTekstId: String = "opplysning.egenandel-gjenstaaende"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.pengerLast(opplysningTypeId),
            perioder = behandlingsresultatData.perioderPenger(opplysningTypeId),
        )
    }

    class AntallStønadsdagerSomGjenstår(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.DAGER, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("01992956-e349-76b1-8f68-c9d481df3a32")
        }

        override val enhet: Enhet.DAGER = Enhet.DAGER
        override val opplysningTekstId: String = "opplysning.antall-stonadsdager-som-gjenstaar"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltallLast(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class AntallDagerIEnUkePermittering(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.DAGER, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("01a02334-b6e7-7565-878c-2b1e1e99e286")
        }

        override val enhet: Enhet.DAGER = Enhet.DAGER
        override val opplysningTekstId: String = "opplysning.antall-dager-i-en-uke-permittering"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltallLast(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class AntallPermitteringsdagerSomGjenstår(
        override val verdi: Int,
        perioder: List<Periode<Int>>,
    ) : Periodisert<Enhet.DAGER, Int>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("01a01e28-0ad3-77e4-aaf5-e23392821cfb")
        }

        override val enhet: Enhet.DAGER = Enhet.DAGER
        override val opplysningTekstId: String = "opplysning.antall-permitteringsdager-som-gjenstaar"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.heltallLast(opplysningTypeId),
            perioder = behandlingsresultatData.perioderHeltall(opplysningTypeId),
        )
    }

    class KravTilArbeidssøker(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9442-707b-a6ee-e96c06877be2")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.krav-til-arbeidssoker"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class OppfyllerKravTilMobilitet(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9442-707b-a6ee-e96c06877bdb")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.oppfyller-krav-til-mobilitet"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class OppfyllerKravTilArbeidsfør(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9442-707b-a6ee-e96c06877bdd")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.oppfyller-krav-til-arbeidsfor"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class OppfyllerKravTilArbeidssøker(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9442-707b-a6ee-e96c06877bd8")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.oppfyller-krav-til-arbeidssoker"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class OppfyllerKravetTilEthvertArbeid(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9442-707b-a6ee-e96c06877bdf")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.oppfyller-kravet-til-ethvert-arbeid"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class OppyllerKravTilRegistrertArbeidssøker(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9442-707b-a6ee-e96c06877be1")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.oppfyller-krav-til-registrert-arbeidssoker"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class ØnskerÅVæreRegistrertSomArbeidssøker(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("019ffffa-05bf-7428-ba34-ef848dab0f39")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.onsker-a-vaere-registrert-som-arbeidssoker"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class OppfyllerMeldeplikt(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("019d870c-6847-71fa-89d2-81a53d19cfcf")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.oppfyller-meldeplikt"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class OppfyllerKravetTilIkkeUtestengt(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9447-7e36-a569-3e9f42bff9f7")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.oppfyller-kravet-til-ikke-utestengt"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class OppfyllerKravetTilOpphold(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9443-72b4-8b30-5f6cdb24d54b")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.oppfyller-kravet-til-opphold"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class IkkeFulleYtelser(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-943f-78d9-b874-00a4944c54f1")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.ikke-fulle-ytelser"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class KravTilTapAvArbeidsinntektOgArbeidstid(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9435-72a8-b1ce-9575cbc2a76f")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.krav-til-tap-av-arbeidsinntekt-og-arbeidstid"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class OppfyllerVilkåretOmTapAvArbeidstid(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9435-72a8-b1ce-9575cbc2a76e")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.oppfyller-vilkaaret-om-tap-av-arbeidstid"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class OppfyllerKraveneTilTreMeldeperioderUtenTilstrekkeligTapAvArbeidstid(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("019f45da-6f59-7155-bda1-e219a5f3dd89")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.oppfyller-krav-til-arbeid-under-terskel-tre-perioder"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class KravTilTapAvArbeidsinntekt(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9435-72a8-b1ce-9575cbc2a761")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.krav-til-tap-av-arbeidsinntekt"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class IkkeStreikEllerLockout(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-91df-746a-a8ac-4a6b2b30685f")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.ikke-streik-eller-lockout"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class KravTilAlder(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-940b-76ff-acf5-ba7bcb367237")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.krav-til-alder"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class KravTilUtdanning(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9445-734c-a7ee-045edf29b52d")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.krav-til-utdanning"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class OppfyllerMedlemskap(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9443-72b4-8b30-5f6cdb24d54d")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.oppfyller-medlemskap"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class GodkjentLokalArbeidssøker(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9442-707b-a6ee-e96c06877bda")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.godkjent-lokal-arbeidssoker"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class GodkjentKunDeltidssøker(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9441-7d1b-a06a-6727543a141f")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.godkjent-kun-deltidssoker"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class OppfyllerKravetTilPermittering(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194d111-db2f-7395-bcfb-959f245fd2a6")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.oppfyller-kravet-til-permittering"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class OppfyllerKravetTilPermitteringFiskeindustri(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("019522b0-c722-76d4-8d7f-78f556c51f72")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.oppfyller-kravet-til-permittering-fiskeindustri"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class OppfyllerKravetTilReberegningAvGrunnlag(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("019ce147-cbd3-78a9-8dba-0cc7d10df505")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.oppfyller-kravet-til-reberegning-av-grunnlag"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class HarGittFullstendigeOgRiktigeOpplysninger(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("019bc5f8-fdf3-7240-afaf-52c0486eddc5")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.har-gitt-fullstendige-og-riktige-opplysninger"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    class HarGittAlleNødvendigeOpplysninger(
        override val verdi: Boolean,
        perioder: List<Periode<Boolean>>,
    ) : Periodisert<Enhet.ENHETSLØS, Boolean>(verdi, perioder) {
        companion object {
            val opplysningTypeId: UUID = UUID.fromString("01a01e21-17ce-70c4-aac1-d25c30ecfac9")
        }

        override val enhet: Enhet.ENHETSLØS = Enhet.ENHETSLØS
        override val opplysningTekstId: String = "opplysning.har-gitt-alle-nodvendige-opplysninger"

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(
            verdi = behandlingsresultatData.boolsk(opplysningTypeId),
            perioder = behandlingsresultatData.perioderBoolsk(opplysningTypeId),
        )
    }

    // Under følger opplysninger som ikke har opplysningTypeId, men er konstruert på bakgrunn av andre opplysninger.
    class Virkningsdato(
        override val verdi: LocalDate,
    ) : DagpengerOpplysning<Enhet.ENHETSLØS, LocalDate>(verdi) {
        override val opplysningTekstId = "opplysning.virkningsdato"
        override val enhet = Enhet.ENHETSLØS

        constructor(behandlingsresultatData: BehandlingsresultatData) : this(behandlingsresultatData.virkningsdato())
    }

    class SisteDagMedRett(
        override val verdi: LocalDate,
    ) : DagpengerOpplysning<Enhet.ENHETSLØS, LocalDate>(verdi) {
        override val opplysningTekstId = "opplysning.siste-dag-med-rett"
        override val enhet = Enhet.ENHETSLØS

        companion object {
            fun fra(behandlingsresultatData: BehandlingsresultatData): SisteDagMedRett? =
                behandlingsresultatData.sisteDagMedRett()?.let {
                    SisteDagMedRett(it)
                }
        }
    }

    class MinstEllerUnder2GInntekt(
        override val verdi: String,
    ) : DagpengerOpplysning<Enhet.ENHETSLØS, String>(verdi) {
        override val opplysningTekstId = "opplysning.minst-eller-under"
        override val enhet = Enhet.ENHETSLØS

        companion object {
            fun fra(opplysninger: Set<DagpengerOpplysning<*, *>>): MinstEllerUnder2GInntekt? {
                val langDagpengeperiode: Int? =
                    opplysninger.filterIsInstance<LangDagpengeperiode>().singleOrNull()?.verdi

                val kortDagpengeperiode: Int? =
                    opplysninger.filterIsInstance<KortDagpengeperiode>().singleOrNull()?.verdi

                val antallStønadsuker: Int? = opplysninger.filterIsInstance<AntallStønadsuker>().singleOrNull()?.verdi
                return when ((kortDagpengeperiode == null && langDagpengeperiode == null) || antallStønadsuker == null) {
                    true -> {
                        null
                    }

                    false -> {
                        when (antallStønadsuker) {
                            langDagpengeperiode -> MinstEllerUnder2GInntekt("minst")
                            kortDagpengeperiode -> MinstEllerUnder2GInntekt("under")
                            else -> null
                        }
                    }
                }
            }
        }
    }

    class EndretSatsForBarnetillegg(
        override val verdi: Number,
    ) : DagpengerOpplysning<Enhet.KRONER, Number>(verdi) {
        override val opplysningTekstId = "opplysning.endret-sats-for-barnetillegg"
        override val enhet = Enhet.KRONER

        companion object {
            val opplysningTypeId: UUID = UUID.fromString("0194881f-9428-74d5-b160-f63a4c61a23d")

            fun fra(behandlingsresultatData: BehandlingsresultatData): EndretSatsForBarnetillegg? {
                val periodeNyFinnes = behandlingsresultatData.periodeMedOpprinnelseNyFinnes(opplysningTypeId) ?: false
                return if (periodeNyFinnes) {
                    behandlingsresultatData
                        .perioderPenger(opplysningTypeId)
                        .first {
                            it.opprinnelse == Opprinnelse.NY
                        }.let {
                            EndretSatsForBarnetillegg(it.verdi)
                        }
                } else {
                    null
                }
            }
        }
    }

    class GrunnlagErReberegnet(
        override val verdi: Boolean,
    ) : DagpengerOpplysning<Enhet.ENHETSLØS, Boolean>(verdi) {
        override val opplysningTekstId = "opplysning.reberegnet-grunnlag"
        override val enhet = Enhet.ENHETSLØS

        companion object {
            fun fra(behandlingsresultatData: BehandlingsresultatData): GrunnlagErReberegnet? =
                behandlingsresultatData
                    .periodeMedOpprinnelseNyFinnes(
                        opplysningTypeId = Grunnlag.opplysningTypeId,
                    )?.let {
                        GrunnlagErReberegnet(verdi = it)
                    }
        }
    }

    override fun equals(other: Any?): Boolean =
        this.opplysningTekstId == (other as? DagpengerOpplysning<*, *>)?.opplysningTekstId &&
            this.verdi == other.verdi &&
            this.enhet == other.enhet

    override fun hashCode(): Int {
        var result = opplysningTekstId.hashCode()
        result = 31 * result + verdi.hashCode()
        result = 31 * result + enhet.hashCode()
        return result
    }

    override fun toString(): String = "Opplysning(opplysningTekstId='$opplysningTekstId', verdi=$verdi, enhet=$enhet)"
}
