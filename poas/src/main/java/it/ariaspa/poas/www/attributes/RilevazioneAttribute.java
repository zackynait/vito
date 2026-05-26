package it.ariaspa.poas.www.attributes;

import java.io.Serializable;

public class RilevazioneAttribute implements Serializable {
	private static final long serialVersionUID = 3563036956739145745L;

	private String key;
	private String descrizione;
	private String dataRilevazione;
	private String dataScadenza;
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
	
	public String getFlagUltimaRilevazione() {
		return flagUltimaRilevazione;
	}
	
	public void setFlagUltimaRilevazione(String flagUltimaRilevazione) {
		this.flagUltimaRilevazione = flagUltimaRilevazione;
	}
}