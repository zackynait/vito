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
@Table(name="PS_REPORT_PROCEDURA_T")
public class ReportProcedura implements Serializable {
	private static final long serialVersionUID = 1464940562383981808L;

	@Id
	@Column(name="RP_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="RP_REPORT_KEY", referencedColumnName="REPORT_KEY", insertable=true, updatable=true)
	private Report report;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="RP_PROCEDURA_KEY", referencedColumnName="PROC_KEY", insertable=true, updatable=true)
	private Procedura procedura;
	
	@Column(name="RP_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="RP_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="RP_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="RP_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public Report getReport() {
		return report;
	}
	
	public void setReport(Report report) {
		this.report = report;
	}
	
	public Procedura getProcedura() {
		return procedura;
	}
	
	public void setProcedura(Procedura procedura) {
		this.procedura = procedura;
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