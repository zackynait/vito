package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

@Immutable
@Entity
@Table(name="PS_MONITORAGGIO_CONTROLLO_V")
public class MonitoraggioControlloView implements Serializable {
	private static final long serialVersionUID = -7786810236520894233L;

	@Id
	@Column(name="MON_CTRL_KEY")
	private String key;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="MON_CTRL_POAS_KEY", referencedColumnName="POAS_KEY")
	private PianoOrganizzativo pianoOrganizzativo;
	
	@Column(name="MON_CTRL_UUID")
	private String codiceProcesso;
	
	@Column(name="MON_CTRL_ULT_CTRL_UUID")
	private String ultimoCodiceProcesso;
	
	@Column(name="MON_CTRL_FLAG_ULT_CTRL")
	private String flagUltimoControllo;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="MON_CTRL_STATO_KEY", referencedColumnName="STATO_KEY")
	private StatoControllo statoControllo;
	
	@Column(name="MON_CTRL_COUNT_ERRORI")
	private Integer numeroErroriPresenti;
	
	@Column(name="MON_CTRL_COUNT_GIUSTIF")
	private Integer numeroGiustificazioniPresenti;
	
	@Column(name="MON_CTRL_DATA")
	private Timestamp dataEsecuzione;
	
	@Column(name="MON_CTRL_USER")
	private String utenteEsecutore;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public PianoOrganizzativo getPianoOrganizzativo() {
		return pianoOrganizzativo;
	}
	
	public void setPianoOrganizzativo(PianoOrganizzativo pianoOrganizzativo) {
		this.pianoOrganizzativo = pianoOrganizzativo;
	}
	
	public String getCodiceProcesso() {
		return codiceProcesso;
	}

	public void setCodiceProcesso(String codiceProcesso) {
		this.codiceProcesso = codiceProcesso;
	}
	
	public String getUltimoCodiceProcesso() {
		return ultimoCodiceProcesso;
	}

	public void setUltimoCodiceProcesso(String ultimoCodiceProcesso) {
		this.ultimoCodiceProcesso = ultimoCodiceProcesso;
	}

	public String getFlagUltimoControllo() {
		return flagUltimoControllo;
	}

	public void setFlagUltimoControllo(String flagUltimoControllo) {
		this.flagUltimoControllo = flagUltimoControllo;
	}

	public StatoControllo getStatoControllo() {
		return statoControllo;
	}

	public void setStatoControllo(StatoControllo statoControllo) {
		this.statoControllo = statoControllo;
	}
	
	public Integer getNumeroErroriPresenti() {
		return numeroErroriPresenti;
	}
	
	public void setNumeroErroriPresenti(Integer numeroErroriPresenti) {
		this.numeroErroriPresenti = numeroErroriPresenti;
	}
	
	public Integer getNumeroGiustificazioniPresenti() {
		return numeroGiustificazioniPresenti;
	}
	
	public void setNumeroGiustificazioniPresenti(Integer numeroGiustificazioniPresenti) {
		this.numeroGiustificazioniPresenti = numeroGiustificazioniPresenti;
	}
	
	public Timestamp getDataEsecuzione() {
		return dataEsecuzione;
	}

	public void setDataEsecuzione(Timestamp dataEsecuzione) {
		this.dataEsecuzione = dataEsecuzione;
	}

	public String getUtenteEsecutore() {
		return utenteEsecutore;
	}

	public void setUtenteEsecutore(String utenteEsecutore) {
		this.utenteEsecutore = utenteEsecutore;
	}
}