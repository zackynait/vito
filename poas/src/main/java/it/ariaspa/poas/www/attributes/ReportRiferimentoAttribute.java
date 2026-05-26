package it.ariaspa.poas.www.attributes;

import java.io.Serializable;

public class ReportRiferimentoAttribute implements Serializable {
	private static final long serialVersionUID = 4793338043270251093L;

	private String keyEnteFilter;
	private String nomeFilter;
	private String cognomeFilter;

	public String getKeyEnteFilter() {
		return keyEnteFilter;
	}
	
	public void setKeyEnteFilter(String keyEnteFilter) {
		this.keyEnteFilter = keyEnteFilter;
	}
	
	public String getNomeFilter() {
		return nomeFilter;
	}

	public void setNomeFilter(String nomeFilter) {
		this.nomeFilter = nomeFilter;
	}

	public String getCognomeFilter() {
		return cognomeFilter;
	}

	public void setCognomeFilter(String cognomeFilter) {
		this.cognomeFilter = cognomeFilter;
	}
}