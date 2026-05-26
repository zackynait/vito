package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class MenuDto implements Serializable {
	private static final long serialVersionUID = -2127790208588431098L;

	private String key;
	private String codice;
	private String codicePadre;
	private String descrizione;
	private String link;
	private Integer livello;
	private Double ordine;
	private TipologiaMenuDto tipologiaMenu;
	private String icona;
	private String flagAttivo;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	private CategoriaDto categoria;
	private MenuReportDto menuReport;
	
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
	
	public TipologiaMenuDto getTipologiaMenu() {
		return tipologiaMenu;
	}
	
	public void setTipologiaMenu(TipologiaMenuDto tipologiaMenu) {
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
	
	public CategoriaDto getCategoria() {
		return categoria;
	}
	
	public void setCategoria(CategoriaDto categoria) {
		this.categoria = categoria;
	}

	public MenuReportDto getMenuReport() {
		return menuReport;
	}
	
	public void setMenuReport(MenuReportDto menuReport) {
		this.menuReport = menuReport;
	}
}