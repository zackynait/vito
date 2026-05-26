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
@Table(name="PS_AREA_TIPOLOGIA_ENTE_T")
public class AreaTipologiaEnte implements Serializable {
	private static final long serialVersionUID = -139198600239125527L;

	@Id
	@Column(name="ATE_KEY", insertable=true, updatable=false)
	private String key;

	@ManyToOne(optional=false)
	@JoinColumn(name="ATE_AREA_KEY", referencedColumnName="AREA_KEY", insertable=true, updatable=true)
	private Area area;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="ATE_TIPOLOGIA_ENTE_KEY", referencedColumnName="TIPOLOGIA_ENTE_KEY", insertable=true, updatable=true)
	private TipologiaEnte tipologiaEnte;
	
	@Column(name="ATE_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="ATE_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="ATE_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="ATE_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public Area getArea() {
		return area;
	}
	
	public void setArea(Area area) {
		this.area = area;
	}
	
	public TipologiaEnte getTipologiaEnte() {
		return tipologiaEnte;
	}
	
	public void setTipologiaEnte(TipologiaEnte tipologiaEnte) {
		this.tipologiaEnte = tipologiaEnte;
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