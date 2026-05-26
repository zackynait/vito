package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PS_TIPOLOGIA_CONTROLLO_T")
public class TipologiaControllo implements Serializable {
	private static final long serialVersionUID = 1810248913975492367L;

	@Id
	@Column(name="TIPOLOGIA_CTRL_KEY", insertable=true, updatable=false)
	private String key;

	@Column(name="TIPOLOGIA_CTRL_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="TIPOLOGIA_CTRL_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="TIPOLOGIA_CTRL_PRIORITA", insertable=true, updatable=true)
	private Long priorita;

	@Column(name="TIPOLOGIA_CTRL_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="TIPOLOGIA_CTRL_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="TIPOLOGIA_CTRL_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="TIPOLOGIA_CTRL_USER_INS", insertable=true, updatable=false)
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
	
	public Long getPriorita() {
		return priorita;
	}
	
	public void setPriorita(Long priorita) {
		this.priorita = priorita;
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