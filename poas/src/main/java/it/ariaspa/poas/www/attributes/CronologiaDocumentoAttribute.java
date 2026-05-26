package it.ariaspa.poas.www.attributes;

import java.io.Serializable;

public class CronologiaDocumentoAttribute implements Serializable {
	private static final long serialVersionUID = -760812214726881235L;

	private String keyTempoFilter;
	private String keyVersioneFilter;
	private String keyTipologiaEnteFilter;
	private String keyEnteFilter;
	private String keyStatoFilter;
	private String keyStatoControlloFilter;
	private String keyPianoOrganizzativo;
	private String uuidControllo;
	
	public String getKeyTempoFilter() {
		return keyTempoFilter;
	}
	
	public void setKeyTempoFilter(String keyTempoFilter) {
		this.keyTempoFilter = keyTempoFilter;
	}
	
	public String getKeyVersioneFilter() {
		return keyVersioneFilter;
	}
	
	public void setKeyVersioneFilter(String keyVersioneFilter) {
		this.keyVersioneFilter = keyVersioneFilter;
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
	
	public String getKeyStatoFilter() {
		return keyStatoFilter;
	}
	
	public void setKeyStatoFilter(String keyStatoFilter) {
		this.keyStatoFilter = keyStatoFilter;
	}
	
	public String getKeyStatoControlloFilter() {
		return keyStatoControlloFilter;
	}
	
	public void setKeyStatoControlloFilter(String keyStatoControlloFilter) {
		this.keyStatoControlloFilter = keyStatoControlloFilter;
	}

	public String getKeyPianoOrganizzativo() {
		return keyPianoOrganizzativo;
	}

	public void setKeyPianoOrganizzativo(String keyPianoOrganizzativo) {
		this.keyPianoOrganizzativo = keyPianoOrganizzativo;
	}

	public String getUuidControllo() {
		return uuidControllo;
	}
	
	public void setUuidControllo(String uuidControllo) {
		this.uuidControllo = uuidControllo;
	}
}