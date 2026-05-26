package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="PS_CONTATTO_T")
public class Contatto implements Serializable {
	private static final long serialVersionUID = -8685757306882083975L;

	@Id
	@Column(name="CONT_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="CONT_ENTE_KEY", referencedColumnName="ENTE_KEY", insertable=true, updatable=false)
	private Ente ente;
	
	@Column(name="CONT_NOME", insertable=true, updatable=true)
	private String nome;
	
	@Column(name="CONT_COGNOME", insertable=true, updatable=true)
	private String cognome;
	
	@Column(name="CONT_TELEFONO", insertable=true, updatable=true)
	private String telefono;
	
	@Column(name="CONT_EMAIL", insertable=true, updatable=true)
	private String email;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="CONT_TIPO_CONTATTO_KEY", referencedColumnName="TIPOLOGIA_CONT_KEY", insertable=true, updatable=false)
	private TipologiaContatto tipologiaContatto;
	
	@Column(name="CONT_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="CONT_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="CONT_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="CONT_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}

	public Ente getEnte() {
		return ente;
	}
	
	public void setEnte(Ente ente) {
		this.ente = ente;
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

	public TipologiaContatto getTipologiaContatto() {
		return tipologiaContatto;
	}
	
	public void setTipologiaContatto(TipologiaContatto tipologiaContatto) {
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