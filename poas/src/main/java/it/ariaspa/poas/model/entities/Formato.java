package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PS_FORMATO_T")
public class Formato implements Serializable {
	private static final long serialVersionUID = -6315782088760996030L;

	@Id
	@Column(name="FORMATO_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="FORMATO_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="FORMATO_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="FORMATO_ORDINE", insertable=true, updatable=true)
	private Integer ordine;
	
	@Column(name="FORMATO_ESTENSIONE", insertable=true, updatable=true)
	private String estensione;
	
	@Column(name="FORMATO_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="FORMATO_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="FORMATO_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="FORMATO_USER_INS", insertable=true, updatable=false)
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
	
	public Integer getOrdine() {
		return ordine;
	}
	
	public void setOrdine(Integer ordine) {
		this.ordine = ordine;
	}
	
	public String getEstensione() {
		return estensione;
	}
	
	public void setEstensione(String estensione) {
		this.estensione = estensione;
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