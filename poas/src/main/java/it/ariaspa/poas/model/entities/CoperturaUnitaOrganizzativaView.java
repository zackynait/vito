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
@Table(name="PS_COPERTURA_UORG_V")
public class CoperturaUnitaOrganizzativaView implements Serializable {
	private static final long serialVersionUID = -1140423507622144113L;

	@Id
	@Column(name="CUO_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="CUO_RP_KEY", referencedColumnName="RP_KEY", insertable=true, updatable=false)
	private RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo;
	
	@Column(name="CUO_DIPGEST_COD", insertable=true, updatable=true)
	private String codiceDipartimentoGestionale;
	
	@Column(name="CUO_DIPGEST_DESC", insertable=true, updatable=true)
	private String descrizioneDipartimentoGestionale;
	
	@Column(name="CUO_UORG_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="CUO_UORG_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="CUO_PRESIDIO_COD", insertable=true, updatable=false)
	private String codicePresidioSource;
	
	@Column(name="CUO_PRESIDIO_DESC", insertable=true, updatable=false)
	private String descrizionePresidioSource;
	
	@OneToOne(optional=false)
	@JoinColumn(name="CUO_TIPO_STRUTTURA_KEY", referencedColumnName="TIPOLOGIA_STRUTTURA_KEY", insertable=true, updatable=true)
	private TipologiaStruttura tipologiaStruttura;
	
	@Column(name="CUO_DATA_ATTUAZIONE", insertable=true, updatable=true)
	private Date dataAttuazione;
	
	@Column(name="CUO_DATA_TERMINE", insertable=true, updatable=true)
	private Date dataTermine;
	
	@OneToOne(optional=false)
	@JoinColumn(name="CUO_CATEGORIA_KEY", referencedColumnName="CATEGORIA_KEY", insertable=true, updatable=true)
	private Categoria categoria;
	
	@Column(name="CUO_CATEGORIA_ORDINE", insertable=true, updatable=true)
	private Integer categoriaOrdine;
	
	@Column(name="CUO_ORDINE", insertable=true, updatable=true)
	private Integer ordine;
	
	@ManyToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumn(name="CUO_TIPO_COPERTURA_KEY", referencedColumnName="TIPOLOGIA_COP_KEY", insertable=true, updatable=true)
	private TipologiaCopertura tipologiaCopertura;
	
	@Column(name="CUO_NOMINATIVO_TITOLARE", insertable=true, updatable=true)
	private String nominativoTitolare;
	
	@Column(name="CUO_CF_TITOLARE", insertable=true, updatable=true)
	private String codiceFiscaleTitolare;
	
	@Column(name="CUO_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="CUO_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;

	@Column(name="CUO_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="CUO_USER_INS", insertable=true, updatable=false)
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

	public String getCodiceDipartimentoGestionale() {
		return codiceDipartimentoGestionale;
	}

	public void setCodiceDipartimentoGestionale(String codiceDipartimentoGestionale) {
		this.codiceDipartimentoGestionale = codiceDipartimentoGestionale;
	}
	
	public String getDescrizioneDipartimentoGestionale() {
		return descrizioneDipartimentoGestionale;
	}
	
	public void setDescrizioneDipartimentoGestionale(String descrizioneDipartimentoGestionale) {
		this.descrizioneDipartimentoGestionale = descrizioneDipartimentoGestionale;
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
	
	public String getCodicePresidioSource() {
		return codicePresidioSource;
	}

	public void setCodicePresidioSource(String codicePresidioSource) {
		this.codicePresidioSource = codicePresidioSource;
	}
	
	public String getDescrizionePresidioSource() {
		return descrizionePresidioSource;
	}
	
	public void setDescrizionePresidioSource(String descrizionePresidioSource) {
		this.descrizionePresidioSource = descrizionePresidioSource;
	}
	
	public TipologiaStruttura getTipologiaStruttura() {
		return tipologiaStruttura;
	}

	public void setTipologiaStruttura(TipologiaStruttura tipologiaStruttura) {
		this.tipologiaStruttura = tipologiaStruttura;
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

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
	
	public Integer getCategoriaOrdine() {
		return categoriaOrdine;
	}
	
	public void setCategoriaOrdine(Integer categoriaOrdine) {
		this.categoriaOrdine = categoriaOrdine;
	}
	
	public Integer getOrdine() {
		return ordine;
	}

	public void setOrdine(Integer ordine) {
		this.ordine = ordine;
	}

	public TipologiaCopertura getTipologiaCopertura() {
		return tipologiaCopertura;
	}

	public void setTipologiaCopertura(TipologiaCopertura tipologiaCopertura) {
		this.tipologiaCopertura = tipologiaCopertura;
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