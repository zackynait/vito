package it.ariaspa.poas.www.attributes;

import java.io.Serializable;

import it.ariaspa.poas.spring.dto.DocumentoEnteDto;

public class CreaPianoOrganizzativoAttribute implements Serializable {
	private static final long serialVersionUID = -6869619267032608492L;

	private Integer scelta;
	private Boolean flagPoasSemplificato = false;
	private String periodoDa;
	private String periodoA;
	private String keyTempo;
	private String dataInizioValidita;
	private String dataFineValidita;
	private String dataInizioProtocollazione;
	private String dataFineProtocollazione;
	private DocumentoEnteDto[] documentoEnti;
	
	public Integer getScelta() {
		return scelta;
	}
	
	public void setScelta(Integer scelta) {
		this.scelta = scelta;
	}
	
	public String getPeriodoDa() {
		return periodoDa;
	}
	
	public void setPeriodoDa(String periodoDa) {
		this.periodoDa = periodoDa;
	}
	
	public String getPeriodoA() {
		return periodoA;
	}
	
	public void setPeriodoA(String periodoA) {
		this.periodoA = periodoA;
	}
	
	public String getKeyTempo() {
		return keyTempo;
	}
	
	public void setKeyTempo(String keyTempo) {
		this.keyTempo = keyTempo;
	}
	
	public String getDataInizioValidita() {
		return dataInizioValidita;
	}
	
	public void setDataInizioValidita(String dataInizioValidita) {
		this.dataInizioValidita = dataInizioValidita;
	}
	
	public String getDataFineValidita() {
		return dataFineValidita;
	}
	
	public void setDataFineValidita(String dataFineValidita) {
		this.dataFineValidita = dataFineValidita;
	}
	
	public String getDataInizioProtocollazione() {
		return dataInizioProtocollazione;
	}
	
	public void setDataInizioProtocollazione(String dataInizioProtocollazione) {
		this.dataInizioProtocollazione = dataInizioProtocollazione;
	}
	
	public String getDataFineProtocollazione() {
		return dataFineProtocollazione;
	}
	
	public void setDataFineProtocollazione(String dataFineProtocollazione) {
		this.dataFineProtocollazione = dataFineProtocollazione;
	}
	
	public Boolean getFlagPoasSemplificato() {
		return flagPoasSemplificato;
	}
	
	public void setFlagPoasSemplificato(Boolean flagPoasSemplificato) {
		this.flagPoasSemplificato = flagPoasSemplificato;
	}
	
	public DocumentoEnteDto[] getDocumentoEnti() {
		return documentoEnti;
	}
	
	public void setDocumentoEnti(DocumentoEnteDto[] documentoEnti) {
		this.documentoEnti = documentoEnti;
	}
}