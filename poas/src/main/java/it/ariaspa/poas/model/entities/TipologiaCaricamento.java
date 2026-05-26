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
@Table(name="PS_TIPOLOGIA_CARICAMENTO_T")
public class TipologiaCaricamento implements Serializable {
	private static final long serialVersionUID = 1763569631945825695L;

	@Id
	@Column(name="TIPOLOGIA_CAR_KEY", insertable=true, updatable=false)
	private String key;

	@Column(name="TIPOLOGIA_CAR_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="TIPOLOGIA_CAR_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="TIPOLOGIA_CAR_ORDINE", insertable=true, updatable=true)
	private Integer ordine;
	
	@Column(name="TIPOLOGIA_CAR_FLAG_VISIBLE", insertable=true, updatable=true)
	private String flagVisibile;
	
	@Column(name="TIPOLOGIA_CAR_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="TIPOLOGIA_CAR_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="TIPOLOGIA_CAR_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="TIPOLOGIA_CAR_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="TIPOLOGIA_CAR_KEY", referencedColumnName="CONFIG_REFERENCE_COD", insertable=false, updatable=false)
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
	
	public String getFlagVisibile() {
		return flagVisibile;
	}
	
	public void setFlagVisibile(String flagVisibile) {
		this.flagVisibile = flagVisibile;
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