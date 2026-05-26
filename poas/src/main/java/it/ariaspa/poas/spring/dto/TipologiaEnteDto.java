package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonManagedReference;

public class TipologiaEnteDto implements Serializable {
	private static final long serialVersionUID = 4106803449485971614L;

	private String key;
	private String codice;
	private String descrizione;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	private ConfigDto config;
	@JsonManagedReference
	private Set<EnteDto> enti;
	private Set<DirezioneDto> direzioni;
	private Set<AreaDto> aree;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public String getCodice() {
		return codice;
	}

	public void setCodice(String codice) {
		this.codice = codice;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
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
	
	public ConfigDto getConfig() {
		return config;
	}
	
	public void setConfig(ConfigDto config) {
		this.config = config;
	}
	
	public Set<EnteDto> getEnti() {
		return enti;
	}
	
	public void setEnti(Set<EnteDto> enti) {
		this.enti = enti;
	}
	
	public Set<DirezioneDto> getDirezioni() {
		return direzioni;
	}
	
	public void setDirezioni(Set<DirezioneDto> direzioni) {
		this.direzioni = direzioni;
	}
	
	public Set<AreaDto> getAree() {
		return aree;
	}
	
	public void setAree(Set<AreaDto> aree) {
		this.aree = aree;
	}
}