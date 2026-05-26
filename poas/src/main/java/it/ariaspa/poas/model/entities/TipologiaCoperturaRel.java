package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="PS_TIPOLOGIA_COPERTURA_REL_T")
public class TipologiaCoperturaRel implements Serializable {
	private static final long serialVersionUID = -1586587600453400399L;

	@Id
	@Column(name="TCR_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="TCR_TIPOLOGIA_COPERTURA_KEY", referencedColumnName="TIPOLOGIA_COP_KEY", insertable=true, updatable=true)
	private TipologiaCopertura tipologiaCopertura;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="TCR_CATEGORIA_KEY", referencedColumnName="CATEGORIA_KEY", insertable=true, updatable=true)
	private Categoria categoria;
	
	@Column(name="TCR_FLAG_TIT_ACTIVE", insertable=true, updatable=true)
	private String flagTitolareAttivo;
								
	@Column(name="TCR_DATA_INIZIO_VAL", insertable=true, updatable=true)
	private Date dataInizioValidita;
	
	@Column(name="TCR_DATA_FINE_VAL", insertable=true, updatable=true)
	private Date dataFineValidita;
	
	@Column(name="TCR_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="TCR_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="TCR_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="TCR_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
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
	
	public String getFlagTitolareAttivo() {
		return flagTitolareAttivo;
	}
	
	public void setFlagTitolareAttivo(String flagTitolareAttivo) {
		this.flagTitolareAttivo = flagTitolareAttivo;
	}

	public Date getDataInizioValidita() {
		return dataInizioValidita;
	}

	public void setDataInizioValidita(Date dataInizioValidita) {
		this.dataInizioValidita = dataInizioValidita;
	}

	public Date getDataFineValidita() {
		return dataFineValidita;
	}

	public void setDataFineValidita(Date dataFineValidita) {
		this.dataFineValidita = dataFineValidita;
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