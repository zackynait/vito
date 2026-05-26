package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

public class DocumentoEnteDto implements Serializable {
	private static final long serialVersionUID = -7920183378607932217L;

	private String keyDocumento;
	private List<String> keysEnte = new LinkedList<String>();
	
	public DocumentoEnteDto() {}
	
	public String getKeyDocumento() {
		return keyDocumento;
	}
	
	public void setKeyDocumento(String keyDocumento) {
		this.keyDocumento = keyDocumento;
	}
	
	public List<String> getKeysEnte() {
		return keysEnte;
	}
	
	public void setKeysEnte(List<String> keysEnte) {
		this.keysEnte = keysEnte;
	}
}