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
@Table(name="PS_STATO_REL_T")
public class StatoRel implements Serializable {
	private static final long serialVersionUID = 8641161008909937916L;

	@Id
	@Column(name="SR_KEY", insertable=true, updatable=false)
	private String key;
	
	@OneToOne(optional=false)
	@JoinColumn(name="SR_LIV1_STATO_KEY", referencedColumnName="STATO_KEY", insertable=true, updatable=true)
	private Stato statoLivello1;
	
	@OneToOne(optional=false)
	@JoinColumn(name="SR_LIV2_STATO_KEY", referencedColumnName="STATO_KEY", insertable=true, updatable=true)
	private Stato statoLivello2;
	
	@OneToOne(optional=false)
	@JoinColumn(name="SR_TIPOLOGIA_ENTE_KEY", referencedColumnName="TIPOLOGIA_ENTE_KEY", insertable=true, updatable=true)
	private TipologiaEnte tipologiaEnte;
	
	@Column(name="STATO_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="STATO_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="STATO_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="STATO_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public Stato getStatoLivello1() {
		return statoLivello1;
	}

	public void setStatoLivello1(Stato statoLivello1) {
		this.statoLivello1 = statoLivello1;
	}

	public Stato getStatoLivello2() {
		return statoLivello2;
	}

	public void setStatoLivello2(Stato statoLivello2) {
		this.statoLivello2 = statoLivello2;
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