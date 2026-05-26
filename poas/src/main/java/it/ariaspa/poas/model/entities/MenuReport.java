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
@Table(name="PS_MENU_REPORT_T")
public class MenuReport implements Serializable {
	private static final long serialVersionUID = 5038936406148127524L;

	@Id
	@Column(name="MR_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="MR_MENU_KEY", referencedColumnName="MENU_KEY", insertable=true, updatable=true)
	private Menu menu;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="MR_REPORT_KEY", referencedColumnName="REPORT_KEY", insertable=true, updatable=true)
	private Report report;
	
	@Column(name="MR_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="MR_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="MR_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="MR_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public Menu getMenu() {
		return menu;
	}
	
	public void setMenu(Menu menu) {
		this.menu = menu;
	}
	
	public Report getReport() {
		return report;
	}
	
	public void setReport(Report report) {
		this.report = report;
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