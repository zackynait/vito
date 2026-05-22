package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonManagedReference;

public class PianoOrganizzativoViewDto implements Serializable {
	private static final long serialVersionUID = 5244219033558556689L;

	private String key;
	private EnteDto ente;
	private TempoDto tempo;
	private VersioneDto versione;
	private StatoDto stato;
	private Date dataInizioProtocollazione;
	private Date dataFineProtocollazione;
	private Date dataApprovazione;
	private String codiceProcessoDelibera;
	private Date dataInizioValidita;
	private Date dataFineValidita;
	private String flagDeleteEnabled;
	private Integer prioritaStatoAccreditamento;
	private String messaggioStatoAccreditamento;
	@JsonManagedReference
	private MonitoraggioControlloViewDto ultimoMonitoraggioControllo;
	private Integer ordine;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	private MonitoraggioProtocolloViewDto ultimaProtocollazione;
	private String isSimplified;

	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public EnteDto getEnte() {
		return ente;
	}
	
	public void setEnte(EnteDto ente) {
		this.ente = ente;
	}
	
	public TempoDto getTempo() {
		return tempo;
	}
	
	public void setTempo(TempoDto tempo) {
		this.tempo = tempo;
	}
	
	public VersioneDto getVersione() {
		return versione;
	}
	
	public void setVersione(VersioneDto versione) {
		this.versione = versione;
	}
	
	public StatoDto getStato() {
		return stato;
	}
	
	public void setStato(StatoDto stato) {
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
	
	public Integer getOrdine() {
		return ordine;
	}
	
	public void setOrdine(Integer ordine) {
		this.ordine = ordine;
	}

	public MonitoraggioControlloViewDto getUltimoMonitoraggioControllo() {
		return ultimoMonitoraggioControllo;
	}

	public void setUltimoMonitoraggioControllo(MonitoraggioControlloViewDto ultimoMonitoraggioControllo) {
		this.ultimoMonitoraggioControllo = ultimoMonitoraggioControllo;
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
	public String getIsSimplified() {
    return isSimplified;
	}

	public void setIsSimplified(String isSimplified) {
    	this.isSimplified = isSimplified;
	}
	public MonitoraggioProtocolloViewDto getUltimaProtocollazione() {
		return ultimaProtocollazione;
	}
	
	public void setUltimaProtocollazione(MonitoraggioProtocolloViewDto ultimaProtocollazione) {
		this.ultimaProtocollazione = ultimaProtocollazione;
	}

}