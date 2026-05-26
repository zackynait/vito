package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class TipologiaRuoloDto implements Serializable {
	private static final long serialVersionUID = -894805165280989436L;

	private String key;
	private String codice;
	private String descrizione;
	private Integer priorita;
	private String flagAmministrativo;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	private ConfigDto config;
	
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
	
	public Integer getPriorita() {
		return priorita;
	}
	
	public void setPriorita(Integer priorita) {
		this.priorita = priorita;
	}
	
	public String getFlagAmministrativo() {
		return flagAmministrativo;
	}
	
	public void setFlagAmministrativo(String flagAmministrativo) {
		this.flagAmministrativo = flagAmministrativo;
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
	
	public ConfigDto getConfig() {
		return config;
	}
	
	public void setConfig(ConfigDto config) {
		this.config = config;
	}
}