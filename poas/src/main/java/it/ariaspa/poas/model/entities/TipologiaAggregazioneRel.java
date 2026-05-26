package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="PS_TIPOLOGIA_AGGREG_REL_T")
public class TipologiaAggregazioneRel implements Serializable {
	private static final long serialVersionUID = 8623152458483582626L;

	@Id
	@Column(name="TAR_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="TAR_TIPOLOGIA_AGG_KEY", referencedColumnName="TIPOLOGIA_AGG_KEY", insertable=true, updatable=false)
	private TipologiaAggregazione tipologiaAggregazione;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="TAR_RUOLO_KEY", referencedColumnName="RUOLO_KEY", insertable=true, updatable=false)
	private Ruolo ruolo;
	
	@Column(name="TAR_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="TAR_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="TAR_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="TAR_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}

	public TipologiaAggregazione getTipologiaAggregazione() {
		return tipologiaAggregazione;
	}
	
	public void setTipologiaAggregazione(TipologiaAggregazione tipologiaAggregazione) {
		this.tipologiaAggregazione = tipologiaAggregazione;
	}
	
	public Ruolo getRuolo() {
		return ruolo;
	}
	
	public void setRuolo(Ruolo ruolo) {
		this.ruolo = ruolo;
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