package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="PS_POAS_DOCUMENTO_T")
public class PianoOrganizzativoDocumento implements Serializable {
	private static final long serialVersionUID = -5423212279334538786L;

	@EmbeddedId
	private PianoOrganizzativoDocumentoPK pianoOrganizzativoDocumentoPK = new PianoOrganizzativoDocumentoPK();
	
	@Column(name="PD_UUID_PROCESSO", insertable=true, updatable=true)
	private String uuidProcesso;
	
	@Column(name="PD_DATA_PROCESSO", nullable=true, insertable=true, updatable=true)
	private Timestamp dataProcesso;
	
	@Column(name="PD_USER_PROCESSO", nullable=true, insertable=true, updatable=true)
	private String utenteProcesso;
	
	@OneToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumn(name="PD_STATO_DOC_KEY", referencedColumnName="STATO_DOC_KEY", nullable=true, insertable=true, updatable=true)
	private StatoDocumento statoDocumento;
	
	@Column(name="PD_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="PD_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="PD_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="PD_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public PianoOrganizzativoDocumentoPK getPianoOrganizzativoDocumentoPK() {
		return pianoOrganizzativoDocumentoPK;
	}
	
	public void setPianoOrganizzativoDocumentoPK(PianoOrganizzativoDocumentoPK pianoOrganizzativoDocumentoPK) {
		this.pianoOrganizzativoDocumentoPK = pianoOrganizzativoDocumentoPK;
	}
	
	@Transient
	public String getKey() {
		return getPianoOrganizzativoDocumentoPK().getKey();
	}
	
	public void setKey(String key) {
		getPianoOrganizzativoDocumentoPK().setKey(key);
	}
	
	@Transient
	public PianoOrganizzativo getPianoOrganizzativo() {
		return getPianoOrganizzativoDocumentoPK().getPianoOrganizzativo();
	}
	
	public void setPianoOrganizzativo(PianoOrganizzativo pianoOrganizzativo) {
		getPianoOrganizzativoDocumentoPK().setPianoOrganizzativo(pianoOrganizzativo);
	}
	
	@Transient
	public Documento getDocumento() {
		return getPianoOrganizzativoDocumentoPK().getDocumento();
	}
	
	public void setDocumento(Documento documento) {
		getPianoOrganizzativoDocumentoPK().setDocumento(documento);
	}
	
	public String getUuidProcesso() {
		return uuidProcesso;
	}

	public void setUuidProcesso(String uuidProcesso) {
		this.uuidProcesso = uuidProcesso;
	}

	public Timestamp getDataProcesso() {
		return dataProcesso;
	}

	public void setDataProcesso(Timestamp dataProcesso) {
		this.dataProcesso = dataProcesso;
	}

	public String getUtenteProcesso() {
		return utenteProcesso;
	}

	public void setUtenteProcesso(String utenteProcesso) {
		this.utenteProcesso = utenteProcesso;
	}
	
	public StatoDocumento getStatoDocumento() {
		return statoDocumento;
	}
	
	public void setStatoDocumento(StatoDocumento statoDocumento) {
		this.statoDocumento = statoDocumento;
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