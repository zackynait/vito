package it.ariaspa.poas.www.attributes;

import java.io.Serializable;

public class ReportConteggioCopertureAttribute implements Serializable {
	private static final long serialVersionUID = -906826247391427870L;

	private String keyTipologiaAggregazioneFilter;
	private String codiceTipologiaAggregazioneFilter;
	private String keyTempoFilter;
	private String keyRilevazioneFilter;
	private String keyEnteFilter;
	
	public String getKeyTipologiaAggregazioneFilter() {
		return keyTipologiaAggregazioneFilter;
	}
	
	public void setKeyTipologiaAggregazioneFilter(String keyTipologiaAggregazioneFilter) {
		this.keyTipologiaAggregazioneFilter = keyTipologiaAggregazioneFilter;
	}
	
	public String getCodiceTipologiaAggregazioneFilter() {
		return codiceTipologiaAggregazioneFilter;
	}
	
	public void setCodiceTipologiaAggregazioneFilter(String codiceTipologiaAggregazioneFilter) {
		this.codiceTipologiaAggregazioneFilter = codiceTipologiaAggregazioneFilter;
	}
	
	public String getKeyTempoFilter() {
		return keyTempoFilter;
	}
	
	public void setKeyTempoFilter(String keyTempoFilter) {
		this.keyTempoFilter = keyTempoFilter;
	}
	
	public String getKeyRilevazioneFilter() {
		return keyRilevazioneFilter;
	}
	
	public void setKeyRilevazioneFilter(String keyRilevazioneFilter) {
		this.keyRilevazioneFilter = keyRilevazioneFilter;
	}
	
	public String getKeyEnteFilter() {
		return keyEnteFilter;
	}
	
	public void setKeyEnteFilter(String keyEnteFilter) {
		this.keyEnteFilter = keyEnteFilter;
	}
}