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
@Table(name="PS_AZIONE_REL_T")
public class AzioneRel implements Serializable {
	private static final long serialVersionUID = 7420721016894323181L;

	@Id
	@Column(name="AR_KEY", insertable=true, updatable=false)
	private String key;

	@ManyToOne(optional=false)
	@JoinColumn(name="AR_LIV1_AZIONE_KEY", referencedColumnName="AZIONE_KEY", insertable=true, updatable=true)
	private Azione azioneLivello1;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="AR_LIV2_AZIONE_KEY", referencedColumnName="AZIONE_KEY", insertable=true, updatable=true)
	private Azione azioneLivello2;
	
	@Column(name="AR_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="AR_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="AR_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="AR_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public Azione getAzioneLivello1() {
		return azioneLivello1;
	}

	public void setAzioneLivello1(Azione azioneLivello1) {
		this.azioneLivello1 = azioneLivello1;
	}

	public Azione getAzioneLivello2() {
		return azioneLivello2;
	}

	public void setAzioneLivello2(Azione azioneLivello2) {
		this.azioneLivello2 = azioneLivello2;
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