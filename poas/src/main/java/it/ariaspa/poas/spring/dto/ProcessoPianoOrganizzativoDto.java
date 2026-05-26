package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class ProcessoPianoOrganizzativoDto implements Serializable {
	private static final long serialVersionUID = 6611017841524010589L;

	private String key;
	private TempoDto tempo;
	private EnteDto ente;
	private String codiceProcesso;
	private RisultatoDto risultato;
	private String messaggio;
	private Timestamp dataEsecuzione;
	private String utenteEsecutore;

	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public TempoDto getTempo() {
		return tempo;
	}
	
	public void setTempo(TempoDto tempo) {
		this.tempo = tempo;
	}
	
	public EnteDto getEnte() {
		return ente;
	}
	
	public void setEnte(EnteDto ente) {
		this.ente = ente;
	}
	
	public String getCodiceProcesso() {
		return codiceProcesso;
	}

	public void setCodiceProcesso(String codiceProcesso) {
		this.codiceProcesso = codiceProcesso;
	}
	
	public RisultatoDto getRisultato() {
		return risultato;
	}
	
	public void setRisultato(RisultatoDto risultato) {
		this.risultato = risultato;
	}
	
	public String getMessaggio() {
		return messaggio;
	}
	
	public void setMessaggio(String messaggio) {
		this.messaggio = messaggio;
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