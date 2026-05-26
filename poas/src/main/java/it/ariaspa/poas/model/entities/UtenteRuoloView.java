package it.ariaspa.poas.model.entities;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

@Immutable
@Entity
@Table(name="PS_UTENTE_RUOLO_V")
public class UtenteRuoloView implements Serializable {
	private static final long serialVersionUID = 6262483431287292013L;

	@Id
	@Column(name="UR_KEY")
	private String key;
	
	@Column(name="UR_COD_FISCALE")
	private String codiceFiscale;
	
	@Column(name="UR_ENTE_COD")
	private String codiceEnte;
	
	@OneToOne(optional=false, fetch=FetchType.LAZY, cascade=CascadeType.ALL)
	@JoinColumn(name="UR_RUOLO_COD", referencedColumnName="RUOLO_COD", insertable=false, updatable=false)
	private Ruolo ruolo;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public String getCodiceFiscale() {
		return codiceFiscale;
	}
	
	public void setCodiceFiscale(String codiceFiscale) {
		this.codiceFiscale = codiceFiscale;
	}
	
	public String getCodiceEnte() {
		return codiceEnte;
	}
	
	public void setCodiceEnte(String codiceEnte) {
		this.codiceEnte = codiceEnte;
	}
	
	public Ruolo getRuolo() {
		return ruolo;
	}
	
	public void setRuolo(Ruolo ruolo) {
		this.ruolo = ruolo;
	}
}