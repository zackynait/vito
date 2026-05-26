package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Where;

import it.ariaspa.poas.model.generals.fields.MenuReportField;

@Entity
@Table(name="PS_MENU_T")
@Where(clause="MENU_FLAG_ACTIVE='Y'")
public class Menu implements Serializable {
	private static final long serialVersionUID = 855959760138615821L;

	@Id
	@Column(name="MENU_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="MENU_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="MENU_PARENT_COD", insertable=true, updatable=false)
	private String codicePadre;
	
	@Column(name="MENU_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="MENU_LINK", insertable=true, updatable=true)
	private String link;
	
	@Column(name="MENU_LEVEL", insertable=true, updatable=true)
	private Integer livello;
	
	@Column(name="MENU_ORDINE", insertable=true, updatable=true)
	private Double ordine;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="MENU_TIPOLOGIA_KEY", referencedColumnName="TIPOLOGIA_MENU_KEY", insertable=true, updatable=true)
	private TipologiaMenu tipologiaMenu;
	
	@Column(name="MENU_ICONA", insertable=true, updatable=true)
	private String icona;
	
	@Column(name="MENU_FLAG_ACTIVE", insertable=true, updatable=true)
	private String flagAttivo;
	
	@Column(name="MENU_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="MENU_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="MENU_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="MENU_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	@OneToOne(optional=true, fetch=FetchType.LAZY, cascade=CascadeType.ALL, targetEntity=Categoria.class)
	@JoinTable(
		name="PS_MENU_CATEGORIA_T",
		joinColumns={@JoinColumn(name="MC_MENU_KEY", referencedColumnName="MENU_KEY")},
		inverseJoinColumns={@JoinColumn(name="MC_CATEGORIA_KEY", referencedColumnName="CATEGORIA_KEY")}
	)
	private Categoria categoria;
	
	@OneToOne(fetch=FetchType.LAZY, cascade=CascadeType.ALL, mappedBy=MenuReportField.FIELD_MENU)
	private MenuReport menuReport;
	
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

	public String getCodicePadre() {
		return codicePadre;
	}

	public void setCodicePadre(String codicePadre) {
		this.codicePadre = codicePadre;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}

	public Integer getLivello() {
		return livello;
	}

	public void setLivello(Integer livello) {
		this.livello = livello;
	}

	public Double getOrdine() {
		return ordine;
	}

	public void setOrdine(Double ordine) {
		this.ordine = ordine;
	}
	
	public TipologiaMenu getTipologiaMenu() {
		return tipologiaMenu;
	}
	
	public void setTipologiaMenu(TipologiaMenu tipologiaMenu) {
		this.tipologiaMenu = tipologiaMenu;
	}

	public String getIcona() {
		return icona;
	}

	public void setIcona(String icona) {
		this.icona = icona;
	}

	public String getFlagAttivo() {
		return flagAttivo;
	}

	public void setFlagAttivo(String flagAttivo) {
		this.flagAttivo = flagAttivo;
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
	
	public Categoria getCategoria() {
		return categoria;
	}
	
	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public MenuReport getMenuReport() {
		return menuReport;
	}
	
	public void setMenuReport(MenuReport menuReport) {
		this.menuReport = menuReport;
	}
}