package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@IdClass(SessionPK.class)
@Table(name="PS_SESSION_WRK")
public class Session implements Serializable {
	private static final long serialVersionUID = 8795338691793171724L;

	@Id
	@Column(name="SESSION_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="SESSION_COD")
	private String codice;
	
	@Column(name="SESSION_USERNAME")
	private String username;
	
	@Column(name="SESSION_DATA_CREAZIONE")
	private Timestamp dataCreazione;
	
	@Column(name="SESSION_FLAG_EXPIRED")
	private String flagExpired;
	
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
	
	public String getUsername() {
		return username;
	}
	
	public void setUsername(String username) {
		this.username = username;
	}
	
	public Timestamp getDataCreazione() {
		return dataCreazione;
	}
	
	public void setDataCreazione(Timestamp dataCreazione) {
		this.dataCreazione = dataCreazione;
	}
	
	public String getFlagExpired() {
		return flagExpired;
	}
	
	public void setFlagExpired(String flagExpired) {
		this.flagExpired = flagExpired;
	}
}