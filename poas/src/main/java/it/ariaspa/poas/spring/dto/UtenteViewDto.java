package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.Set;

public class UtenteViewDto implements Serializable {
	private static final long serialVersionUID = 6693088480501062468L;
	
	private String key;
	private String username;
	private String codiceFiscale;
	private String nome;
	private String cognome;
	private Set<UtenteRuoloViewDto> utenteRuoli = new LinkedHashSet<>();

	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getCodiceFiscale() {
		return codiceFiscale;
	}

	public void setCodiceFiscale(String codiceFiscale) {
		this.codiceFiscale = codiceFiscale;
	}
	
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}
	
	public Set<UtenteRuoloViewDto> getUtenteRuoli() {
		return utenteRuoli;
	}
	
	public void setUtenteRuoli(Set<UtenteRuoloViewDto> utenteRuoli) {
		this.utenteRuoli = utenteRuoli;
	}
}