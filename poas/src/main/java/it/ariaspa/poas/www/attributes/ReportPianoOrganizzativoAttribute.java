package it.ariaspa.poas.www.attributes;

import java.io.Serializable;
import java.util.List;

public class ReportPianoOrganizzativoAttribute implements Serializable {
	private static final long serialVersionUID = -6000848722231597999L;

	private String keyTempoFilter;
	private String keyTipologiaEnteFilter;
	private List<String> keysEnteFilter;
	private String keyVersioneFilter;
	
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
	
	public List<String> getKeysEnteFilter() {
		return keysEnteFilter;
	}
	
	public void setKeysEnteFilter(List<String> keysEnteFilter) {
		this.keysEnteFilter = keysEnteFilter;
	}
	
	public String getKeyVersioneFilter() {
		return keyVersioneFilter;
	}
	
	public void setKeyVersioneFilter(String keyVersioneFilter) {
		this.keyVersioneFilter = keyVersioneFilter;
	}
}