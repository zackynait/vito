package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.util.Date;

public class DipartimentoGestionaleSourceDto implements Serializable {
	private static final long serialVersionUID = 8295775124309866427L;

	private String codice;
	private String descrizione;
	private String descrizioneEstesa;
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