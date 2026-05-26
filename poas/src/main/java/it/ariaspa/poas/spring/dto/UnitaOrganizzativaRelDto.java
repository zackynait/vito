package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import com.fasterxml.jackson.annotation.JsonBackReference;

public class UnitaOrganizzativaRelDto implements Serializable {
	private static final long serialVersionUID = -706893233823818885L;

	private String key;
	@JsonBackReference
	private UnitaOrganizzativaDto unitaOrganizzativaLivello1 = new UnitaOrganizzativaDto();
	@JsonBackReference
	private UnitaOrganizzativaDto unitaOrganizzativaLivello2 = new UnitaOrganizzativaDto();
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

	public UnitaOrganizzativaDto getUnitaOrganizzativaLivello1() {
		return unitaOrganizzativaLivello1;
	}
	
	public void setUnitaOrganizzativaLivello1(UnitaOrganizzativaDto unitaOrganizzativaLivello1) {
		this.unitaOrganizzativaLivello1 = unitaOrganizzativaLivello1;
	}
	
	public UnitaOrganizzativaDto getUnitaOrganizzativaLivello2() {
		return unitaOrganizzativaLivello2;
	}

	public void setUnitaOrganizzativaLivello2(UnitaOrganizzativaDto unitaOrganizzativaLivello2) {
		this.unitaOrganizzativaLivello2 = unitaOrganizzativaLivello2;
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