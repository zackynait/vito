package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PS_UFFICIO_T")
public class Ufficio implements Serializable {
	private static final long serialVersionUID = 2017186481925961560L;

	@Id
	@Column(name="UFFICIO_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="UFFICIO_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="UFFICIO_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="UFFICIO_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="UFFICIO_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="UFFICIO_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="UFFICIO_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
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