package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

@Immutable
@Entity
@Table(name="PS_UTENTE_V")
public class UtenteView implements Serializable {
	private static final long serialVersionUID = 1538337470698617296L;

	@Id
	@Column(name="UTENTE_KEY")
	private String key;
	
	@Column(name="UTENTE_USERNAME")
	private String username;
	
	@Column(name="UTENTE_COD_FISCALE")
	private String codiceFiscale;
	
	@Column(name="UTENTE_NOME")
	private String nome;
	
	@Column(name="UTENTE_COGNOME")
	private String cognome;
	
	@OneToMany(fetch=FetchType.LAZY, cascade=CascadeType.ALL)
	@JoinColumn(name="UR_COD_FISCALE", referencedColumnName="UTENTE_COD_FISCALE", insertable=false, updatable=false)
	private Set<UtenteRuoloView> utenteRuoli = new LinkedHashSet<>();
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
	
	public String getCodiceFiscale() {
		return codiceFiscale;
	}

	public void setCodiceFiscale(String codiceFiscale) {
		this.codiceFiscale = codiceFiscale;
	}
	
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}
	
	public Set<UtenteRuoloView> getUtenteRuoli() {
		return utenteRuoli;
	}
	
	public void setUtenteRuoli(Set<UtenteRuoloView> utenteRuoli) {
		this.utenteRuoli = utenteRuoli;
	}
}