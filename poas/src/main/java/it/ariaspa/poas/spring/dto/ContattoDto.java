package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.apache.commons.lang3.StringUtils;

public class ContattoDto implements Serializable {
	private static final long serialVersionUID = -7013196269793016447L;

	private String key;
	private EnteDto ente;
	private String nome;
	private String cognome;
	private String telefono;
	private String email;
	private TipologiaContattoDto tipologiaContatto;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public EnteDto getEnte() {
		return ente;
	}
	
	public void setEnte(EnteDto ente) {
		this.ente = ente;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = StringUtils.upperCase(StringUtils.trimToEmpty(nome));
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = StringUtils.upperCase(StringUtils.trimToEmpty(cognome));
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = StringUtils.deleteWhitespace(telefono);
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = StringUtils.lowerCase(StringUtils.trimToEmpty(email));
	}

	public TipologiaContattoDto getTipologiaContatto() {
		return tipologiaContatto;
	}
	
	public void setTipologiaContatto(TipologiaContattoDto tipologiaContatto) {
		this.tipologiaContatto = tipologiaContatto;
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
}