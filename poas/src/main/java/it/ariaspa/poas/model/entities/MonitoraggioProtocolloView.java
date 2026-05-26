package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

@Immutable
@Entity
@Table(name="PS_MONITORAGGIO_PROTOCOLLO_V")
public class MonitoraggioProtocolloView implements Serializable {
	private static final long serialVersionUID = -7232269923588898725L;

	@Id
	@Column(name="MON_PROT_KEY")
	private String key;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="MON_PROT_POAS_KEY", referencedColumnName="POAS_KEY")
	private PianoOrganizzativo pianoOrganizzativo;
	
	@Column(name="MON_PROT_UUID")
	private String codiceProcesso;
	
	@OneToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumns({
	    @JoinColumn(name="MON_PROT_POAS_KEY", referencedColumnName="MON_CTRL_POAS_KEY", insertable=false, updatable=false),
	    @JoinColumn(name="MON_PROT_ULT_CTRL_UUID", referencedColumnName="MON_CTRL_UUID", insertable=false, updatable=false)
    })
	private MonitoraggioControlloView ultimoMonitoraggioControllo;
	
	@Column(name="MON_PROT_POAS_ORDINE")
	private Integer ordine;
	
	@Column(name="MON_PROT_DATA")
	private Timestamp dataEsecuzione;
	
	@Column(name="MON_PROT_USER")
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

	public MonitoraggioControlloView getUltimoMonitoraggioControllo() {
		return ultimoMonitoraggioControllo;
	}
	
	public void setUltimoMonitoraggioControllo(MonitoraggioControlloView ultimoMonitoraggioControllo) {
		this.ultimoMonitoraggioControllo = ultimoMonitoraggioControllo;
	}

	public Integer getOrdine() {
		return ordine;
	}
	
	public void setOrdine(Integer ordine) {
		this.ordine = ordine;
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