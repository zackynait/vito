package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="PS_UNITA_ORGANIZZATIVA_REL_T")
public class UnitaOrganizzativaRel implements Serializable {
	private static final long serialVersionUID = 919718442520679726L;

	@Id
	@Column(name="UREL_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="UREL_LIV1_UORG_KEY", referencedColumnName="UORG_KEY", insertable=true, updatable=true)
	private UnitaOrganizzativa unitaOrganizzativaLivello1;

	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="UREL_LIV2_UORG_KEY", referencedColumnName="UORG_KEY", insertable=true, updatable=true)
	private UnitaOrganizzativa unitaOrganizzativaLivello2;
	
	@Column(name="UREL_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="UREL_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="UREL_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="UREL_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public UnitaOrganizzativa getUnitaOrganizzativaLivello1() {
		return unitaOrganizzativaLivello1;
	}
	
	public void setUnitaOrganizzativaLivello1(UnitaOrganizzativa unitaOrganizzativaLivello1) {
		this.unitaOrganizzativaLivello1 = unitaOrganizzativaLivello1;
	}
	
	public UnitaOrganizzativa getUnitaOrganizzativaLivello2() {
		return unitaOrganizzativaLivello2;
	}
	
	public void setUnitaOrganizzativaLivello2(UnitaOrganizzativa unitaOrganizzativaLivello2) {
		this.unitaOrganizzativaLivello2 = unitaOrganizzativaLivello2;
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