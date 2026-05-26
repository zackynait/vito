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
@Table(name="PS_DIPARTIMENTO_FUNZ_FUNZ_T")
public class DipartimentoFunzionaleFunzione implements Serializable {
	private static final long serialVersionUID = -1481871277739567278L;

	@Id
	@Column(name="DFF_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="DFF_DIPFUNZ_KEY", referencedColumnName="DIPFUNZ_KEY", insertable=true, updatable=false)
	private DipartimentoFunzionale dipartimentoFunzionale;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="DFF_FUNZ_KEY", referencedColumnName="FUNZ_KEY", insertable=true, updatable=false)
	private Funzione funzione;
	
	@Column(name="DFF_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="DFF_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="DFF_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="DFF_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public DipartimentoFunzionale getDipartimentoFunzionale() {
		return dipartimentoFunzionale;
	}
	
	public void setDipartimentoFunzionale(DipartimentoFunzionale dipartimentoFunzionale) {
		this.dipartimentoFunzionale = dipartimentoFunzionale;
	}
	
	public Funzione getFunzione() {
		return funzione;
	}
	
	public void setFunzione(Funzione funzione) {
		this.funzione = funzione;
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