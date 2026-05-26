package it.ariaspa.poas.www.attributes;

import java.io.Serializable;

public class ReportStruttureAccreditamentoAttribute implements Serializable {
	private static final long serialVersionUID = 1041853419842482627L;

	private String keyTempoFilter;
	private String keyTipologiaEnteFilter;
	private String keyEnteFilter;
	
	public String getKeyTempoFilter() {
		return keyTempoFilter;
	}
	
	public void setKeyTempoFilter(String keyTempoFilter) {
		this.keyTempoFilter = keyTempoFilter;
	}
	
	public String getKeyTipologiaEnteFilter() {
		return keyTipologiaEnteFilter;
	}
	
	public void setKeyTipologiaEnteFilter(String keyTipologiaEnteFilter) {
		this.keyTipologiaEnteFilter = keyTipologiaEnteFilter;
	}
	
	public String getKeyEnteFilter() {
		return keyEnteFilter;
	}
	
	public void setKeyEnteFilter(String keyEnteFilter) {
		this.keyEnteFilter = keyEnteFilter;
	}
}