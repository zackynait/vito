package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.util.Date;

public class TicketViewDto implements Serializable {
	private static final long serialVersionUID = -1259487515156216113L;

	private String idApplicazione;
	private String idPortale;
	private String codiceIdentificativo;
	private Date dataCreazione;
	private String attributo;
	private String valore;
	
	public String getIdApplicazione() {
		return idApplicazione;
	}

	public void setIdApplicazione(String idApplicazione) {
		this.idApplicazione = idApplicazione;
	}

	public String getIdPortale() {
		return idPortale;
	}

	public void setIdPortale(String idPortale) {
		this.idPortale = idPortale;
	}

	public String getCodiceIdentificativo() {
		return codiceIdentificativo;
	}

	public void setCodiceIdentificativo(String codiceIdentificativo) {
		this.codiceIdentificativo = codiceIdentificativo;
	}

	public Date getDataCreazione() {
		return dataCreazione;
	}

	public void setDataCreazione(Date dataCreazione) {
		this.dataCreazione = dataCreazione;
	}

	public String getAttributo() {
		return attributo;
	}

	public void setAttributo(String attributo) {
		this.attributo = attributo;
	}

	public String getValore() {
		return valore;
	}

	public void setValore(String valore) {
		this.valore = valore;
	}
}