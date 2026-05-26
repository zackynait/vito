package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import com.fasterxml.jackson.annotation.JsonBackReference;

public class DipartimentoFunzionaleFunzioneDto implements Serializable {
	private static final long serialVersionUID = -8537188423259750640L;
	
	private String key;
	@JsonBackReference
	private DipartimentoFunzionaleDto dipartimentoFunzionale = new DipartimentoFunzionaleDto();
	@JsonBackReference
	private FunzioneDto funzione = new FunzioneDto();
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
	
	public FunzioneDto getFunzione() {
		return funzione;
	}
	
	public void setFunzione(FunzioneDto funzione) {
		this.funzione = funzione;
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