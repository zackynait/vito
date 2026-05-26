package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.util.Date;

public class UnitaOrganizzativaSourceDto implements Serializable {
	private static final long serialVersionUID = -7134099425015931261L;

	private String codice;
	private String descrizione;
	private String descrizioneEstesa;
	private String flagDistretto;
	private String flagDistrettoAfferenza;
	private TipologiaEnteDto tipologiaEnte;
	private Date dataInizioValidita;
	private Date dataFineValidita;
	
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
	
	public String getFlagDistretto() {
		return flagDistretto;
	}
	
	public void setFlagDistretto(String flagDistretto) {
		this.flagDistretto = flagDistretto;
	}
	
	public String getFlagDistrettoAfferenza() {
		return flagDistrettoAfferenza;
	}
	
	public void setFlagDistrettoAfferenza(String flagDistrettoAfferenza) {
		this.flagDistrettoAfferenza = flagDistrettoAfferenza;
	}
	
	public TipologiaEnteDto getTipologiaEnte() {
		return tipologiaEnte;
	}
	
	public void setTipologiaEnte(TipologiaEnteDto tipologiaEnte) {
		this.tipologiaEnte = tipologiaEnte;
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
}