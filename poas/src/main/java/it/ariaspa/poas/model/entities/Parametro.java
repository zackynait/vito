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
@Table(name="PS_PARAMETRO_T")
public class Parametro implements Serializable {
	private static final long serialVersionUID = 5657237106018910181L;

	@Id
	@Column(name="PARAM_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="PARAM_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="PARAM_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="PARAM_VALORE", insertable=true, updatable=true)
	private String valore;
	
	@Column(name="PARAM_TIPO", insertable=true, updatable=true)
	private String tipo;
	
	@Column(name="PARAM_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="PARAM_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="PARAM_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="PARAM_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="PARAM_KEY", referencedColumnName="CONFIG_REFERENCE_COD", insertable=false, updatable=false)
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
	
	public String getValore() {
		return valore;
	}
	
	public void setValore(String valore) {
		this.valore = valore;
	}
	
	public String getTipo() {
		return tipo;
	}
	
	public void setTipo(String tipo) {
		this.tipo = tipo;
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