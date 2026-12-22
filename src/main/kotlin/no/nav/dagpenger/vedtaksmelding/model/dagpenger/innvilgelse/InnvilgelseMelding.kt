package no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse

import no.nav.dagpenger.vedtaksmelding.model.dagpenger.DagpengerOpplysning
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.DagpengerOpplysning.AndelAvDagsatsMedBarnetilleggSomOverstigerMaksAndelAvDagpengegrunnlaget
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtak
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtak.Utfall.INNVILGET
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.Vedtaksmelding
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.finnOpplysning
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.ikkeOppfylt
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_ARBEIDSFORHOLD_AVSLUTT_PERMITTERT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_ARBEIDSTIDEN_DIN
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_ARBEIDSTIDEN_DIN_VERNEPLIKT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_BARNETILLEGG
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_3
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_1_GJENSTÅENDE_PERM
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_3
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_FISK_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_FISK_DEL_2
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_DAGPENGEPERIODE_VERNEPLIKT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_EGENANDEL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_GODKJENT_LOKAL_ELLER_DELTID_ARBEIDSSØKER_DEL_1
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_GODKJENT_LOKAL_ELLER_DELTID_ARBEIDSSØKER_DEL_2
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
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_NITTI_PROSENT_REGEL
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_ORDINÆR
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_ORDINÆR_FOM_TOM
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_PERMITTERT
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_PERMITTERT_FISK
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SAMORDNET_FORELDREPENGER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SAMORDNET_GENERISK
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SAMORDNET_OMSORGSPENGER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SAMORDNET_OPPLÆRINGSPENGER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SAMORDNET_PLEIEPENGER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SAMORDNET_SVANGERSKAPSPENGER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SAMORDNET_SYKEPENGER
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse.InnvilgelseBrevblokker.INNVILGELSE_SAMORDNET_UFØRE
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
import no.nav.dagpenger.vedtaksmelding.model.dagpenger.oppfylt
import no.nav.dagpenger.vedtaksmelding.portabletext.BrevBlokk

class InnvilgelseMelding(
    override val vedtak: Vedtak,
    alleBrevblokker: List<BrevBlokk>,
) : Vedtaksmelding(vedtak) {
    override val harBrevstøtte: Boolean = vedtak.utfall == INNVILGET && vedtak.behandletHendelseType == "SØKNAD"

    init {
        require(this.harBrevstøtte) {
            throw ManglerBrevstøtte("Innvilgelse for behandling ${this.vedtak.behandlingId} mangler brevstøtte")
        }
    }

    override val brevBlokkIder: List<String>
        get() {
            val fasteBrevblokkerInnvilgelse =
                listOf(
                    INNVILGELSE_MELDEKORT_DEL_1.brevblokkId,
                    INNVILGELSE_MELDEKORT_DEL_2.brevblokkId,
                    INNVILGELSE_UTBETALING.brevblokkId,
                    INNVILGELSE_SKATTEKORT.brevblokkId,
                    INNVILGELSE_STANS_ÅRSAKER.brevblokkId,
                    INNVILGELSE_MELD_FRA_OM_ENDRINGER.brevblokkId,
                    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING.brevblokkId,
                )
            return innledningBlokker() +
                innledningMedEllerUtenSanksjonBlokker() +
                innledningMedEllerUtenEgenandelBlokker() +
                virkningsdatoBlokker() +
                sanksjonBlokker() +
                dagpengeperiodeBlokker() +
                permittertOgPermittertFiskBlokker() +
                listOf(INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE.brevblokkId) +
                barnetilleggBlokker() +
                nittiProsentRegelBlokker() +
                samordnetBlokker() +
                grunnlagBlokker() +
                arbeidstidenDinBlokker() +
                reellArbeidssøkerBlokker() +
                egenandelBlokker() +
                fasteBrevblokkerInnvilgelse
        }
    override val brevBlokker: List<BrevBlokk> =
        run {
            val brevBlokkMap = alleBrevblokker.associateBy { it.textId }
            brevBlokkIder().mapNotNull { id -> brevBlokkMap[id] }
        }

    private fun nittiProsentRegelBlokker(): List<String> =
        vedtak
            .finnOpplysning<AndelAvDagsatsMedBarnetilleggSomOverstigerMaksAndelAvDagpengegrunnlaget> {
                it.toDouble() > 0
            }?.let {
                listOf(INNVILGELSE_NITTI_PROSENT_REGEL.brevblokkId)
            } ?: emptyList()

    private fun samordnetBlokker(): List<String> {
        if (!vedtak.oppfylt<DagpengerOpplysning.HarSamordnet>()) {
            return emptyList()
        }

        val samordnedeYtelser = mutableSetOf<Pair<String, Double>>()
        vedtak.finnOpplysning<DagpengerOpplysning.SykepengerDagsats> { it.toDouble() > 0 }?.let {
            samordnedeYtelser.add("Sykepenger" to it.verdi.toDouble())
        }

        vedtak.finnOpplysning<DagpengerOpplysning.PleiepengerDagsats> { it.toDouble() > 0 }?.let {
            samordnedeYtelser.add("Pleiepenger" to it.verdi.toDouble())
        }

        vedtak.finnOpplysning<DagpengerOpplysning.OmsorgspengerDagsats> { it.toDouble() > 0 }?.let {
            samordnedeYtelser.add("Omsorgspenger" to it.verdi.toDouble())
        }

        vedtak.finnOpplysning<DagpengerOpplysning.OpplæringspengerDagsats> { it.toDouble() > 0 }?.let {
            samordnedeYtelser.add("Opplæringspenger" to it.verdi.toDouble())
        }

        vedtak.finnOpplysning<DagpengerOpplysning.UføreDagsats> { it.toDouble() > 0 }?.let {
            samordnedeYtelser.add("Uføre" to it.verdi.toDouble())
        }

        vedtak.finnOpplysning<DagpengerOpplysning.ForeldrepengerDagsats> { it.toDouble() > 0 }?.let {
            samordnedeYtelser.add("Foreldrepenger" to it.verdi.toDouble())
        }

        vedtak.finnOpplysning<DagpengerOpplysning.SvangerskapspengerDagsats> { it.toDouble() > 0 }?.let {
            samordnedeYtelser.add("Svangerskapspenger" to it.verdi.toDouble())
        }

        val samordningBlokker = mutableListOf<String>()
        if (samordnedeYtelser.size == 1) {
            when (samordnedeYtelser.first().first) {
                "Sykepenger" -> samordningBlokker.add(INNVILGELSE_SAMORDNET_SYKEPENGER.brevblokkId)
                "Pleiepenger" -> samordningBlokker.add(INNVILGELSE_SAMORDNET_PLEIEPENGER.brevblokkId)
                "Omsorgspenger" -> samordningBlokker.add(INNVILGELSE_SAMORDNET_OMSORGSPENGER.brevblokkId)
                "Opplæringspenger" -> samordningBlokker.add(INNVILGELSE_SAMORDNET_OPPLÆRINGSPENGER.brevblokkId)
                "Uføre" -> samordningBlokker.add(INNVILGELSE_SAMORDNET_UFØRE.brevblokkId)
                "Foreldrepenger" -> samordningBlokker.add(INNVILGELSE_SAMORDNET_FORELDREPENGER.brevblokkId)
                "Svangerskapspenger" -> samordningBlokker.add(INNVILGELSE_SAMORDNET_SVANGERSKAPSPENGER.brevblokkId)
            }
        } else {
            samordningBlokker.add(INNVILGELSE_SAMORDNET_GENERISK.brevblokkId)
        }
        return samordningBlokker
    }

    private fun barnetilleggBlokker(): List<String> =
        vedtak.opplysninger
            .find {
                it is DagpengerOpplysning.AntallBarnSomGirRettTilBarnetillegg && it.verdi > 0
            }?.let {
                listOf(INNVILGELSE_BARNETILLEGG.brevblokkId)
            } ?: emptyList()

    private fun grunnlagBlokker(): List<String> {
        val grunnlagBlokker = mutableListOf<String>()
        val kravTilMinsteinntektOppfylt = vedtak.oppfylt<DagpengerOpplysning.OppfyllerKravTilMinsteinntekt>()
        val kravTilVernepliktOppfylt = vedtak.oppfylt<DagpengerOpplysning.OppfyllerKravetTilVerneplikt>()

        when {
            erInnvilgetMedVerneplikt() -> {
                grunnlagBlokker.add(INNVILGELSE_GRUNNLAG_VERNEPLIKT.brevblokkId)
                if (kravTilMinsteinntektOppfylt) {
                    grunnlagBlokker.add(INNVILGELSE_GRUNNLAG_VERNEPLIKT_VALGT.brevblokkId)
                }
            }

            else -> {
                grunnlagBlokker.add(INNVILGELSE_GRUNNLAG_DEL_1.brevblokkId)
                if (kravTilVernepliktOppfylt) {
                    grunnlagBlokker.add(INNVILGELSE_GRUNNLAG_VERNEPLIKT_IKKE_VALGT.brevblokkId)
                }
                grunnlagBlokker.add(INNVILGELSE_GRUNNLAG_DEL_2.brevblokkId)
            }
        }
        return grunnlagBlokker.toList()
    }

    private fun arbeidstidenDinBlokker(): List<String> =
        if (erInnvilgetMedVerneplikt()) {
            listOf(INNVILGELSE_ARBEIDSTIDEN_DIN_VERNEPLIKT.brevblokkId)
        } else {
            listOf(INNVILGELSE_ARBEIDSTIDEN_DIN.brevblokkId)
        }

    private fun innledningBlokker(): List<String> =
        when {
            erInnvilgetSomPermittertIFiskeindustri() -> listOf(INNVILGELSE_PERMITTERT_FISK.brevblokkId)
            erInnvilgetSomPermittert() -> {
                when (vedtak.finnOpplysning("opplysning.siste-dag-med-rett")) {
                    null -> listOf(INNVILGELSE_PERMITTERT.brevblokkId)
                    else -> listOf(InnvilgelseBrevblokker.INNVILGELSE_PERMITTERT_FOM_TOM.brevblokkId)
                }
            }
            else -> {
                when (vedtak.finnOpplysning("opplysning.siste-dag-med-rett")) {
                    null -> listOf(INNVILGELSE_ORDINÆR.brevblokkId)
                    else -> listOf(INNVILGELSE_ORDINÆR_FOM_TOM.brevblokkId)
                }
            }
        }

    private fun reellArbeidssøkerBlokker(): List<String> =
        if (godkjentLokalArbeidssøker() || godkjentKunDeltidssøker()) {
            listOf(
                INNVILGELSE_GODKJENT_LOKAL_ELLER_DELTID_ARBEIDSSØKER_DEL_1.brevblokkId,
                INNVILGELSE_GODKJENT_LOKAL_ELLER_DELTID_ARBEIDSSØKER_DEL_2.brevblokkId,
            )
        } else {
            emptyList()
        }

    private fun innledningMedEllerUtenSanksjonBlokker(): List<String> =
        if (erIlagtSanksjonsperiodeVedSelvforskyldtArbeidsløshet()) {
            listOf(INNVILGELSE_SANKSJON_INNLEDNING.brevblokkId)
        } else {
            emptyList()
        }

    private fun sanksjonBlokker(): List<String> =
        if (erIlagtSanksjonsperiodeVedSelvforskyldtArbeidsløshet()) {
            listOf(INNVILGELSE_SANKSJON_DEL_1.brevblokkId, INNVILGELSE_SANKSJON_DEL_2.brevblokkId)
        } else {
            emptyList()
        }

    private fun innledningMedEllerUtenEgenandelBlokker(): List<String> =
        vedtak.finnOpplysning<DagpengerOpplysning.Egenandel> { it.toDouble() > 0.0 }?.let {
            listOf(INNVILGELSE_MED_EGENANDEL.brevblokkId)
        } ?: listOf(INNVILGELSE_UTEN_EGENANDEL.brevblokkId)

    private fun egenandelBlokker(): List<String> =
        vedtak.finnOpplysning<DagpengerOpplysning.Egenandel> { it.toDouble() > 0.0 }?.let {
            listOf(INNVILGELSE_EGENANDEL.brevblokkId)
        } ?: emptyList()

    private fun virkningsdatoBlokker(): List<String> =
        when {
            erInnvilgetSomPermittertIFiskeindustri() -> listOf(INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE_PERMITTERT_FISK.brevblokkId)
            erInnvilgetSomPermittert() -> listOf(INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE_PERMITTERT.brevblokkId)
            else -> listOf(INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE.brevblokkId)
        }

    private fun dagpengeperiodeBlokker(): List<String> =
        when {
            erInnvilgetMedVerneplikt() -> listOf(INNVILGELSE_DAGPENGEPERIODE_VERNEPLIKT.brevblokkId)
            erInnvilgetSomPermittertIFiskeindustri() ->
                listOf(
                    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_FISK_DEL_1.brevblokkId,
                    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_FISK_DEL_2.brevblokkId,
                )

            erInnvilgetSomPermittert() -> {
                if (vedtak.finnOpplysning<DagpengerOpplysning.AntallPermitteringsdagerSomGjenstår>() != null &&
                    vedtak.finnOpplysning<DagpengerOpplysning.LovfestetFritaksperiodePermittering>() != null &&
                    vedtak.finnOpplysning<DagpengerOpplysning.AntallDagerIEnUkePermittering>() != null
                ) {
                    val gjenståendePermitteringsdager =
                        vedtak.finnOpplysning<DagpengerOpplysning.AntallPermitteringsdagerSomGjenstår>()!!.verdi
                    val lovfestetAntallDagerFritaksperiodePermittering =
                        vedtak.finnOpplysning<DagpengerOpplysning.LovfestetFritaksperiodePermittering>()!!.verdi *
                            vedtak.finnOpplysning<DagpengerOpplysning.AntallDagerIEnUkePermittering>()!!.verdi

                    val brevblokkIdPermitteringsperiode =
                        if (gjenståendePermitteringsdager > 0 &&
                            gjenståendePermitteringsdager < lovfestetAntallDagerFritaksperiodePermittering
                        ) {
                            INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_1_GJENSTÅENDE_PERM.brevblokkId
                        } else {
                            INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_1.brevblokkId
                        }
                    listOf(
                        brevblokkIdPermitteringsperiode,
                        INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_2.brevblokkId,
                        INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_3.brevblokkId,
                    )
                } else {
                    listOf(
                        INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_1.brevblokkId,
                        INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_2.brevblokkId,
                        INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_3.brevblokkId,
                    )
                }
            }

            else -> {
                when (vedtak.finnOpplysning("opplysning.siste-dag-med-rett")) {
                    null ->
                        listOf(
                            INNVILGELSE_DAGPENGEPERIODE_DEL_1.brevblokkId,
                            INNVILGELSE_DAGPENGEPERIODE_DEL_2.brevblokkId,
                        )

                    else ->
                        listOf(
                            INNVILGELSE_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_1.brevblokkId,
                            INNVILGELSE_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_2.brevblokkId,
                            INNVILGELSE_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_3.brevblokkId,
                        )
                }
            }
        }

    private fun permittertOgPermittertFiskBlokker(): List<String> =
        when {
            erInnvilgetSomPermittert() || erInnvilgetSomPermittertIFiskeindustri() ->
                listOf(
                    INNVILGELSE_ARBEIDSFORHOLD_AVSLUTT_PERMITTERT.brevblokkId,
                    INNVILGELSE_HVA_SKJER_ETTER_PERMITTERINGEN.brevblokkId,
                )

            else -> emptyList()
        }

    private fun godkjentLokalArbeidssøker() = vedtak.oppfylt<DagpengerOpplysning.GodkjentLokalArbeidssøker>()

    private fun godkjentKunDeltidssøker() = vedtak.oppfylt<DagpengerOpplysning.GodkjentKunDeltidssøker>()

    private fun erInnvilgetMedVerneplikt() =
        vedtak.oppfylt<DagpengerOpplysning.OppfyllerKravetTilVerneplikt>() &&
            vedtak.oppfylt<DagpengerOpplysning.BrukerHarValgtVernepliktsregler>()

    private fun erInnvilgetSomPermittertIFiskeindustri() = vedtak.oppfylt<DagpengerOpplysning.OppfyllerKravetTilPermitteringFiskeindustri>()

    private fun erInnvilgetSomPermittert() =
        vedtak.oppfylt<DagpengerOpplysning.SkalPermitteringVurderes>() &&
            vedtak.oppfylt<DagpengerOpplysning.OppfyllerKravetTilPermittering>() &&
            vedtak.ikkeOppfylt<DagpengerOpplysning.SkalPermitteringFiskeindustriVurderes>()

    private fun erIlagtSanksjonsperiodeVedSelvforskyldtArbeidsløshet() =
        vedtak.oppfylt<DagpengerOpplysning.ErIlagtSanksjonsperiodeVedSelvforskyldtArbeidsløshet>()
}
