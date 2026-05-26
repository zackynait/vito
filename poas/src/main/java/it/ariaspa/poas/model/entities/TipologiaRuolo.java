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
@Table(name="PS_TIPOLOGIA_RUOLO_T")
public class TipologiaRuolo implements Serializable {
	private static final long serialVersionUID = 8411588225257817106L;

	@Id
	@Column(name="TIPOLOGIA_RUOLO_KEY", insertable=true, updatable=false)
	private String key;

	@Column(name="TIPOLOGIA_RUOLO_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="TIPOLOGIA_RUOLO_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="TIPOLOGIA_RUOLO_PRIORITA", insertable=true, updatable=true)
	private Integer priorita;
	
	@Column(name="TIPOLOGIA_RUOLO_FLAG_AMM", insertable=true, updatable=true)
	private String flagAmministrativo;
	
	@Column(name="TIPOLOGIA_RUOLO_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="TIPOLOGIA_RUOLO_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="TIPOLOGIA_RUOLO_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="TIPOLOGIA_RUOLO_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="TIPOLOGIA_RUOLO_KEY", referencedColumnName="CONFIG_REFERENCE_COD", insertable=false, updatable=false)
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
	
	public Integer getPriorita() {
		return priorita;
	}
	
	public void setPriorita(Integer priorita) {
		this.priorita = priorita;
	}
	
	public String getFlagAmministrativo() {
		return flagAmministrativo;
	}
	
	public void setFlagAmministrativo(String flagAmministrativo) {
		this.flagAmministrativo = flagAmministrativo;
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