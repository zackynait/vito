package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

@Immutable
@Entity
@Table(name="PS_COPERTURA_DIP_V")
public class CoperturaDipartimentoView implements Serializable {
	private static final long serialVersionUID = -5896549801048948231L;

	@Id
	@Column(name="CDIP_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="CDIP_RP_KEY", referencedColumnName="RP_KEY", insertable=true, updatable=false)
	private RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo;
	
	@Column(name="CDIP_DIP_COD", insertable=true, updatable=true)
	private String codice;
	
	@Column(name="CDIP_DIP_DESC", insertable=true, updatable=false)
	private String descrizione;
	
	@OneToOne(optional=false)
	@JoinColumn(name="CDIP_DIREZIONE_KEY", referencedColumnName="DIREZIONE_KEY", insertable=true, updatable=true)
	private Direzione direzione;
	
	@Column(name="CDIP_DATA_ATTUAZIONE", insertable=true, updatable=true)
	private Date dataAttuazione;
	
	@Column(name="CDIP_DATA_TERMINE", insertable=true, updatable=true)
	private Date dataTermine;
	
	@ManyToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumn(name="CDIP_TIPO_COPERTURA_KEY", referencedColumnName="TIPOLOGIA_COP_KEY", insertable=true, updatable=true)
	private TipologiaCopertura tipologiaCopertura;
	
	@ManyToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumn(name="CDIP_CATEGORIA_KEY", referencedColumnName="CATEGORIA_KEY", insertable=true, updatable=true)
	private Categoria categoria;
	
	@Column(name="CDIP_NOMINATIVO_TITOLARE", insertable=true, updatable=true)
	private String nominativoTitolare;
	
	@Column(name="CDIP_CF_TITOLARE", insertable=true, updatable=true)
	private String codiceFiscaleTitolare;
	
	@Column(name="CDIP_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="CDIP_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;

	@Column(name="CDIP_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="CDIP_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public RilevazionePianoOrganizzativo getRilevazionePianoOrganizzativo() {
		return rilevazionePianoOrganizzativo;
	}
	
	public void setRilevazionePianoOrganizzativo(RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo) {
		this.rilevazionePianoOrganizzativo = rilevazionePianoOrganizzativo;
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

	public Direzione getDirezione() {
		return direzione;
	}
	
	public void setDirezione(Direzione direzione) {
		this.direzione = direzione;
	}

	public Date getDataAttuazione() {
		return dataAttuazione;
	}

	public void setDataAttuazione(Date dataAttuazione) {
		this.dataAttuazione = dataAttuazione;
	}

	public Date getDataTermine() {
		return dataTermine;
	}

	public void setDataTermine(Date dataTermine) {
		this.dataTermine = dataTermine;
	}

	public TipologiaCopertura getTipologiaCopertura() {
		return tipologiaCopertura;
	}

	public void setTipologiaCopertura(TipologiaCopertura tipologiaCopertura) {
		this.tipologiaCopertura = tipologiaCopertura;
	}
	
	public Categoria getCategoria() {
		return categoria;
	}
	
	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
	
	public String getNominativoTitolare() {
		return nominativoTitolare;
	}

	public void setNominativoTitolare(String nominativoTitolare) {
		this.nominativoTitolare = nominativoTitolare;
	}

	public String getCodiceFiscaleTitolare() {
		return codiceFiscaleTitolare;
	}

	public void setCodiceFiscaleTitolare(String codiceFiscaleTitolare) {
		this.codiceFiscaleTitolare = codiceFiscaleTitolare;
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