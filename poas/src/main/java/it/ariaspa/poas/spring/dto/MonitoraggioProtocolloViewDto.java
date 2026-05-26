package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class MonitoraggioProtocolloViewDto implements Serializable {
	private static final long serialVersionUID = -393951814518229872L;

	private String key;
	private PianoOrganizzativoDto pianoOrganizzativo;
	private String codiceProcesso;
	private MonitoraggioControlloViewDto ultimoMonitoraggioControllo;
	private Integer ordine;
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
	
	public MonitoraggioControlloViewDto getUltimoMonitoraggioControllo() {
		return ultimoMonitoraggioControllo;
	}
	
	public void setUltimoMonitoraggioControllo(MonitoraggioControlloViewDto ultimoMonitoraggioControllo) {
		this.ultimoMonitoraggioControllo = ultimoMonitoraggioControllo;
	}
	
	public Integer getOrdine() {
		return ordine;
	}
	
	public void setOrdine(Integer ordine) {
		this.ordine = ordine;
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