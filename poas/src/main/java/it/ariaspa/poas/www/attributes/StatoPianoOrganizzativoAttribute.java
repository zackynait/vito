package it.ariaspa.poas.www.attributes;

import java.io.Serializable;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public class StatoPianoOrganizzativoAttribute implements Serializable {
	private static final long serialVersionUID = -73690397210186509L;

	private String keyStatoIniziale;
	private String keyTipologiaEnte;
	private List<String> keysEnte;
	private String keyStatoFinale;
	private String dataApprovazione;
	private String numeroDelibera;
	private MultipartFile documentoDelibera;
	
	public String getKeyStatoIniziale() {
		return keyStatoIniziale;
	}
	
	public void setKeyStatoIniziale(String keyStatoIniziale) {
		this.keyStatoIniziale = keyStatoIniziale;
	}
	
	public String getKeyTipologiaEnte() {
		return keyTipologiaEnte;
	}
	
	public void setKeyTipologiaEnte(String keyTipologiaEnte) {
		this.keyTipologiaEnte = keyTipologiaEnte;
	}
	
	public List<String> getKeysEnte() {
		return keysEnte;
	}
	
	public void setKeysEnte(List<String> keysEnte) {
		this.keysEnte = keysEnte;
	}

	public String getKeyStatoFinale() {
		return keyStatoFinale;
	}
	
	public void setKeyStatoFinale(String keyStatoFinale) {
		this.keyStatoFinale = keyStatoFinale;
	}
	
	public String getDataApprovazione() {
		return dataApprovazione;
	}
	
	public void setDataApprovazione(String dataApprovazione) {
		this.dataApprovazione = dataApprovazione;
	}
	
	public String getNumeroDelibera() {
		return numeroDelibera;
	}
	
	public void setNumeroDelibera(String numeroDelibera) {
		this.numeroDelibera = numeroDelibera;
	}
	
	public void setDocumentoDelibera(MultipartFile documentoDelibera) {
		this.documentoDelibera = documentoDelibera;
	}
	
	public MultipartFile getDocumentoDelibera() {
		return documentoDelibera;
	}
}