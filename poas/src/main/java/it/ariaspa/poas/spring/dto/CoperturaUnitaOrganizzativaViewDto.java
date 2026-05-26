package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class CoperturaUnitaOrganizzativaViewDto implements Serializable {
	private static final long serialVersionUID = -4703694833159886036L;

	private String key;
	private RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativo;
	private String codiceDipartimentoGestionale;
	private String descrizioneDipartimentoGestionale;
	private String codice;
	private String descrizione;
	private String codicePresidioSource;
	private String descrizionePresidioSource;
	private TipologiaStrutturaDto tipologiaStruttura;
	private String dataAttuazione;
	private String dataTermine;
	private CategoriaDto categoria;
	private Integer categoriaOrdine;
	private Integer ordine;
	private TipologiaCoperturaDto tipologiaCopertura;
	private String flagTipologiaCoperturaAttiva;
	private String nominativoTitolare;
	private String codiceFiscaleTitolare;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	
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

	public String getDescrizioneDipartimentoGestionale() {
		return descrizioneDipartimentoGestionale;
	}

	public void setDescrizioneDipartimentoGestionale(String descrizioneDipartimentoGestionale) {
		this.descrizioneDipartimentoGestionale = descrizioneDipartimentoGestionale;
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
	
	public String getCodicePresidioSource() {
		return codicePresidioSource;
	}
	
	public void setCodicePresidioSource(String codicePresidioSource) {
		this.codicePresidioSource = codicePresidioSource;
	}
	
	public String getDescrizionePresidioSource() {
		return descrizionePresidioSource;
	}
	
	public void setDescrizionePresidioSource(String descrizionePresidioSource) {
		this.descrizionePresidioSource = descrizionePresidioSource;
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

	public CategoriaDto getCategoria() {
		return categoria;
	}

	public void setCategoria(CategoriaDto categoria) {
		this.categoria = categoria;
	}

	public Integer getCategoriaOrdine() {
		return categoriaOrdine;
	}
	
	public void setCategoriaOrdine(Integer categoriaOrdine) {
		this.categoriaOrdine = categoriaOrdine;
	}
	
	public Integer getOrdine() {
		return ordine;
	}

	public void setOrdine(Integer ordine) {
		this.ordine = ordine;
	}

	public TipologiaCoperturaDto getTipologiaCopertura() {
		return tipologiaCopertura;
	}

	public void setTipologiaCopertura(TipologiaCoperturaDto tipologiaCopertura) {
		this.tipologiaCopertura = tipologiaCopertura;
	}
	
	public String getFlagTipologiaCoperturaAttiva() {
		return flagTipologiaCoperturaAttiva;
	}
	
	public void setFlagTipologiaCoperturaAttiva(String flagTipologiaCoperturaAttiva) {
		this.flagTipologiaCoperturaAttiva = flagTipologiaCoperturaAttiva;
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