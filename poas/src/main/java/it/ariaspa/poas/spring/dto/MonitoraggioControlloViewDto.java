package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import com.fasterxml.jackson.annotation.JsonBackReference;

public class MonitoraggioControlloViewDto implements Serializable {
	private static final long serialVersionUID = 2026600322161531808L;

	private String key;
	@JsonBackReference
	private PianoOrganizzativoDto pianoOrganizzativo;
	private String codiceProcesso;
	private String ultimoCodiceProcesso;
	private String flagUltimoControllo;
	private StatoControlloDto statoControllo;
	private Integer numeroErroriPresenti;
	private Integer numeroGiustificazioniPresenti;
	private Timestamp dataEsecuzione;
	private String utenteEsecutore;
	private Boolean flagProtocollazioneAttiva;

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
	
	public String getUltimoCodiceProcesso() {
		return ultimoCodiceProcesso;
	}

	public void setUltimoCodiceProcesso(String ultimoCodiceProcesso) {
		this.ultimoCodiceProcesso = ultimoCodiceProcesso;
	}

	public String getFlagUltimoControllo() {
		return flagUltimoControllo;
	}

	public void setFlagUltimoControllo(String flagUltimoControllo) {
		this.flagUltimoControllo = flagUltimoControllo;
	}

	public StatoControlloDto getStatoControllo() {
		return statoControllo;
	}

	public void setStatoControllo(StatoControlloDto statoControllo) {
		this.statoControllo = statoControllo;
	}

	public Integer getNumeroErroriPresenti() {
		return numeroErroriPresenti;
	}
	
	public void setNumeroErroriPresenti(Integer numeroErroriPresenti) {
		this.numeroErroriPresenti = numeroErroriPresenti;
	}
	
	public Integer getNumeroGiustificazioniPresenti() {
		return numeroGiustificazioniPresenti;
	}
	
	public void setNumeroGiustificazioniPresenti(Integer numeroGiustificazioniPresenti) {
		this.numeroGiustificazioniPresenti = numeroGiustificazioniPresenti;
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
	
	public Boolean getFlagProtocollazioneAttiva() {
		return flagProtocollazioneAttiva;
	}
	
	public void setFlagProtocollazioneAttiva(Boolean flagProtocollazioneAttiva) {
		this.flagProtocollazioneAttiva = flagProtocollazioneAttiva;
	}
}