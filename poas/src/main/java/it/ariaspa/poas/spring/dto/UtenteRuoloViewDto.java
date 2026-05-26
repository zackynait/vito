package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

public class UtenteRuoloViewDto implements Serializable {
	private static final long serialVersionUID = -2455063554926826847L;
	
	private String key;
	private String codiceFiscale;
	private String codiceEnte;
	private RuoloDto ruolo;
	private Boolean flagAttivo;
	private List<String> endpointsAttivi = new LinkedList<>();
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public String getCodiceFiscale() {
		return codiceFiscale;
	}
	
	public void setCodiceFiscale(String codiceFiscale) {
		this.codiceFiscale = codiceFiscale;
	}
	
	public String getCodiceEnte() {
		return codiceEnte;
	}
	
	public void setCodiceEnte(String codiceEnte) {
		this.codiceEnte = codiceEnte;
	}
	
	public RuoloDto getRuolo() {
		return ruolo;
	}
	
	public void setRuolo(RuoloDto ruolo) {
		this.ruolo = ruolo;
	}
	
	public Boolean getFlagAttivo() {
		return flagAttivo;
	}
	
	public void setFlagAttivo(Boolean flagAttivo) {
		this.flagAttivo = flagAttivo;
	}
	
	public List<String> getEndpointsAttivi() {
		return endpointsAttivi;
	}
	
	public void setEndpointsAttivi(List<String> endpointsAttivi) {
		this.endpointsAttivi = endpointsAttivi;
	}
}