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
@Table(name="PS_REPORT_CONTROLLO_W")
public class ReportControllo implements Serializable {
	private static final long serialVersionUID = -2933379151508922777L;

	@Id
	@Column(name="REPCTRL_KEY", insertable=true, updatable=false)
	private String key;
	
	@OneToOne(optional=false)
	@JoinColumn(name="REPCTRL_POAS_KEY", referencedColumnName="POAS_KEY", insertable=false, updatable=false)
	private PianoOrganizzativoView pianoOrganizzativo;
	
	@Column(name="REPCTRL_UUID", insertable=true, updatable=false)
	private String codiceProcesso;
	
	@OneToOne(optional=false)
	@JoinColumn(name="REPCTRL_CTRL_KEY", referencedColumnName="CTRL_KEY", insertable=false, updatable=false)
	private Controllo controllo;
	
	@Column(name="REPCTRL_CTRL_MESSAGE", insertable=true, updatable=false)
	private String messaggio;
	
	@Column(name="REPCTRL_GIUSTIF_COD", insertable=true, updatable=false)
	private String codiceGiustificazione;
	
	@Column(name="REPCTRL_GIUSTIF_DESC", insertable=true, updatable=true)
	private String descrizioneGiustificazione;
	
	@OneToOne(optional=false)
	@JoinColumn(name="REPCTRL_ESITO_KEY", referencedColumnName="ESITO_KEY", insertable=true, updatable=false)
	private Esito esito;
	
	@Column(name="REPCTRL_DATA", insertable=false, updatable=false)
	private Timestamp dataEsecuzione;
	
	@Column(name="REPCTRL_USER", insertable=false, updatable=false)
	private String utenteEsecutore;

	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}

	public PianoOrganizzativoView getPianoOrganizzativo() {
		return pianoOrganizzativo;
	}
	
	public void setPianoOrganizzativo(PianoOrganizzativoView pianoOrganizzativo) {
		this.pianoOrganizzativo = pianoOrganizzativo;
	}
	
	public String getCodiceProcesso() {
		return codiceProcesso;
	}

	public void setCodiceProcesso(String codiceProcesso) {
		this.codiceProcesso = codiceProcesso;
	}

	public Controllo getControllo() {
		return controllo;
	}
	
	public void setControllo(Controllo controllo) {
		this.controllo = controllo;
	}
	
	public String getMessaggio() {
		return messaggio;
	}
	
	public void setMessaggio(String messaggio) {
		this.messaggio = messaggio;
	}

	public String getCodiceGiustificazione() {
		return codiceGiustificazione;
	}
	
	public void setCodiceGiustificazione(String codiceGiustificazione) {
		this.codiceGiustificazione = codiceGiustificazione;
	}
	
	public String getDescrizioneGiustificazione() {
		return descrizioneGiustificazione;
	}
	
	public void setDescrizioneGiustificazione(String descrizioneGiustificazione) {
		this.descrizioneGiustificazione = descrizioneGiustificazione;
	}
	
	public Esito getEsito() {
		return esito;
	}
	
	public void setEsito(Esito esito) {
		this.esito = esito;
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