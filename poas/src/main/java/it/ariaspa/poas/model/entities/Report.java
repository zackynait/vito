package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import it.ariaspa.poas.model.generals.fields.ReportProceduraField;

@Entity
@Table(name="PS_REPORT_T")
public class Report implements Serializable {
	private static final long serialVersionUID = 8493423311797743427L;

	@Id
	@Column(name="REPORT_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="REPORT_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="REPORT_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="REPORT_NOME", insertable=true, updatable=true)
	private String nome;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="REPORT_FORMATO_KEY", referencedColumnName="FORMATO_KEY", insertable=true, updatable=true)
	private Formato formato;

	@Column(name="REPORT_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="REPORT_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="REPORT_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="REPORT_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;

	@OneToOne(fetch=FetchType.LAZY, cascade=CascadeType.ALL, mappedBy=ReportProceduraField.FIELD_REPORT)
	private ReportProcedura reportProcedura;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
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
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public Formato getFormato() {
		return formato;
	}
	
	public void setFormato(Formato formato) {
		this.formato = formato;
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
	
	public ReportProcedura getReportProcedura() {
		return reportProcedura;
	}
	
	public void setReportProcedura(ReportProcedura reportProcedura) {
		this.reportProcedura = reportProcedura;
	}
}