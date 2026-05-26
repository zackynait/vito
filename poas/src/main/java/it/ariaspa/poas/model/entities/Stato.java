package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="PS_STATO_T")
public class Stato implements Serializable {
	private static final long serialVersionUID = 2811395593344177761L;

	@Id
	@Column(name="STATO_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="STATO_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="STATO_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="STATO_ORDINE", insertable=true, updatable=true)
	private Integer ordine;
	
	@Column(name="STATO_PRIORITA", insertable=true, updatable=true)
	private Integer priorita;
	
	@Column(name="STATO_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="STATO_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="STATO_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="STATO_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="STATO_KEY", referencedColumnName="CONFIG_REFERENCE_COD", insertable=false, updatable=false)
	private Config config;
	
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
	
	public Integer getPriorita() {
		return priorita;
	}
	
	public void setPriorita(Integer priorita) {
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
	
	public Config getConfig() {
		return config;
	}
	
	public void setConfig(Config config) {
		this.config = config;
	}
}