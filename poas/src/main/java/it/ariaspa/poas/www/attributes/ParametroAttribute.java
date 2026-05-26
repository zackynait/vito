package it.ariaspa.poas.www.attributes;

import java.io.Serializable;

public class ParametroAttribute implements Serializable {
	private static final long serialVersionUID = 6901567581930467016L;

	private String key;
	private String descrizione;
	private String valore;
	private String tipo;
	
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
	
	public String getValore() {
		return valore;
	}
	
	public void setValore(String valore) {
		this.valore = valore;
	}
	
	public String getTipo() {
		return tipo;
	}
	
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
}