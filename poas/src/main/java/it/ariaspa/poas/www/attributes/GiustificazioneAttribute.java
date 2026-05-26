package it.ariaspa.poas.www.attributes;

import java.io.Serializable;

import it.ariaspa.poas.spring.dto.MonitoraggioControlloViewDto;

public class GiustificazioneAttribute implements Serializable {
	private static final long serialVersionUID = 8072440677740545813L;

	private String codiceControlloFilter;
	private String descrizioneControlloFilter;
	private String key;
	private String codiceControllo;
	private String descrizioneControllo;
	private String uuidControllo;
	private String testoErrore;
	private String testoGiustificazione;
	private MonitoraggioControlloViewDto ultimoControllo;
	
	public String getCodiceControlloFilter() {
		return codiceControlloFilter;
	}
	
	public void setCodiceControlloFilter(String codiceControlloFilter) {
		this.codiceControlloFilter = codiceControlloFilter;
	}
	
	public String getDescrizioneControlloFilter() {
		return descrizioneControlloFilter;
	}
	
	public void setDescrizioneControlloFilter(String descrizioneControlloFilter) {
		this.descrizioneControlloFilter = descrizioneControlloFilter;
	}
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public String getCodiceControllo() {
		return codiceControllo;
	}
	
	public void setCodiceControllo(String codiceControllo) {
		this.codiceControllo = codiceControllo;
	}
	
	public String getDescrizioneControllo() {
		return descrizioneControllo;
	}
	
	public void setDescrizioneControllo(String descrizioneControllo) {
		this.descrizioneControllo = descrizioneControllo;
	}
	
	public String getUuidControllo() {
		return uuidControllo;
	}
	
	public void setUuidControllo(String uuidControllo) {
		this.uuidControllo = uuidControllo;
	}
	
	public String getTestoErrore() {
		return testoErrore;
	}

	public void setTestoErrore(String testoErrore) {
		this.testoErrore = testoErrore;
	}

	public String getTestoGiustificazione() {
		return testoGiustificazione;
	}

	public void setTestoGiustificazione(String testoGiustificazione) {
		this.testoGiustificazione = testoGiustificazione;
	}
	
	public MonitoraggioControlloViewDto getUltimoControllo() {
		return ultimoControllo;
	}
	
	public void setUltimoControllo(MonitoraggioControlloViewDto ultimoControllo) {
		this.ultimoControllo = ultimoControllo;
	}
}