package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import com.fasterxml.jackson.annotation.JsonBackReference;

public class UnitaOrganizzativaFunzioneDto implements Serializable {
	private static final long serialVersionUID = 5725782757569871100L;

	private String key;
	@JsonBackReference
	private UnitaOrganizzativaDto unitaOrganizzativa = new UnitaOrganizzativaDto();
	private FunzioneSourceDto funzioneSource = new FunzioneSourceDto();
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

	public UnitaOrganizzativaDto getUnitaOrganizzativa() {
		return unitaOrganizzativa;
	}
	
	public void setUnitaOrganizzativa(UnitaOrganizzativaDto unitaOrganizzativa) {
		this.unitaOrganizzativa = unitaOrganizzativa;
	}
	
	public FunzioneSourceDto getFunzioneSource() {
		return funzioneSource;
	}
	
	public void setFunzioneSource(FunzioneSourceDto funzioneSource) {
		this.funzioneSource = funzioneSource;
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