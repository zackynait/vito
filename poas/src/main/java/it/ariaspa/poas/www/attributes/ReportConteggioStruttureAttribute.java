package it.ariaspa.poas.www.attributes;

import java.io.Serializable;

public class ReportConteggioStruttureAttribute implements Serializable {
	private static final long serialVersionUID = -1958686943913751944L;

	private String keyTipologiaAggregazioneFilter;
	private String codiceTipologiaAggregazioneFilter;
	private String keyTempoFilter;
	private String keyEnteFilter;
	private String keyVersioneFilter;
	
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
	
	public String getKeyEnteFilter() {
		return keyEnteFilter;
	}
	
	public void setKeyEnteFilter(String keyEnteFilter) {
		this.keyEnteFilter = keyEnteFilter;
	}
	
	public String getKeyVersioneFilter() {
		return keyVersioneFilter;
	}
	
	public void setKeyVersioneFilter(String keyVersioneFilter) {
		this.keyVersioneFilter = keyVersioneFilter;
	}
}