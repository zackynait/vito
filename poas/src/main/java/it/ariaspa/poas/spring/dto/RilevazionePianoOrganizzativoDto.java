package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class RilevazionePianoOrganizzativoDto implements Serializable {
	private static final long serialVersionUID = -8697713739731944478L;

	private String key;
	private PianoOrganizzativoDto pianoOrganizzativo;
	private RilevazioneDto rilevazione;
	private String dataScadenza;
	private StatoRilevazioneDto statoRilevazione;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	private String flagCoperturaStatoAttivo;
	private String flagMonitoraggioStatoAttivo;
	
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

	public RilevazioneDto getRilevazione() {
		return rilevazione;
	}
	
	public void setRilevazione(RilevazioneDto rilevazione) {
		this.rilevazione = rilevazione;
	}
	
	public String getDataScadenza() {
		return dataScadenza;
	}
	
	public void setDataScadenza(String dataScadenza) {
		this.dataScadenza = dataScadenza;
	}
	
	public StatoRilevazioneDto getStatoRilevazione() {
		return statoRilevazione;
	}
	
	public void setStatoRilevazione(StatoRilevazioneDto statoRilevazione) {
		this.statoRilevazione = statoRilevazione;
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
	
	public String getFlagCoperturaStatoAttivo() {
		return flagCoperturaStatoAttivo;
	}
	
	public void setFlagCoperturaStatoAttivo(String flagCoperturaStatoAttivo) {
		this.flagCoperturaStatoAttivo = flagCoperturaStatoAttivo;
	}
	
	public String getFlagMonitoraggioStatoAttivo() {
		return flagMonitoraggioStatoAttivo;
	}
	
	public void setFlagMonitoraggioStatoAttivo(String flagMonitoraggioStatoAttivo) {
		this.flagMonitoraggioStatoAttivo = flagMonitoraggioStatoAttivo;
	}
}