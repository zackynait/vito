package it.ariaspa.poas.www.attributes;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ReportCopertureAttribute implements Serializable {
	private static final long serialVersionUID = 3971749050819750516L;

	private String keyTempoFilter;
	private String keyRilevazioneFilter;
	private String keyTipologiaEnteFilter;
	private List<String> keysEnteFilter = new ArrayList<>();
	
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
}