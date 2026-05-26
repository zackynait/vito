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
@Table(name="PS_DOCUMENTO_RUOLO_T")
public class DocumentoRuolo implements Serializable {
	private static final long serialVersionUID = 7795421518889121177L;

	@Id
	@Column(name="DR_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="DR_DOCUMENTO_KEY", referencedColumnName="DOCUMENTO_KEY", insertable=true, updatable=true)
	private Documento documento;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="DR_RUOLO_KEY", referencedColumnName="RUOLO_KEY", insertable=true, updatable=true)
	private Ruolo ruolo;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="DR_PERMESSO_KEY", referencedColumnName="PERMESSO_KEY", insertable=true, updatable=true)
	private Permesso permesso;
	
	@Column(name="DR_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="DR_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="DR_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="DR_USER_INS", insertable=true, updatable=false)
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
	
	public Ruolo getRuolo() {
		return ruolo;
	}
	
	public void setRuolo(Ruolo ruolo) {
		this.ruolo = ruolo;
	}
	
	public Permesso getPermesso() {
		return permesso;
	}
	
	public void setPermesso(Permesso permesso) {
		this.permesso = permesso;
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