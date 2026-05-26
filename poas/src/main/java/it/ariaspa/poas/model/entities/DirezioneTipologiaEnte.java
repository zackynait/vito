package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="PS_DIREZIONE_TIPOLOGIA_ENTE_T")
public class DirezioneTipologiaEnte implements Serializable {
	private static final long serialVersionUID = -1526537927594343839L;

	@EmbeddedId
	private DirezioneTipologiaEntePK direzioneTipologiaEntePK = new DirezioneTipologiaEntePK();
	
	@Column(name="DTE_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="DTE_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="DTE_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="DTE_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public DirezioneTipologiaEntePK getDirezioneTipologiaEntePK() {
		return direzioneTipologiaEntePK;
	}
	
	public void setDirezioneTipologiaEntePK(DirezioneTipologiaEntePK direzioneTipologiaEntePK) {
		this.direzioneTipologiaEntePK = direzioneTipologiaEntePK;
	}
	
	@Transient
	public String getKey() {
		return getDirezioneTipologiaEntePK().getKey();
	}
	
	public void setKey(String key) {
		getDirezioneTipologiaEntePK().setKey(key);
	}
	
	@Transient
	public Direzione getDirezione() {
		return getDirezioneTipologiaEntePK().getDirezione();
	}
	
	public void setDirezione(Direzione direzione) {
		getDirezioneTipologiaEntePK().setDirezione(direzione);
	}
	
	@Transient
	public TipologiaEnte getTipologiaEnte() {
		return getDirezioneTipologiaEntePK().getTipologiaEnte();
	}
	
	public void setTipologiaEnte(TipologiaEnte tipologiaEnte) {
		getDirezioneTipologiaEntePK().setTipologiaEnte(tipologiaEnte);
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