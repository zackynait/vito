package it.ariaspa.poas.www.attributes;

import java.io.Serializable;

public class RiferimentoAttribute implements Serializable {
	private static final long serialVersionUID = 5216760045175843525L;

	private String nomeFilter;
	private String cognomeFilter;
	private String key;
	private String nome;
	private String cognome;
	private String telefono;
	private String email;
	
	public String getNomeFilter() {
		return nomeFilter;
	}
	
	public void setNomeFilter(String nomeFilter) {
		this.nomeFilter = nomeFilter;
	}
	
	public String getCognomeFilter() {
		return cognomeFilter;
	}
	
	public void setCognomeFilter(String cognomeFilter) {
		this.cognomeFilter = cognomeFilter;
	}
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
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

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}