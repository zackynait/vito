package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="PS_TIPOLOGIA_STRUTTURA_REL_T")
public class TipologiaStrutturaRel implements Serializable {
	private static final long serialVersionUID = 4506455786827114406L;

	@Id
	@Column(name="TSR_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="TSR_CATEGORIA_KEY", referencedColumnName="CATEGORIA_KEY", insertable=true, updatable=true)
	private Categoria categoria;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="TSR_TIPOLOGIA_ENTE_KEY", referencedColumnName="TIPOLOGIA_ENTE_KEY", insertable=true, updatable=true)
	private TipologiaEnte tipologiaEnte;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="TSR_TIPOLOGIA_STRUTTURA_KEY", referencedColumnName="TIPOLOGIA_STRUTTURA_KEY", insertable=true, updatable=true)
	private TipologiaStruttura tipologiaStruttura;
	
	@Column(name="TSR_FLAG_DISTRETTO_AFF", insertable=true, updatable=true)
	private String flagDistrettoAfferenza;
	
	@Column(name="TSR_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="TSR_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="TSR_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="TSR_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public Categoria getCategoria() {
		return categoria;
	}
	
	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
	
	public TipologiaEnte getTipologiaEnte() {
		return tipologiaEnte;
	}
	
	public void setTipologiaEnte(TipologiaEnte tipologiaEnte) {
		this.tipologiaEnte = tipologiaEnte;
	}
	
	public TipologiaStruttura getTipologiaStruttura() {
		return tipologiaStruttura;
	}
	
	public void setTipologiaStruttura(TipologiaStruttura tipologiaStruttura) {
		this.tipologiaStruttura = tipologiaStruttura;
	}
	
	public String getFlagDistrettoAfferenza() {
		return flagDistrettoAfferenza;
	}
	
	public void setFlagDistrettoAfferenza(String flagDistrettoAfferenza) {
		this.flagDistrettoAfferenza = flagDistrettoAfferenza;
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