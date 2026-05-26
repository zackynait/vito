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
@Table(name="PS_DOCUMENTO_PROCEDURA_T")
public class DocumentoProcedura implements Serializable {
	private static final long serialVersionUID = 5462154801259442698L;

	@Id
	@Column(name="DP_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="DP_DOCUMENTO_KEY", referencedColumnName="DOCUMENTO_KEY", insertable=true, updatable=true)
	private Documento documento;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="DP_PROCEDURA_KEY", referencedColumnName="PROC_KEY", insertable=true, updatable=true)
	private Procedura procedura;
	
	@Column(name="DP_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="DP_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="DP_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="DP_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public Documento getDocumento() {
		return documento;
	}
	
	public void setDocumento(Documento documento) {
		this.documento = documento;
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