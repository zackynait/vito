package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="PS_RILEVAZIONE_POAS_T")
public class RilevazionePianoOrganizzativo implements Serializable {
	private static final long serialVersionUID = 6419351182609261718L;

	@Id
	@Column(name="RP_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="RP_POAS_KEY", referencedColumnName="POAS_KEY", insertable=true, updatable=false)
	private PianoOrganizzativo pianoOrganizzativo;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="RP_RILEVAZIONE_KEY", referencedColumnName="RILEVAZ_KEY", insertable=true, updatable=false)
	private Rilevazione rilevazione;
	
	@Column(name="RP_DATA_SCADENZA", insertable=true, updatable=true)
	private Date dataScadenza;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="RP_STATO_RIL_KEY", referencedColumnName="STATO_RIL_KEY", insertable=true, updatable=true)
	private StatoRilevazione statoRilevazione;
	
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

	public PianoOrganizzativo getPianoOrganizzativo() {
		return pianoOrganizzativo;
	}

	public void setPianoOrganizzativo(PianoOrganizzativo pianoOrganizzativo) {
		this.pianoOrganizzativo = pianoOrganizzativo;
	}

	public Rilevazione getRilevazione() {
		return rilevazione;
	}
	
	public void setRilevazione(Rilevazione rilevazione) {
		this.rilevazione = rilevazione;
	}
	
	public Date getDataScadenza() {
		return dataScadenza;
	}
	
	public void setDataScadenza(Date dataScadenza) {
		this.dataScadenza = dataScadenza;
	}
	
	public StatoRilevazione getStatoRilevazione() {
		return statoRilevazione;
	}
	
	public void setStatoRilevazione(StatoRilevazione statoRilevazione) {
		this.statoRilevazione = statoRilevazione;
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