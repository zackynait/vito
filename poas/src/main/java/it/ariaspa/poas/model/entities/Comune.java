package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="PS_COMUNE_T")
public class Comune implements Serializable {
	private static final long serialVersionUID = 7986429540574272828L;

	@Id
	@Column(name="COMUNE_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="COMUNE_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="COMUNE_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="COMUNE_ISTAT", insertable=true, updatable=true)
	private String istat;
	
	@OneToOne(optional=false)
	@JoinColumn(name="COMUNE_PROV_KEY", referencedColumnName="PROV_KEY", insertable=true, updatable=true)
	private Provincia provincia;
	
	@Column(name="COMUNE_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="COMUNE_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="COMUNE_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="COMUNE_USER_INS", insertable=true, updatable=false)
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
	
	public String getIstat() {
		return istat;
	}
	
	public void setIstat(String istat) {
		this.istat = istat;
	}
	
	public Provincia getProvincia() {
		return provincia;
	}
	
	public void setProvincia(Provincia provincia) {
		this.provincia = provincia;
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