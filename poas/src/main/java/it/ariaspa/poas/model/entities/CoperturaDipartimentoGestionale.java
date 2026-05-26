package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@IdClass(CoperturaDipartimentoGestionalePK.class)
@Table(name="PS_COPERTURA_DIPGEST_T")
public class CoperturaDipartimentoGestionale implements Serializable {
	private static final long serialVersionUID = -3870480504418344230L;

	@Id
	@Column(name="CDG_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="CDG_RP_KEY", referencedColumnName="RP_KEY", insertable=true, updatable=false)
	private RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="CDG_DIPGEST_KEY", referencedColumnName="DIPGEST_KEY", insertable=true, updatable=false)
	private DipartimentoGestionale dipartimentoGestionale;
	
	@ManyToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumn(name="CDG_TIPO_COPERTURA_KEY", referencedColumnName="TIPOLOGIA_COP_KEY", insertable=true, updatable=true)
	private TipologiaCopertura tipologiaCopertura;
	
	@Column(name="CDG_NOMINATIVO_TITOLARE", insertable=true, updatable=true)
	private String nominativoTitolare;
	
	@Column(name="CDG_CF_TITOLARE", insertable=true, updatable=true)
	private String codiceFiscaleTitolare;
	
	@Column(name="CDG_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="CDG_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="CDG_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="CDG_USER_INS", insertable=true, updatable=false)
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
	
	public DipartimentoGestionale getDipartimentoGestionale() {
		return dipartimentoGestionale;
	}
	
	public void setDipartimentoGestionale(DipartimentoGestionale dipartimentoGestionale) {
		this.dipartimentoGestionale = dipartimentoGestionale;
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