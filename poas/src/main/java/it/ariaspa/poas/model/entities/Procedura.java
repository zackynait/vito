package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="PS_PROCEDURA_T")
public class Procedura implements Serializable {
	private static final long serialVersionUID = 2579366582276553394L;

	@Id
	@Column(name="PROC_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="PROC_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="PROC_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="PROC_INCLUDE", insertable=true, updatable=true)
	private String include;
	
	@Column(name="PROC_MACRO", insertable=true, updatable=true)
	private String macro;
	
	@Column(name="PROC_LINK", insertable=true, updatable=true)
	private String link;
	
	@OneToOne(optional=false)
	@JoinColumn(name="PROC_ENVIROMENT_KEY", referencedColumnName="ENVIROMENT_KEY", insertable=false, updatable=false)
	private Enviroment enviroment;
	
	@Column(name="PROC_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="PROC_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="PROC_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="PROC_USER_INS", insertable=true, updatable=false)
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
	
	public String getInclude() {
		return include;
	}
	
	public void setInclude(String include) {
		this.include = include;
	}
	
	public String getMacro() {
		return macro;
	}
	
	public void setMacro(String macro) {
		this.macro = macro;
	}
	
	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}

	public Enviroment getEnviroment() {
		return enviroment;
	}

	public void setEnviroment(Enviroment enviroment) {
		this.enviroment = enviroment;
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