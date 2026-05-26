package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class CoperturaUnitaOrganizzativaDto implements Serializable {
	private static final long serialVersionUID = -2607564927364081270L;

	private String codiceDipartimentoGestionaleFilter;
	private String codiceFilter;
	private String descrizioneFilter;
	private String keyTipologiaStrutturaFilter;
	private String keyTipologiaCoperturaFilter;
	private String flagTipologiaCoperturaFilter;
	private String key;
	private RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativo;
	private String codiceDipartimentoGestionale;
	private String codice;
	private String descrizione;
	private PresidioSourceDto presidioSource;
	private TipologiaStrutturaDto tipologiaStruttura;
	private String dataAttuazione;
	private String dataTermine;
	private TipologiaCoperturaDto tipologiaCopertura;
	private String nominativoTitolare;
	private String codiceFiscaleTitolare;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;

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

	public String getKeyTipologiaCoperturaFilter() {
		return keyTipologiaCoperturaFilter;
	}

	public void setKeyTipologiaCoperturaFilter(String keyTipologiaCoperturaFilter) {
		this.keyTipologiaCoperturaFilter = keyTipologiaCoperturaFilter;
	}

	public String getFlagTipologiaCoperturaFilter() {
		return flagTipologiaCoperturaFilter;
	}
	
	public void setFlagTipologiaCoperturaFilter(String flagTipologiaCoperturaFilter) {
		this.flagTipologiaCoperturaFilter = flagTipologiaCoperturaFilter;
	}
	
	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}
	
	public RilevazionePianoOrganizzativoDto getRilevazionePianoOrganizzativo() {
		return rilevazionePianoOrganizzativo;
	}
	
	public void setRilevazionePianoOrganizzativo(RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativo) {
		this.rilevazionePianoOrganizzativo = rilevazionePianoOrganizzativo;
	}
	
	public String getCodiceDipartimentoGestionale() {
		return codiceDipartimentoGestionale;
	}
	
	public void setCodiceDipartimentoGestionale(String codiceDipartimentoGestionale) {
		this.codiceDipartimentoGestionale = codiceDipartimentoGestionale;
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
		this.descrizione = descrizione;
	}

	public PresidioSourceDto getPresidioSource() {
		return presidioSource;
	}

	public void setPresidioSource(PresidioSourceDto presidioSource) {
		this.presidioSource = presidioSource;
	}

	public TipologiaStrutturaDto getTipologiaStruttura() {
		return tipologiaStruttura;
	}

	public void setTipologiaStruttura(TipologiaStrutturaDto tipologiaStruttura) {
		this.tipologiaStruttura = tipologiaStruttura;
	}

	public String getDataAttuazione() {
		return dataAttuazione;
	}

	public void setDataAttuazione(String dataAttuazione) {
		this.dataAttuazione = dataAttuazione;
	}

	public String getDataTermine() {
		return dataTermine;
	}

	public void setDataTermine(String dataTermine) {
		this.dataTermine = dataTermine;
	}

	public TipologiaCoperturaDto getTipologiaCopertura() {
		return tipologiaCopertura;
	}

	public void setTipologiaCopertura(TipologiaCoperturaDto tipologiaCopertura) {
		this.tipologiaCopertura = tipologiaCopertura;
	}
	
	public String getNominativoTitolare() {
		return nominativoTitolare;
	}

	public void setNominativoTitolare(String nominativoTitolare) {
		this.nominativoTitolare = nominativoTitolare;
	}

	public String getCodiceFiscaleTitolare() {
		return codiceFiscaleTitolare;
	}

	public void setCodiceFiscaleTitolare(String codiceFiscaleTitolare) {
		this.codiceFiscaleTitolare = codiceFiscaleTitolare;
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
}