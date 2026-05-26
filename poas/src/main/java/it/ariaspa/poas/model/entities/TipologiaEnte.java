package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;

import it.ariaspa.poas.model.generals.fields.EnteField;

@Entity
@Table(name="PS_TIPOLOGIA_ENTE_T")
public class TipologiaEnte implements Serializable {
	private static final long serialVersionUID = 6610411997960577947L;

	@Id
	@Column(name="TIPOLOGIA_ENTE_KEY", insertable=true, updatable=false)
	private String key;

	@Column(name="TIPOLOGIA_ENTE_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="TIPOLOGIA_ENTE_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="TIPOLOGIA_ENTE_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="TIPOLOGIA_ENTE_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="TIPOLOGIA_ENTE_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="TIPOLOGIA_ENTE_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="TIPOLOGIA_ENTE_KEY", referencedColumnName="CONFIG_REFERENCE_COD", insertable=false, updatable=false)
	private Config config;
	
	@OneToMany(fetch=FetchType.LAZY, cascade=CascadeType.ALL, mappedBy=EnteField.FIELD_TIPOLOGIA_ENTE)
	private Set<Ente> enti;
	
	@OneToMany(fetch=FetchType.LAZY, cascade=CascadeType.ALL, targetEntity=Area.class)
	@JoinTable(
		name="PS_AREA_TIPOLOGIA_ENTE_T",
		joinColumns={@JoinColumn(name="ATE_TIPOLOGIA_ENTE_KEY", referencedColumnName="TIPOLOGIA_ENTE_KEY")},
		inverseJoinColumns={@JoinColumn(name="ATE_AREA_KEY", referencedColumnName="AREA_KEY")}
	)
	@OrderBy(value="AREA_DESC ASC")
	private Set<Area> aree;
	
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
	
	public Config getConfig() {
		return config;
	}
	
	public void setConfig(Config config) {
		this.config = config;
	}
	
	public Set<Ente> getEnti() {
		return enti;
	}
	
	public void setEnti(Set<Ente> enti) {
		this.enti = enti;
	}
	
	public Set<Area> getAree() {
		return aree;
	}
	
	public void setAree(Set<Area> aree) {
		this.aree = aree;
	}
}