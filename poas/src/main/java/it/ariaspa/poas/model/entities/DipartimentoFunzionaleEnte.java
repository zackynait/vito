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
@Table(name="PS_DIPARTIMENTO_FUNZ_ENTE_T")
public class DipartimentoFunzionaleEnte implements Serializable {
	private static final long serialVersionUID = 2257939465603047093L;

	@Id
	@Column(name="DFE_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="DFE_DIPFUNZ_KEY", referencedColumnName="DIPFUNZ_KEY", insertable=true, updatable=false)
	private DipartimentoFunzionale dipartimentoFunzionale;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="DFE_ENTE_KEY", referencedColumnName="ENTE_KEY", insertable=true, updatable=false)
	private Ente ente;
	
	@Column(name="DFE_FLAG_CAPOFILA", insertable=true, updatable=true)
	private String flagCapofila;
	
	@Column(name="DFE_FLAG_ACCETTAZIONE", insertable=true, updatable=true)
	private String flagAccettazione;
	
	@Column(name="DFE_ORDINE", insertable=true, updatable=true)
	private Integer ordine;
	
	@Column(name="DFE_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="DFE_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="DFE_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="DFE_USER_INS", insertable=true, updatable=false)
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
	
	public Ente getEnte() {
		return ente;
	}
	
	public void setEnte(Ente ente) {
		this.ente = ente;
	}
	
	public String getFlagCapofila() {
		return flagCapofila;
	}
	
	public void setFlagCapofila(String flagCapofila) {
		this.flagCapofila = flagCapofila;
	}
	
	public String getFlagAccettazione() {
		return flagAccettazione;
	}
	
	public void setFlagAccettazione(String flagAccettazione) {
		this.flagAccettazione = flagAccettazione;
	}
	
	public Integer getOrdine() {
		return ordine;
	}
	
	public void setOrdine(Integer ordine) {
		this.ordine = ordine;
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