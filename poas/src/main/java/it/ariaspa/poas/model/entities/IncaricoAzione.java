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
@Table(name="PS_INCARICO_AZIONE_T")
public class IncaricoAzione implements Serializable {
	private static final long serialVersionUID = -6982890028212771914L;

	@Id
	@Column(name="IA_KEY", insertable=true, updatable=false)
	private String key;

	@ManyToOne(optional=false)
	@JoinColumn(name="IA_INCARICO_KEY", referencedColumnName="INCARICO_KEY", insertable=true, updatable=true)
	private Incarico incarico;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="IA_AZIONE_KEY", referencedColumnName="AZIONE_KEY", insertable=true, updatable=true)
	private Azione azione;
	
	@Column(name="IA_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="IA_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="IA_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="IA_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public Incarico getIncarico() {
		return incarico;
	}

	public void setIncarico(Incarico incarico) {
		this.incarico = incarico;
	}

	public Azione getAzione() {
		return azione;
	}
	
	public void setAzione(Azione azione) {
		this.azione = azione;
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