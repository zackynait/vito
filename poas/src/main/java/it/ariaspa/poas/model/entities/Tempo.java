package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PS_TEMPO_T")
public class Tempo implements Serializable {
	private static final long serialVersionUID = -2831110429014182220L;

	@Id
	@Column(name="TEMPO_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="TEMPO_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="TEMPO_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="TEMPO_PERIODO_DA", insertable=true, updatable=true)
	private Integer periodoDa;
	
	@Column(name="TEMPO_PERIODO_A", insertable=true, updatable=true)
	private Integer periodoA;
	
	@Column(name="TEMPO_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="TEMPO_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="TEMPO_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="TEMPO_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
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
	
	public Integer getPeriodoDa() {
		return periodoDa;
	}
	
	public void setPeriodoDa(Integer periodoDa) {
		this.periodoDa = periodoDa;
	}
	
	public Integer getPeriodoA() {
		return periodoA;
	}
	
	public void setPeriodoA(Integer periodoA) {
		this.periodoA = periodoA;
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