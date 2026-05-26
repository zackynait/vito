package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class DipartimentoFunzionaleEnteDto implements Serializable {
	private static final long serialVersionUID = -3174856886913077651L;

	private String key;
	private DipartimentoFunzionaleDto dipartimentoFunzionale = new DipartimentoFunzionaleDto();
	private EnteDto ente = new EnteDto();
	private String flagCapofila;
	private String flagAccettazione;
	private Integer ordine;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public DipartimentoFunzionaleDto getDipartimentoFunzionale() {
		return dipartimentoFunzionale;
	}
	
	public void setDipartimentoFunzionale(DipartimentoFunzionaleDto dipartimentoFunzionale) {
		this.dipartimentoFunzionale = dipartimentoFunzionale;
	}
	
	public EnteDto getEnte() {
		return ente;
	}
	
	public void setEnte(EnteDto ente) {
		this.ente = ente;
	}
	
	public String getFlagCapofila() {
		return flagCapofila;
	}
	
	public void setFlagCapofila(String flagCapofila) {
		this.flagCapofila = flagCapofila;
	}
	
	public String getFlagAccettazione() {
		return flagAccettazione;
	}
	
	public void setFlagAccettazione(String flagAccettazione) {
		this.flagAccettazione = flagAccettazione;
	}
	
	public Integer getOrdine() {
		return ordine;
	}
	
	public void setOrdine(Integer ordine) {
		this.ordine = ordine;
	}
	
	public Timestamp getDataModifica() {
		return dataModifica;
	}

	public void setDataModifica(Timestamp dataModifica) {
		this.dataModifica = dataModifica;
	}

	public String getUtenteModifica() {
		return utenteModifica;
	}

	public void setUtenteModifica(String utenteModifica) {
		this.utenteModifica = utenteModifica;
	}

	public Timestamp getDataInserimento() {
		return dataInserimento;
	}

	public void setDataInserimento(Timestamp dataInserimento) {
		this.dataInserimento = dataInserimento;
	}

	public String getUtenteInserimento() {
		return utenteInserimento;
	}

	public void setUtenteInserimento(String utenteInserimento) {
		this.utenteInserimento = utenteInserimento;
	}
}