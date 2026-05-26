package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Set;

public class RuoloDto implements Serializable {
	private static final long serialVersionUID = -6334179870834545718L;
	
	private String key;
	private String codice;
	private String descrizione;
	private String descrizioneProfiler;
	private TipologiaRuoloDto tipologiaRuolo;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	private Set<MenuDto> menus;
	private EnteDto enteAttivo;
	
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
	
	public String getDescrizioneProfiler() {
		return descrizioneProfiler;
	}
	
	public void setDescrizioneProfiler(String descrizioneProfiler) {
		this.descrizioneProfiler = descrizioneProfiler;
	}
	
	public TipologiaRuoloDto getTipologiaRuolo() {
		return tipologiaRuolo;
	}
	
	public void setTipologiaRuolo(TipologiaRuoloDto tipologiaRuolo) {
		this.tipologiaRuolo = tipologiaRuolo;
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
	
	public Set<MenuDto> getMenus() {
		return menus;
	}
	
	public void setMenus(Set<MenuDto> menus) {
		this.menus = menus;
	}
	
	public EnteDto getEnteAttivo() {
		return enteAttivo;
	}
	
	public void setEnteAttivo(EnteDto enteAttivo) {
		this.enteAttivo = enteAttivo;
	}
}