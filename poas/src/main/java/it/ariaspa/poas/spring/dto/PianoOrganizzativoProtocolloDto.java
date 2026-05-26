package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import com.fasterxml.jackson.annotation.JsonBackReference;

public class PianoOrganizzativoProtocolloDto implements Serializable {
	private static final long serialVersionUID = -4847798760397931714L;

	private String key;
	@JsonBackReference
	private PianoOrganizzativoDto pianoOrganizzativo;
	private String codiceProcesso;
	private String numeroProtocollo;
	private Timestamp dataEsecuzione;
	private String utenteEsecutore;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}

	public PianoOrganizzativoDto getPianoOrganizzativo() {
		return pianoOrganizzativo;
	}
	
	public void setPianoOrganizzativo(PianoOrganizzativoDto pianoOrganizzativo) {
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