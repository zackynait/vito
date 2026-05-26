package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonBackReference;

public class EnteDto implements Serializable {
	private static final long serialVersionUID = -8240021226524049655L;

	private String key;
	private String codice;
	private String descrizione;
	private String descrizioneEstesa;
	@JsonBackReference
	private TipologiaEnteDto tipologiaEnte;
	private String flagEnteReale;
	private String flagEnteLombardo;
	private Date dataInizioValidita;
	private Date dataFineValidita;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	private PianoOrganizzativoDto ultimoPianoOrganizzativo;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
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
	
	public String getDescrizioneEstesa() {
		return descrizioneEstesa;
	}
	
	public void setDescrizioneEstesa(String descrizioneEstesa) {
		this.descrizioneEstesa = descrizioneEstesa;
	}
	
	public TipologiaEnteDto getTipologiaEnte() {
		return tipologiaEnte;
	}
	
	public void setTipologiaEnte(TipologiaEnteDto tipologiaEnte) {
		this.tipologiaEnte = tipologiaEnte;
	}
	
	public String getFlagEnteReale() {
		return flagEnteReale;
	}
	
	public void setFlagEnteReale(String flagEnteReale) {
		this.flagEnteReale = flagEnteReale;
	}
	
	public String getFlagEnteLombardo() {
		return flagEnteLombardo;
	}
	
	public void setFlagEnteLombardo(String flagEnteLombardo) {
		this.flagEnteLombardo = flagEnteLombardo;
	}
	
	public Date getDataInizioValidita() {
		return dataInizioValidita;
	}

	public void setDataInizioValidita(Date dataInizioValidita) {
		this.dataInizioValidita = dataInizioValidita;
	}

	public Date getDataFineValidita() {
		return dataFineValidita;
	}

	public void setDataFineValidita(Date dataFineValidita) {
		this.dataFineValidita = dataFineValidita;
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
	
	public PianoOrganizzativoDto getUltimoPianoOrganizzativo() {
		return ultimoPianoOrganizzativo;
	}
	
	public void setUltimoPianoOrganizzativo(PianoOrganizzativoDto ultimoPianoOrganizzativo) {
		this.ultimoPianoOrganizzativo = ultimoPianoOrganizzativo;
	}
}