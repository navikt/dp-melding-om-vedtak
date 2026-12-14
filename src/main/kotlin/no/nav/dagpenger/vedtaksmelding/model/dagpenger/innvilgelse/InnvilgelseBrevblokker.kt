package no.nav.dagpenger.vedtaksmelding.model.dagpenger.innvilgelse

enum class InnvilgelseBrevblokker(
    val brevblokkId: String,
) {
    INNVILGELSE_ORDINÆR(brevblokkId = "brev.blokk.innvilgelse-ordinaer"),
    INNVILGELSE_ORDINÆR_FOM_TOM(brevblokkId = "brev.blokk.innvilgelse-ordinaer-fom-tom"),
    INNVILGELSE_GODKJENT_LOKAL_ELLER_DELTID_ARBEIDSSØKER_DEL_1(
        brevblokkId = "brev.blokk.innvilgelse-godkjent-lokal-eller-deltid-arbeidssoker-del-1",
    ),
    INNVILGELSE_GODKJENT_LOKAL_ELLER_DELTID_ARBEIDSSØKER_DEL_2(
        brevblokkId = "brev.blokk.innvilgelse-godkjent-lokal-eller-deltid-arbeidssoker-del-2",
    ),
    INNVILGELSE_SANKSJON_INNLEDNING(brevblokkId = "brev.blokk.innvilgelse-sanksjon-innledning"),
    INNVILGELSE_SANKSJON_DEL_1(brevblokkId = "brev.blokk.innvilgelse-sanksjon-del-1"),
    INNVILGELSE_SANKSJON_DEL_2(brevblokkId = "brev.blokk.innvilgelse-sanksjon-del-2"),
    INNVILGELSE_MED_EGENANDEL(brevblokkId = "brev.blokk.innvilgelse-med-egenandel"),
    INNVILGELSE_UTEN_EGENANDEL(brevblokkId = "brev.blokk.innvilgelse-uten-egenandel"),
    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE(brevblokkId = "brev.blokk.begrunnelse-innvilgelsesdato"),
    INNVILGELSE_DAGPENGEPERIODE_DEL_1(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-ordinaer-del-1"),
    INNVILGELSE_DAGPENGEPERIODE_DEL_2(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-ordinaer-del-2"),
    INNVILGELSE_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_1(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-ny-rett-hvis-tom-dato-del-1"),
    INNVILGELSE_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_2(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-ny-rett-hvis-tom-dato-del-2"),
    INNVILGELSE_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_3(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-ny-rett-hvis-tom-dato-del-3"),
    INNVILGELSE_DAGPENGEPERIODE_VERNEPLIKT(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-verneplikt"),
    INNVILGELSE_SLIK_HAR_VI_BEREGNET_DAGPENGENE_DINE(brevblokkId = "brev.blokk.slik-har-vi-beregnet-dagpengene-dine"),
    INNVILGELSE_ARBEIDSTIDEN_DIN(brevblokkId = "brev.blokk.arbeidstiden-din"),
    INNVILGELSE_ARBEIDSTIDEN_DIN_VERNEPLIKT(brevblokkId = "brev.blokk.arbeidstiden-din-verneplikt"),
    INNVILGELSE_EGENANDEL(brevblokkId = "brev.blokk.egenandel"),
    INNVILGELSE_GRUNNLAG(brevblokkId = "brev.blokk.grunnlag"),
    INNVILGELSE_GRUNNLAG_VERNEPLIKT(brevblokkId = "brev.blokk.grunnlag-for-verneplikt"),
    INNVILGELSE_BARNETILLEGG(brevblokkId = "brev.blokk.barnetillegg"),
    INNVILGELSE_SAMORDNET_GENERISK(brevblokkId = "brev.blokk.samordnet-generisk"),
    INNVILGELSE_SAMORDNET_SYKEPENGER(brevblokkId = "brev.blokk.samordnet-med-sykepenger"),
    INNVILGELSE_SAMORDNET_PLEIEPENGER(brevblokkId = "brev.blokk.samordnet-med-pleiepenger"),
    INNVILGELSE_SAMORDNET_OMSORGSPENGER(brevblokkId = "brev.blokk.samordnet-med-omsorgspenger"),
    INNVILGELSE_SAMORDNET_OPPLÆRINGSPENGER(brevblokkId = "brev.blokk.samordnet-med-opplaeringpenger"),
    INNVILGELSE_SAMORDNET_UFØRE(brevblokkId = "brev.blokk.samordnet-med-ufore"),
    INNVILGELSE_SAMORDNET_FORELDREPENGER(brevblokkId = "brev.blokk.samordnet-med-foreldrepenger"),
    INNVILGELSE_SAMORDNET_SVANGERSKAPSPENGER(brevblokkId = "brev.blokk.samordnet-med-svangerskapspenger"),
    INNVILGELSE_NITTI_PROSENT_REGEL(brevblokkId = "brev.blokk.nitti-prosent-regel"),
    INNVILGELSE_VERNEPLIKT_VALGT(brevblokkId = "brev.blokk.verneplikt-valgt"),
    INNVILGELSE_MELDEKORT_DEL_1(brevblokkId = "brev.blokk.du-maa-sende-meldekort-del-1"),
    INNVILGELSE_MELDEKORT_DEL_2(brevblokkId = "brev.blokk.du-maa-sende-meldekort-del-2"),
    INNVILGELSE_UTBETALING(brevblokkId = "brev.blokk.utbetaling"),
    INNVILGELSE_SKATTEKORT(brevblokkId = "brev.blokk.husk-aa-sjekke-skattekortet-ditt"),
    INNVILGELSE_STANS_ÅRSAKER(brevblokkId = "brev.blokk.vi-stanser-dagpengene-dine-automatisk-naar-du"),
    INNVILGELSE_MELD_FRA_OM_ENDRINGER(brevblokkId = "brev.blokk.du-maa-melde-fra-om-endringer"),
    INNVILGELSE_KONSEKVENSER_FEILOPPLYSNING(brevblokkId = "brev.blokk.konsekvenser-av-aa-gi-uriktige-eller-mangelfulle-opplysninger"),

    INNVILGELSE_PERMITTERT(brevblokkId = "brev.blokk.innvilgelse-permittert"),
    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE_PERMITTERT(brevblokkId = "brev.blokk.begrunnelse-innvilgelsesdato-permittert"),
    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_1(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-permittert-del-1"),
    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_1_GJENSTÅENDE_PERM(
        brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-permittert-del-1-gjenstaaende-perm",
    ),
    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_2(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-permittert-del-2"),
    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_DEL_3(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-permittert-del-3"),
    INNVILGELSE_ARBEIDSFORHOLD_AVSLUTT_PERMITTERT(brevblokkId = "brev.blokk.arbeidsforhold-avslutt-permittert"),
    INNVILGELSE_HVA_SKJER_ETTER_PERMITTERINGEN(brevblokkId = "brev.blokk.hva-skjer-etter-permitteringen"),

    INNVILGELSE_PERMITTERT_FISK(brevblokkId = "brev.blokk.innvilgelse-permittert-fisk"),
    INNVILGELSE_VIRKNINGSDATO_BEGRUNNELSE_PERMITTERT_FISK(brevblokkId = "brev.blokk.begrunnelse-innvilgelsesdato-permittert-fisk"),
    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_FISK_DEL_1(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-permittert-fisk-del-1"),
    INNVILGELSE_DAGPENGEPERIODE_PERMITTERT_FISK_DEL_2(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-permittert-fisk-del-2"),

    GJENOPPTAK_INNLEDNING_GJENSTAAENDE_SANKSJON(brevblokkId = "brev.blokk.gjenopptak-innledning-gjenstaaende-sanksjon"),
    GJENOPPTAK_INNLEDNING_NY_PERIODE_TIDSBEGRENSET_BORTFALL(
        brevblokkId = "brev.blokk.gjenopptak-ny-periode-tidsbegrenset-bortfall-innledning",
    ),
    GJENOPPTAK_INNLEDNING_VIDEREFØR_TIDSBEGRENSET_BORTFALL(
        brevblokkId = "brev.blokk.gjenopptak-viderefoer-tidsbegrenset-bortfall-innledning",
    ),
    GJENOPPTAK_INNLEDNING_SAMME_PERIODE(brevblokkId = "brev.blokk.gjenopptak-innledning-samme-periode"),
    GJENOPPTAK_INNLEDNING_EGENANDEL(brevblokkId = "brev.blokk.gjenopptak-innledning-egenandel"),
    GJENOPPTAK_INNLEDNING_VIRKNINGSDATO(brevblokkId = "brev.blokk.gjenopptak-innledning-virkningsdato"),
    GJENOPPTAK_GJENSTAAENDE_SANKSJON_DEL_1(brevblokkId = "brev.blokk.gjenopptak-gjenstaaende-sanksjon-del-1"),
    GJENOPPTAK_GJENSTAAENDE_SANKSJON_DEL_2(brevblokkId = "brev.blokk.gjenopptak-gjenstaaende-sanksjon-del-2"),

    GJENOPPTAK_NY_PERIODE_TIDSBEGRENSET_BORTFALL_DEL_1(brevblokkId = "brev.blokk.gjenopptak-ny-periode-tidsbegrenset-bortfall-del-1"),
    GJENOPPTAK_NY_PERIODE_TIDSBEGRENSET_BORTFALL_DEL_2(brevblokkId = "brev.blokk.gjenopptak-ny-periode-tidsbegrenset-bortfall-del-2"),
    GJENOPPTAK_VIDEREFØR_TIDSBEGRENSET_BORTFALL_DEL_1(brevblokkId = "brev.blokk.gjenopptak-viderefoer-tidsbegrenset-bortfall-del-1"),
    GJENOPPTAK_VIDEREFØR_TIDSBEGRENSET_BORTFALL_DEL_2(brevblokkId = "brev.blokk.gjenopptak-viderefoer-tidsbegrenset-bortfall-del-2"),

    GJENOPPTAK_DAGPENGEPERIODE(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-gjenopptak"),
    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_1(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-gjenopptak-permittert-del-1"),
    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_1_GJENSTÅENDE_PERM(
        brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-gjenopptak-permittert-del-1-gjenstaaende-perm",
    ),
    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_2(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-gjenopptak-permittert-del-2"),
    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_2_UTEN_FORBRUK(
        brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-gjenopptak-permittert-del-2-uten-forbruk",
    ),
    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_DEL_3(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-gjenopptak-permittert-del-3"),
    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_FISK_DEL_1(
        brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-gjenopptak-permittert-fisk-del-1",
    ),
    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_FISK_DEL_2(
        brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-gjenopptak-permittert-fisk-del-2",
    ),
    GJENOPPTAK_DAGPENGEPERIODE_PERMITTERT_FISK_DEL_3(
        brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-gjenopptak-permittert-fisk-del-3",
    ),
    GJENOPPTAK_EGENANDEL(brevblokkId = "brev.blokk.gjenopptak-egenandel"),
    GJENOPPTAK_DAGPENGEPERIODE_UTEN_FORBRUK(brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-gjenopptak-uten-forbruk"),
    GJENOPPTAK_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_1(
        brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-gjenopptak-med-tom-dato-del-1",
    ),
    GJENOPPTAK_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_2(
        brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-gjenopptak-med-tom-dato-del-2",
    ),
    GJENOPPTAK_DAGPENGEPERIODE_HVIS_TOM_DATO_DEL_3(
        brevblokkId = "brev.blokk.hvor-lenge-kan-du-faa-dagpenger-gjenopptak-med-tom-dato-del-3",
    ),
    GJENOPPTAK_REBEREGNING_UTFØRT(brevblokkId = "brev.blokk.gjenopptak-reberegning-utfort"),
    GJENOPPTAK_REBEREGNING_UGUNST(brevblokkId = "brev.blokk.gjenopptak-reberegning-ugunst"),
    GJENOPPTAK_REBEREGNING_IKKE_RETT(brevblokkId = "brev.blokk.gjenopptak-reberegning-ikke-rett"),
    GJENOPPTAK_ARBEIDSTIDEN_DIN(brevblokkId = "brev.blokk.gjenopptak-arbeidstiden-din"),
}
