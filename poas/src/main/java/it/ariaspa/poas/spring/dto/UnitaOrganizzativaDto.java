package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;

import org.apache.commons.lang3.StringUtils;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

public class UnitaOrganizzativaDto implements Serializable {
	private static final long serialVersionUID = -639736321698597554L;

	private String codiceDipartimentoGestionaleFilter;
	private String codiceFilter;
	private String descrizioneFilter;
	private String keyTipologiaStrutturaFilter;
	private String keyAzioneFilter;
	private String dataModificaDaFilter;
	private String dataModificaAFilter;
	private String key;
	@JsonBackReference
	private PianoOrganizzativoDto pianoOrganizzativo;
	private DipartimentoGestionaleDto dipartimentoGestionale;
	private PresidioSourceDto presidioSource;
	private UnitaOrganizzativaSourceDto unitaOrganizzativaSource;
	private String codice;
	private String descrizione;
	private String descrizioneEstesa;
	private String descrizioneAbbreviata;
	private String progressivo;
	private TipologiaStrutturaDto tipologiaStruttura;
	private IncaricoDto incarico;
	private String flagStaff;
	private AreaDto area;
	private String indirizzo;
	private ProvinciaDto provincia;
	private ComuneDto comune;
	private String flagFunzione;
	private AzioneDto azione;
	private String competenza;
	private String nota;
	private String dataAttuazione;
	private String flagApprovazioneDataAttuazione;
	private String dataTermine;
	private String flagApprovazioneDataTermine;
	private CategoriaDto categoria;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	private UnitaOrganizzativaRelDto unitaOrganizzativaRel;
	private Collection<UnitaOrganizzativaRelDto> unitaOrganizzativeLivello2 = new ArrayList<>();
	@JsonManagedReference
	private Collection<UnitaOrganizzativaFunzioneDto> unitaOrganizzativaFunzioni = new ArrayList<>();
	
	public String getCodiceDipartimentoGestionaleFilter() {
		return codiceDipartimentoGestionaleFilter;
	}
	
	public void setCodiceDipartimentoGestionaleFilter(String codiceDipartimentoGestionaleFilter) {
		this.codiceDipartimentoGestionaleFilter = codiceDipartimentoGestionaleFilter;
	}
	
	public String getCodiceFilter() {
		return codiceFilter;
	}

	public void setCodiceFilter(String codiceFilter) {
		this.codiceFilter = codiceFilter;
	}

	public String getDescrizioneFilter() {
		return descrizioneFilter;
	}

	public void setDescrizioneFilter(String descrizioneFilter) {
		this.descrizioneFilter = descrizioneFilter;
	}

	public String getKeyTipologiaStrutturaFilter() {
		return keyTipologiaStrutturaFilter;
	}

	public void setKeyTipologiaStrutturaFilter(String keyTipologiaStrutturaFilter) {
		this.keyTipologiaStrutturaFilter = keyTipologiaStrutturaFilter;
	}

	public String getKeyAzioneFilter() {
		return keyAzioneFilter;
	}

	public void setKeyAzioneFilter(String keyAzioneFilter) {
		this.keyAzioneFilter = keyAzioneFilter;
	}
	
	public String getDataModificaDaFilter() {
		return dataModificaDaFilter;
	}
	
	public void setDataModificaDaFilter(String dataModificaDaFilter) {
		this.dataModificaDaFilter = dataModificaDaFilter;
	}
	
	public String getDataModificaAFilter() {
		return dataModificaAFilter;
	}
	
	public void setDataModificaAFilter(String dataModificaAFilter) {
		this.dataModificaAFilter = dataModificaAFilter;
	}
	
	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public PianoOrganizzativoDto getPianoOrganizzativo() {
		return pianoOrganizzativo;
	}

	public void setPianoOrganizzativo(PianoOrganizzativoDto pianoOrganizzativo) {
		this.pianoOrganizzativo = pianoOrganizzativo;
	}
	
	public DipartimentoGestionaleDto getDipartimentoGestionale() {
		return dipartimentoGestionale;
	}
	
	public void setDipartimentoGestionale(DipartimentoGestionaleDto dipartimentoGestionale) {
		this.dipartimentoGestionale = dipartimentoGestionale;
	}
	
	public PresidioSourceDto getPresidioSource() {
		return presidioSource;
	}
	
	public void setPresidioSource(PresidioSourceDto presidioSource) {
		this.presidioSource = presidioSource;
	}
	
	public UnitaOrganizzativaSourceDto getUnitaOrganizzativaSource() {
		return unitaOrganizzativaSource;
	}
	
	public void setUnitaOrganizzativaSource(UnitaOrganizzativaSourceDto unitaOrganizzativaSource) {
		this.unitaOrganizzativaSource = unitaOrganizzativaSource;
	}
	
	public String getCodice() {
		return codice;
	}
	
	public void setCodice(String codice) {
		this.codice = codice;
	}
	
	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = StringUtils.normalizeSpace(descrizione);
	}
	
	public String getDescrizioneEstesa() {
		return descrizioneEstesa;
	}
	
	public void setDescrizioneEstesa(String descrizioneEstesa) {
		this.descrizioneEstesa = descrizioneEstesa;
	}
	
	public String getDescrizioneAbbreviata() {
		return descrizioneAbbreviata;
	}
	
	public void setDescrizioneAbbreviata(String descrizioneAbbreviata) {
		this.descrizioneAbbreviata = descrizioneAbbreviata;
	}

	public String getProgressivo() {
		return progressivo;
	}

	public void setProgressivo(String progressivo) {
		this.progressivo = progressivo;
	}

	public TipologiaStrutturaDto getTipologiaStruttura() {
		return tipologiaStruttura;
	}

	public void setTipologiaStruttura(TipologiaStrutturaDto tipologiaStruttura) {
		this.tipologiaStruttura = tipologiaStruttura;
	}
	
	public IncaricoDto getIncarico() {
		return incarico;
	}

	public void setIncarico(IncaricoDto incarico) {
		this.incarico = incarico;
	}
	
	public String getFlagStaff() {
		return flagStaff;
	}
	
	public void setFlagStaff(String flagStaff) {
		this.flagStaff = flagStaff;
	}
	
	public AreaDto getArea() {
		return area;
	}
	
	public void setArea(AreaDto area) {
		this.area = area;
	}
	
	public String getIndirizzo() {
		return indirizzo;
	}
	
	public void setIndirizzo(String indirizzo) {
		this.indirizzo = StringUtils.upperCase(StringUtils.trimToEmpty(indirizzo));
	}
	
	public ProvinciaDto getProvincia() {
		return provincia;
	}
	
	public void setProvincia(ProvinciaDto provincia) {
		this.provincia = provincia;
	}
	
	public ComuneDto getComune() {
		return comune;
	}
	
	public void setComune(ComuneDto comune) {
		this.comune = comune;
	}
	
	public String getFlagFunzione() {
		return flagFunzione;
	}
	
	public void setFlagFunzione(String flagFunzione) {
		this.flagFunzione = flagFunzione;
	}
	
	public AzioneDto getAzione() {
		return azione;
	}

	public void setAzione(AzioneDto azione) {
		this.azione = azione;
	}

	public String getCompetenza() {
		return competenza;
	}

	public void setCompetenza(String competenza) {
		this.competenza = competenza;
	}

	public String getNota() {
		return nota;
	}

	public void setNota(String nota) {
		this.nota = nota;
	}

	public String getDataAttuazione() {
		return dataAttuazione;
	}

	public void setDataAttuazione(String dataAttuazione) {
		this.dataAttuazione = dataAttuazione;
	}
	
	public String getFlagApprovazioneDataAttuazione() {
		return flagApprovazioneDataAttuazione;
	}
	
	public void setFlagApprovazioneDataAttuazione(String flagApprovazioneDataAttuazione) {
		this.flagApprovazioneDataAttuazione = flagApprovazioneDataAttuazione;
	}

	public String getDataTermine() {
		return dataTermine;
	}

	public void setDataTermine(String dataTermine) {
		this.dataTermine = dataTermine;
	}

	public String getFlagApprovazioneDataTermine() {
		return flagApprovazioneDataTermine;
	}
	
	public void setFlagApprovazioneDataTermine(String flagApprovazioneDataTermine) {
		this.flagApprovazioneDataTermine = flagApprovazioneDataTermine;
	}
	
	public CategoriaDto getCategoria() {
		return categoria;
	}
	
	public void setCategoria(CategoriaDto categoria) {
		this.categoria = categoria;
	}

	public Timestamp getDataModifica() {
		return dataModifica;
	}

	public void setDataModifica(Timestamp dataModifica) {
		this.dataModifica = dataModifica;
	}

	public String getUtenteModifica() {
		return utenteModifica;
	}

	public void setUtenteModifica(String utenteModifica) {
		this.utenteModifica = utenteModifica;
	}

	public Timestamp getDataInserimento() {
		return dataInserimento;
	}

	public void setDataInserimento(Timestamp dataInserimento) {
		this.dataInserimento = dataInserimento;
	}

	public String getUtenteInserimento() {
		return utenteInserimento;
	}

	public void setUtenteInserimento(String utenteInserimento) {
		this.utenteInserimento = utenteInserimento;
	}
	
	public UnitaOrganizzativaRelDto getUnitaOrganizzativaRel() {
		return unitaOrganizzativaRel;
	}
	
	public void setUnitaOrganizzativaRel(UnitaOrganizzativaRelDto unitaOrganizzativaRel) {
		this.unitaOrganizzativaRel = unitaOrganizzativaRel;
	}
	
	public Collection<UnitaOrganizzativaRelDto> getUnitaOrganizzativeLivello2() {
		return unitaOrganizzativeLivello2;
	}
	
	public void setUnitaOrganizzativeLivello2(Collection<UnitaOrganizzativaRelDto> unitaOrganizzativeLivello2) {
		this.unitaOrganizzativeLivello2 = unitaOrganizzativeLivello2;
	}
	
	public Collection<UnitaOrganizzativaFunzioneDto> getUnitaOrganizzativaFunzioni() {
		return unitaOrganizzativaFunzioni;
	}
	
	public void setUnitaOrganizzativaFunzioni(Collection<UnitaOrganizzativaFunzioneDto> unitaOrganizzativaFunzioni) {
		this.unitaOrganizzativaFunzioni = unitaOrganizzativaFunzioni;
	}
}