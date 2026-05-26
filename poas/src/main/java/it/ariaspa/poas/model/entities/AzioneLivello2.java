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
@Table(name="PS_AZIONE_LIV2_T")
public class AzioneLivello2 implements Serializable {
	private static final long serialVersionUID = -8464394769401663571L;

	@Id
	@Column(name="ALIV2_KEY", insertable=true, updatable=false)
	private String key;

	@ManyToOne(optional=false)
	@JoinColumn(name="ALIV2_ALIV1_KEY", referencedColumnName="ALIV1_KEY", insertable=true, updatable=false)
	private AzioneLivello1 azioneLivello1;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="ALIV2_TIPOLOGIA_ENTE_KEY", referencedColumnName="TIPOLOGIA_ENTE_KEY", insertable=true, updatable=false)
	private TipologiaEnte tipologiaEnte;
	
	@Column(name="ALIV2_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="ALIV2_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="ALIV2_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="ALIV2_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public AzioneLivello1 getAzioneLivello1() {
		return azioneLivello1;
	}
	
	public void setAzioneLivello1(AzioneLivello1 azioneLivello1) {
		this.azioneLivello1 = azioneLivello1;
	}
	
	public TipologiaEnte getTipologiaEnte() {
		return tipologiaEnte;
	}
	
	public void setTipologiaEnte(TipologiaEnte tipologiaEnte) {
		this.tipologiaEnte = tipologiaEnte;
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