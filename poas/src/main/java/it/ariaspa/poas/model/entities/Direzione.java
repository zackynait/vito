package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PS_DIREZIONE_T")
public class Direzione implements Serializable {
	private static final long serialVersionUID = -5749114953409907751L;

	@Id
	@Column(name="DIREZIONE_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="DIREZIONE_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="DIREZIONE_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="DIREZIONE_ORDINE", insertable=true, updatable=true)
	private Integer ordine;
	
	@Column(name="DIREZIONE_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="DIREZIONE_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="DIREZIONE_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="DIREZIONE_USER_INS", insertable=true, updatable=false)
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