package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class CoperturaDipartimentoDto implements Serializable {
	private static final long serialVersionUID = 7719561355104215727L;

	private String codiceFilter;
	private String descrizioneFilter;
	private String keyDirezioneFilter;
	private String keyTipologiaCoperturaFilter;
	private String flagTipologiaCoperturaFilter;
	private String key;
	private RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativo;
	private String codice;
	private String descrizione;
	private DirezioneDto direzione;
	private String dataAttuazione;
	private String dataTermine;
	private TipologiaCoperturaDto tipologiaCopertura;
	private String nominativoTitolare;
	private String codiceFiscaleTitolare;
	private CategoriaDto categoria;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;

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

	public String getKeyDirezioneFilter() {
		return keyDirezioneFilter;
	}

	public void setKeyDirezioneFilter(String keyDirezioneFilter) {
		this.keyDirezioneFilter = keyDirezioneFilter;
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

	public DirezioneDto getDirezione() {
		return direzione;
	}
	
	public void setDirezione(DirezioneDto direzione) {
		this.direzione = direzione;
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
}