package it.ariaspa.poas.www.attributes;

import java.io.Serializable;

import it.ariaspa.poas.spring.dto.PianoOrganizzativoDto;
import it.ariaspa.poas.spring.dto.RilevazioneDto;
import it.ariaspa.poas.spring.dto.StatoRilevazioneDto;

public class RilevazionePianoOrganizzativoAttribute implements Serializable {
	private static final long serialVersionUID = -2413976268309622302L;

	private String keyTempoFilter;
	private String keyEnteFilter;
	private String keyRilevazioneFilter;
	private String keyStatoRilevazioneFilter;
	private String key;
	private PianoOrganizzativoDto pianoOrganizzativo;
	private RilevazioneDto rilevazione;
	private String dataScadenza;
	private StatoRilevazioneDto statoRilevazione;
	private String flagCoperturaStatoAttivo;
	private String flagMonitoraggioStatoAttivo;
	
	public String getKeyTempoFilter() {
		return keyTempoFilter;
	}

	public void setKeyTempoFilter(String keyTempoFilter) {
		this.keyTempoFilter = keyTempoFilter;
	}

	public String getKeyEnteFilter() {
		return keyEnteFilter;
	}

	public void setKeyEnteFilter(String keyEnteFilter) {
		this.keyEnteFilter = keyEnteFilter;
	}

	public String getKeyRilevazioneFilter() {
		return keyRilevazioneFilter;
	}

	public void setKeyRilevazioneFilter(String keyRilevazioneFilter) {
		this.keyRilevazioneFilter = keyRilevazioneFilter;
	}

	public String getKeyStatoRilevazioneFilter() {
		return keyStatoRilevazioneFilter;
	}

	public void setKeyStatoRilevazioneFilter(String keyStatoRilevazioneFilter) {
		this.keyStatoRilevazioneFilter = keyStatoRilevazioneFilter;
	}
	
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