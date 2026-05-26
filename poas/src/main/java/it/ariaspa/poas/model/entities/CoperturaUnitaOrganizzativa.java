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
@IdClass(CoperturaUnitaOrganizzativaPK.class)
@Table(name="PS_COPERTURA_UORG_T")
public class CoperturaUnitaOrganizzativa implements Serializable {
	private static final long serialVersionUID = -961194349462694937L;

	@Id
	@Column(name="CUO_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="CUO_RP_KEY", referencedColumnName="RP_KEY", insertable=true, updatable=false)
	private RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="CUO_UORG_KEY", referencedColumnName="UORG_KEY", insertable=true, updatable=false)
	private UnitaOrganizzativa unitaOrganizzativa;
	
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
	
	public UnitaOrganizzativa getUnitaOrganizzativa() {
		return unitaOrganizzativa;
	}
	
	public void setUnitaOrganizzativa(UnitaOrganizzativa unitaOrganizzativa) {
		this.unitaOrganizzativa = unitaOrganizzativa;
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