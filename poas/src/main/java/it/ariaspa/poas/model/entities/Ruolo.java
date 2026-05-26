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
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;

@Entity
@Table(name="PS_RUOLO_T")
public class Ruolo implements Serializable {
	private static final long serialVersionUID = 624107956966176071L;

	@Id
	@Column(name="RUOLO_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="RUOLO_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="RUOLO_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="RUOLO_PROFILER_DESC", insertable=true, updatable=true)
	private String descrizioneProfiler;
	
	@OneToOne(optional=false)
	@JoinColumn(name="RUOLO_TIPOLOGIA_RUOLO_KEY", referencedColumnName="TIPOLOGIA_RUOLO_KEY", insertable=false, updatable=false)
	private TipologiaRuolo tipologiaRuolo;
	
	@Column(name="RUOLO_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="RUOLO_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="RUOLO_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="RUOLO_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	@OneToMany(fetch=FetchType.LAZY, cascade=CascadeType.ALL, targetEntity=Menu.class)
	@JoinTable(
		name="PS_MENU_RUOLO_T",
		joinColumns={@JoinColumn(name="MR_RUOLO_KEY", referencedColumnName="RUOLO_KEY")},
		inverseJoinColumns={@JoinColumn(name="MR_MENU_KEY", referencedColumnName="MENU_KEY")}
	)
	@OrderBy("ordine ASC")
	private Set<Menu> menus;
	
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
	
	public TipologiaRuolo getTipologiaRuolo() {
		return tipologiaRuolo;
	}
	
	public void setTipologiaRuolo(TipologiaRuolo tipologiaRuolo) {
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

	public Set<Menu> getMenus() {
		return menus;
	}
	
	public void setMenus(Set<Menu> menus) {
		this.menus = menus;
	}
}