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
@Table(name="PS_PROCESSO_POAS_WRK")
public class ProcessoPianoOrganizzativo implements Serializable {
	private static final long serialVersionUID = -2022913473623298123L;

	@Id
	@Column(name="PRCP_KEY", insertable=true, updatable=false)
	private String key;
	
	@OneToOne(optional=false)
	@JoinColumn(name="PRCP_TEMPO_KEY", referencedColumnName="TEMPO_KEY", insertable=false, updatable=false)
	private Tempo tempo;
	
	@OneToOne(optional=false)
	@JoinColumn(name="PRCP_ENTE_KEY", referencedColumnName="ENTE_KEY", insertable=false, updatable=false)
	private Ente ente;
	
	@Column(name="PRCP_UUID", insertable=true, updatable=false)
	private String codiceProcesso;
	
	@OneToOne(optional=false)
	@JoinColumn(name="PRCP_RISULTATO_KEY", referencedColumnName="RISULTATO_KEY", insertable=false, updatable=false)
	private Risultato risultato;
	
	@Column(name="PRCP_MESSAGE", insertable=true, updatable=false)
	private String messaggio;
	
	@Column(name="PRCP_DATA", insertable=false, updatable=false)
	private Timestamp dataEsecuzione;
	
	@Column(name="PRCP_USER", insertable=false, updatable=false)
	private String utenteEsecutore;

	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public Tempo getTempo() {
		return tempo;
	}
	
	public void setTempo(Tempo tempo) {
		this.tempo = tempo;
	}
	
	public Ente getEnte() {
		return ente;
	}
	
	public void setEnte(Ente ente) {
		this.ente = ente;
	}
	
	public String getCodiceProcesso() {
		return codiceProcesso;
	}

	public void setCodiceProcesso(String codiceProcesso) {
		this.codiceProcesso = codiceProcesso;
	}
	
	public Risultato getRisultato() {
		return risultato;
	}
	
	public void setRisultato(Risultato risultato) {
		this.risultato = risultato;
	}
	
	public String getMessaggio() {
		return messaggio;
	}
	
	public void setMessaggio(String messaggio) {
		this.messaggio = messaggio;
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