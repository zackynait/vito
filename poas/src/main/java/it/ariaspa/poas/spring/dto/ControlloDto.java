package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class ControlloDto implements Serializable {
	private static final long serialVersionUID = -6529592974687325215L;

	private String key;
	private String codice;
	private String descrizione;
	private UfficioDto ufficio;
	private TipologiaControlloDto tipologiaControllo;
	private String flagSistema;
	private String flagAttivo;
	private ProceduraDto procedura;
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
	
	public UfficioDto getUfficio() {
		return ufficio;
	}
	
	public void setUfficio(UfficioDto ufficio) {
		this.ufficio = ufficio;
	}
	
	public TipologiaControlloDto getTipologiaControllo() {
		return tipologiaControllo;
	}
	
	public void setTipologiaControllo(TipologiaControlloDto tipologiaControllo) {
		this.tipologiaControllo = tipologiaControllo;
	}
	
	public String getFlagSistema() {
		return flagSistema;
	}
	
	public void setFlagSistema(String flagSistema) {
		this.flagSistema = flagSistema;
	}
	
	public String getFlagAttivo() {
		return flagAttivo;
	}
	
	public void setFlagAttivo(String flagAttivo) {
		this.flagAttivo = flagAttivo;
	}
	
	public ProceduraDto getProcedura() {
		return procedura;
	}
	
	public void setProcedura(ProceduraDto procedura) {
		this.procedura = procedura;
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