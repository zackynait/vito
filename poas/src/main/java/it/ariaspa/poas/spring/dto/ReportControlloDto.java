package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class ReportControlloDto implements Serializable {
	private static final long serialVersionUID = -6692880378613955517L;

	private String key;
	private PianoOrganizzativoViewDto pianoOrganizzativo;
	private String codiceProcesso;
	private ControlloDto controllo;
	private String messaggio;
	private String codiceGiustificazione;
	private String descrizioneGiustificazione;
	private EsitoDto esito;
	private Timestamp dataEsecuzione;
	private String utenteEsecutore;

	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}

	public PianoOrganizzativoViewDto getPianoOrganizzativo() {
		return pianoOrganizzativo;
	}
	
	public void setPianoOrganizzativo(PianoOrganizzativoViewDto pianoOrganizzativo) {
		this.pianoOrganizzativo = pianoOrganizzativo;
	}
	
	public String getCodiceProcesso() {
		return codiceProcesso;
	}

	public void setCodiceProcesso(String codiceProcesso) {
		this.codiceProcesso = codiceProcesso;
	}

	public ControlloDto getControllo() {
		return controllo;
	}
	
	public void setControllo(ControlloDto controllo) {
		this.controllo = controllo;
	}
	
	public String getMessaggio() {
		return messaggio;
	}
	
	public void setMessaggio(String messaggio) {
		this.messaggio = messaggio;
	}
	
	public String getCodiceGiustificazione() {
		return codiceGiustificazione;
	}
	
	public void setCodiceGiustificazione(String codiceGiustificazione) {
		this.codiceGiustificazione = codiceGiustificazione;
	}
	
	public String getDescrizioneGiustificazione() {
		return descrizioneGiustificazione;
	}
	
	public void setDescrizioneGiustificazione(String descrizioneGiustificazione) {
		this.descrizioneGiustificazione = descrizioneGiustificazione;
	}
	
	public EsitoDto getEsito() {
		return esito;
	}
	
	public void setEsito(EsitoDto esito) {
		this.esito = esito;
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