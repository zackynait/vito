package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;
import java.util.Objects;

import javax.annotation.concurrent.Immutable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.JoinColumnOrFormula;
import org.hibernate.annotations.JoinColumnsOrFormulas;
import org.hibernate.annotations.JoinFormula;

@Immutable
@Entity
@Table(name="PS_POAS_V")
public class PianoOrganizzativoView implements Serializable {
	private static final long serialVersionUID = -8807206018006565226L;

	@Id
	@Column(name="POAS_KEY")
	private String key;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="POAS_ENTE_KEY", referencedColumnName="ENTE_KEY")
	private Ente ente;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="POAS_TEMPO_KEY", referencedColumnName="TEMPO_KEY")
	private Tempo tempo;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="POAS_VERSIONE_KEY", referencedColumnName="VERSIONE_KEY")
	private Versione versione;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="POAS_STATO_KEY", referencedColumnName="STATO_KEY")
	private Stato stato;
	
	@Column(name="POAS_DATA_INIZIO_PROT")
	private Date dataInizioProtocollazione;
	
	@Column(name="POAS_DATA_FINE_PROT")
	private Date dataFineProtocollazione;
	
	@Column(name="POAS_DATA_APPROVAZIONE")
	private Date dataApprovazione;
	
	@Column(name="POAS_UUID_DELIBERA")
	private String codiceProcessoDelibera;
	
	@Column(name="POAS_DATA_INIZIO_VAL")
	private Date dataInizioValidita;
	
	@Column(name="POAS_DATA_FINE_VAL")
	private Date dataFineValidita;
	
	@Column(name="POAS_FLAG_DELETE_ENABLED")
	private String flagDeleteEnabled;
	
	@Column(name="POAS_STATO_ACCR_PRIORITA")
	private Integer prioritaStatoAccreditamento;
	
	@Column(name="POAS_STATO_ACCR_MESSAGE")
	private String messaggioStatoAccreditamento;
	
	@OneToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumns({
	    @JoinColumn(name="POAS_KEY", referencedColumnName="MON_CTRL_POAS_KEY", insertable=false, updatable=false),
	    @JoinColumn(name="POAS_UUID_ULTIMO_CONTROLLO", referencedColumnName="MON_CTRL_UUID", insertable=false, updatable=false)
    })
	private MonitoraggioControlloView ultimoMonitoraggioControllo;
	
	@Column(name="POAS_ORDINE")
	private Integer ordine;
	
	@Column(name="POAS_DATA_MOD")
	private Timestamp dataModifica;
	
	@Column(name="POAS_USER_MOD")
	private String utenteModifica;
	
	@Column(name="POAS_DATA_INS")
	private Timestamp dataInserimento;
	
	@Column(name="POAS_USER_INS")
	private String utenteInserimento;
	
	@Column(name="POAS_IS_SEMPLIFICATO")
	private String isSimplified;

	@OneToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumnsOrFormulas({
		@JoinColumnOrFormula(column=@JoinColumn(name="POAS_KEY", referencedColumnName="PP_POAS_KEY", insertable=false, updatable=false)),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT PROT.PP_UUID FROM PS_POAS_PROTOCOLLO_T PROT WHERE PROT.PP_POAS_KEY=POAS_KEY)", referencedColumnName="PP_UUID")),
	})
	private PianoOrganizzativoProtocollo ultimaProtocollazione;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public Ente getEnte() {
		return ente;
	}
	
	public void setEnte(Ente ente) {
		this.ente = ente;
	}
	
	public Tempo getTempo() {
		return tempo;
	}
	
	public void setTempo(Tempo tempo) {
		this.tempo = tempo;
	}
	
	public Versione getVersione() {
		return versione;
	}
	
	public void setVersione(Versione versione) {
		this.versione = versione;
	}
	
	public Stato getStato() {
		return stato;
	}
	
	public void setStato(Stato stato) {
		this.stato = stato;
	}
	
	public Date getDataInizioProtocollazione() {
		return dataInizioProtocollazione;
	}

	public void setDataInizioProtocollazione(Date dataInizioProtocollazione) {
		this.dataInizioProtocollazione = dataInizioProtocollazione;
	}

	public Date getDataFineProtocollazione() {
		return dataFineProtocollazione;
	}

	public void setDataFineProtocollazione(Date dataFineProtocollazione) {
		this.dataFineProtocollazione = dataFineProtocollazione;
	}

	public Date getDataApprovazione() {
		return dataApprovazione;
	}
	
	public void setDataApprovazione(Date dataApprovazione) {
		this.dataApprovazione = dataApprovazione;
	}
	
	public String getCodiceProcessoDelibera() {
		return codiceProcessoDelibera;
	}
	
	public void setCodiceProcessoDelibera(String codiceProcessoDelibera) {
		this.codiceProcessoDelibera = codiceProcessoDelibera;
	}
	
	public Date getDataInizioValidita() {
		return dataInizioValidita;
	}
	
	public void setDataInizioValidita(Date dataInizioValidita) {
		this.dataInizioValidita = dataInizioValidita;
	}
	
	public Date getDataFineValidita() {
		return dataFineValidita;
	}
	
	public void setDataFineValidita(Date dataFineValidita) {
		this.dataFineValidita = dataFineValidita;
	}
	
	public String getFlagDeleteEnabled() {
		return flagDeleteEnabled;
	}
	
	public void setFlagDeleteEnabled(String flagDeleteEnabled) {
		this.flagDeleteEnabled = flagDeleteEnabled;
	}
	
	public Integer getPrioritaStatoAccreditamento() {
		return prioritaStatoAccreditamento;
	}

	public void setPrioritaStatoAccreditamento(Integer prioritaStatoAccreditamento) {
		this.prioritaStatoAccreditamento = prioritaStatoAccreditamento;
	}

	public String getMessaggioStatoAccreditamento() {
		return messaggioStatoAccreditamento;
	}

	public void setMessaggioStatoAccreditamento(String messaggioStatoAccreditamento) {
		this.messaggioStatoAccreditamento = messaggioStatoAccreditamento;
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
	
	public PianoOrganizzativoProtocollo getUltimaProtocollazione() {
		return ultimaProtocollazione;
	}
	
	public void setUltimaProtocollazione(PianoOrganizzativoProtocollo ultimaProtocollazione) {
		this.ultimaProtocollazione = ultimaProtocollazione;
	}
	
	@Override
    public boolean equals(Object object) {
    	if (this == object) return true;
    	if (Objects.isNull(object) || this.getClass() != object.getClass()) return false;
    	
    	PianoOrganizzativoView pianoOrganizzativoView = (PianoOrganizzativoView) object;
    	return Objects.equals(this.key, pianoOrganizzativoView.key);
    }

	@Override
	public int hashCode() {
		return Objects.hash(this.key);
	}
	public String getIsSimplified() {
	return isSimplified;
}

public void setIsSimplified(String isSimplified) {
	this.isSimplified = isSimplified;
}
}