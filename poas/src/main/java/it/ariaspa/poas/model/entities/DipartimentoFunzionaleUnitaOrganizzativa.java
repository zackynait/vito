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

import org.hibernate.annotations.Type;

@Entity
@Table(name="PS_DIPARTIMENTO_FUNZ_UORG_T")
public class DipartimentoFunzionaleUnitaOrganizzativa implements Serializable {
	private static final long serialVersionUID = -7033767970542231494L;

	@Id
	@Column(name="DFU_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="DFU_DIPFUNZ_KEY", referencedColumnName="DIPFUNZ_KEY", insertable=true, updatable=false)
	private DipartimentoFunzionale dipartimentoFunzionale;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="DFU_UORG_KEY", referencedColumnName="UORG_KEY", insertable=true, updatable=false)
	private UnitaOrganizzativa unitaOrganizzativa;
	
	@Type(type="org.hibernate.type.StringType")
	@Column(name="DFU_COMPETENZA", insertable=true, updatable=true)
	private String competenza;
	
	@Column(name="DFU_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="DFU_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="DFU_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="DFU_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}

	public DipartimentoFunzionale getDipartimentoFunzionale() {
		return dipartimentoFunzionale;
	}
	
	public void setDipartimentoFunzionale(DipartimentoFunzionale dipartimentoFunzionale) {
		this.dipartimentoFunzionale = dipartimentoFunzionale;
	}
	
	public UnitaOrganizzativa getUnitaOrganizzativa() {
		return unitaOrganizzativa;
	}
	
	public void setUnitaOrganizzativa(UnitaOrganizzativa unitaOrganizzativa) {
		this.unitaOrganizzativa = unitaOrganizzativa;
	}
	
	public String getCompetenza() {
		return competenza;
	}
	
	public void setCompetenza(String competenza) {
		this.competenza = competenza;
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