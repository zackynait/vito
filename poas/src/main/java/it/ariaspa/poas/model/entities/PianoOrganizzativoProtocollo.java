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
@Table(name="PS_POAS_PROTOCOLLO_T")
public class PianoOrganizzativoProtocollo implements Serializable {
	private static final long serialVersionUID = -4413280114076783587L;

	@Id
	@Column(name="PP_KEY", insertable=true, updatable=false)
	private String key;
	
	@OneToOne(optional=false)
	@JoinColumn(name="PP_POAS_KEY", referencedColumnName="POAS_KEY", insertable=true, updatable=false)
	private PianoOrganizzativo pianoOrganizzativo;
	
	@Column(name="PP_UUID", insertable=true, updatable=true)
	private String codiceProcesso;
	
	@Column(name="PP_NUMERO", insertable=true, updatable=true)
	private String numeroProtocollo;
	
	@Column(name="PP_DATA", insertable=true, updatable=true)
	private Timestamp dataEsecuzione;
	
	@Column(name="PP_USER", insertable=true, updatable=true)
	private String utenteEsecutore;

	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}

	public PianoOrganizzativo getPianoOrganizzativo() {
		return pianoOrganizzativo;
	}
	
	public void setPianoOrganizzativo(PianoOrganizzativo pianoOrganizzativo) {
		this.pianoOrganizzativo = pianoOrganizzativo;
	}
	
	public String getCodiceProcesso() {
		return codiceProcesso;
	}

	public void setCodiceProcesso(String codiceProcesso) {
		this.codiceProcesso = codiceProcesso;
	}
	
	public String getNumeroProtocollo() {
		return numeroProtocollo;
	}
	
	public void setNumeroProtocollo(String numeroProtocollo) {
		this.numeroProtocollo = numeroProtocollo;
	}

	public Timestamp getDataEsecuzione() {
		return dataEsecuzione;
	}

	public void setDataEsecuzione(Timestamp dataEsecuzione) {
		this.dataEsecuzione = dataEsecuzione;
	}

	public String getUtenteEsecutore() {
		return utenteEsecutore;
	}

	public void setUtenteEsecutore(String utenteEsecutore) {
		this.utenteEsecutore = utenteEsecutore;
	}
}