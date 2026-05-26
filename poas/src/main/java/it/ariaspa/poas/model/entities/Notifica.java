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

import org.hibernate.annotations.Type;

@Entity
@Table(name="PS_NOTIFICA_T")
public class Notifica implements Serializable {
	private static final long serialVersionUID = 2231422865040996120L;

	@Id
	@Column(name="NOTIFICA_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="NOTIFICA_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="NOTIFICA_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="NOTIFICA_FROM", insertable=true, updatable=true)
	private String mittente;
	
	@Column(name="NOTIFICA_TO", insertable=true, updatable=true)
	private String destinatari;
	
	@Column(name="NOTIFICA_CC", insertable=true, updatable=true)
	private String destinatariCC;
	
	@Column(name="NOTIFICA_CCN", insertable=true, updatable=true)
	private String destinatariCCN;
	
	@Column(name="NOTIFICA_OGGETTO", insertable=true, updatable=true)
	private String oggetto;

	@Type(type="org.hibernate.type.StringType")
	@Column(name="NOTIFICA_TESTO", insertable=true, updatable=true)
	private String testo;
	
	@Column(name="NOTIFICA_FLAG_ACTIVE", insertable=true, updatable=true)
	private String flagAttivo;
	
	@Column(name="NOTIFICA_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="NOTIFICA_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="NOTIFICA_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="NOTIFICA_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="NOTIFICA_KEY", referencedColumnName="CONFIG_REFERENCE_COD", insertable=false, updatable=false)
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
	
	public String getMittente() {
		return mittente;
	}

	public void setMittente(String mittente) {
		this.mittente = mittente;
	}

	public String getDestinatari() {
		return destinatari;
	}

	public void setDestinatari(String destinatari) {
		this.destinatari = destinatari;
	}

	public String getDestinatariCC() {
		return destinatariCC;
	}

	public void setDestinatariCC(String destinatariCC) {
		this.destinatariCC = destinatariCC;
	}

	public String getDestinatariCCN() {
		return destinatariCCN;
	}

	public void setDestinatariCCN(String destinatariCCN) {
		this.destinatariCCN = destinatariCCN;
	}

	public String getOggetto() {
		return oggetto;
	}

	public void setOggetto(String oggetto) {
		this.oggetto = oggetto;
	}

	public String getTesto() {
		return testo;
	}

	public void setTesto(String testo) {
		this.testo = testo;
	}

	public String getFlagAttivo() {
		return flagAttivo;
	}

	public void setFlagAttivo(String flagAttivo) {
		this.flagAttivo = flagAttivo;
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