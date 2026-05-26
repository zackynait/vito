package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class RilevazioneDto implements Serializable {
	private static final long serialVersionUID = -4174641027950119251L;
	
	private String key;
	private String descrizione;
	private String dataRilevazione;
	private String dataScadenza;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	private String flagUltimaRilevazione;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}
	
	public String getDataRilevazione() {
		return dataRilevazione;
	}
	
	public void setDataRilevazione(String dataRilevazione) {
		this.dataRilevazione = dataRilevazione;
	}
	
	public String getDataScadenza() {
		return dataScadenza;
	}
	
	public void setDataScadenza(String dataScadenza) {
		this.dataScadenza = dataScadenza;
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
	
	public String getFlagUltimaRilevazione() {
		return flagUltimaRilevazione;
	}
	
	public void setFlagUltimaRilevazione(String flagUltimaRilevazione) {
		this.flagUltimaRilevazione = flagUltimaRilevazione;
	}
}