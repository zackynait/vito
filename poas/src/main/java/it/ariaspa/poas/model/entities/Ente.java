package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

@Immutable
@Entity
@Table(name="PS_ENTE_T")
public class Ente implements Serializable {
	private static final long serialVersionUID = -4996084637106789509L;

	@Id
	@Column(name="ENTE_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="ENTE_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="ENTE_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@OneToOne(optional=false)
	@JoinColumn(name="ENTE_TIPOLOGIA_ENTE_KEY", referencedColumnName="TIPOLOGIA_ENTE_KEY", insertable=false, updatable=false)
	private TipologiaEnte tipologiaEnte;
	
	@Column(name="ENTE_FLAG_REALE")
	private String flagEnteReale;
	
	@Column(name="ENTE_FLAG_LOMBARDO")
	private String flagEnteLombardo;
	
	@Column(name="ENTE_DATA_INIZIO_VAL")
	private Date dataInizioValidita;
	
	@Column(name="ENTE_DATA_FINE_VAL")
	private Date dataFineValidita;
	
	@Column(name="ENTE_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="ENTE_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="ENTE_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="ENTE_USER_INS", insertable=true, updatable=false)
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
	
	public TipologiaEnte getTipologiaEnte() {
		return tipologiaEnte;
	}
	
	public void setTipologiaEnte(TipologiaEnte tipologiaEnte) {
		this.tipologiaEnte = tipologiaEnte;
	}
	
	public String getFlagEnteReale() {
		return flagEnteReale;
	}
	
	public void setFlagEnteReale(String flagEnteReale) {
		this.flagEnteReale = flagEnteReale;
	}
	
	public String getFlagEnteLombardo() {
		return flagEnteLombardo;
	}
	
	public void setFlagEnteLombardo(String flagEnteLombardo) {
		this.flagEnteLombardo = flagEnteLombardo;
	}
	
	public Date getDataInizioValidita() {
		return dataInizioValidita;
	}

	public void setDataInizioValidita(Date dataInizioValidita) {
		this.dataInizioValidita = dataInizioValidita;
	}

	public Date getDataFineValidita() {
		return dataFineValidita;
	}

	public void setDataFineValidita(Date dataFineValidita) {
		this.dataFineValidita = dataFineValidita;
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