package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="PS_CONTROLLO_T")
public class Controllo implements Serializable {
	private static final long serialVersionUID = -8701813725332137135L;

	@Id
	@Column(name="CTRL_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="CTRL_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="CTRL_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@OneToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumn(name="CTRL_UFFICIO_KEY", referencedColumnName="UFFICIO_KEY", insertable=false, updatable=false)
	private Ufficio ufficio;
	
	@OneToOne(optional=false)
	@JoinColumn(name="CTRL_TIPOLOGIA_CTRL_KEY", referencedColumnName="TIPOLOGIA_CTRL_KEY", insertable=false, updatable=false)
	private TipologiaControllo tipologiaControllo;
	
	@Column(name="CTRL_FLAG_SISTEMA")
	private String flagSistema;
	
	@Column(name="CTRL_FLAG_ACTIVE")
	private String flagAttivo;
	
	@OneToOne(optional=false)
	@JoinColumn(name="CTRL_PROCEDURA_KEY", referencedColumnName="PROC_KEY", insertable=false, updatable=false)
	private Procedura procedura;
	
	@Column(name="CTRL_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="CTRL_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="CTRL_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="CTRL_USER_INS", insertable=true, updatable=false)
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
	
	public Ufficio getUfficio() {
		return ufficio;
	}
	
	public void setUfficio(Ufficio ufficio) {
		this.ufficio = ufficio;
	}
	
	public TipologiaControllo getTipologiaControllo() {
		return tipologiaControllo;
	}
	
	public void setTipologiaControllo(TipologiaControllo tipologiaControllo) {
		this.tipologiaControllo = tipologiaControllo;
	}
	
	public String getFlagSistema() {
		return flagSistema;
	}
	
	public void setFlagSistema(String flagSistema) {
		this.flagSistema = flagSistema;
	}
	
	public String getFlagAttivo() {
		return flagAttivo;
	}
	
	public void setFlagAttivo(String flagAttivo) {
		this.flagAttivo = flagAttivo;
	}
	
	public Procedura getProcedura() {
		return procedura;
	}
	
	public void setProcedura(Procedura procedura) {
		this.procedura = procedura;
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