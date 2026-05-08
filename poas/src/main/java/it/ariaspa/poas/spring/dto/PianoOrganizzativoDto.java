package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

public class PianoOrganizzativoDto implements Serializable {
	private static final long serialVersionUID = 2581830839223719894L;
	
	private String key;
	@JsonBackReference
	private EnteDto ente;
	private TempoDto tempo;
	private VersioneDto versione;
	private StatoDto stato;
	private StatoDto statoApprovazione;
	private Date dataInizioProtocollazione;
	private Date dataFineProtocollazione;
	private Date dataApprovazione;
	private String codiceProcessoDelibera;
	private String numeroDelibera;
	private Date dataInizioValidita;
	private Date dataFineValidita;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	private String isSimplified;
	@JsonManagedReference
	private Collection<PianoOrganizzativoDocumentoDto> pianoOrganizzativoDocumenti = new ArrayList<>();
	private PianoOrganizzativoProtocolloDto ultimaProtocollazione;
	private MonitoraggioControlloViewDto ultimoMonitoraggioControllo;
	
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
	
	public StatoDto getStatoApprovazione() {
		return statoApprovazione;
	}
	
	public void setStatoApprovazione(StatoDto statoApprovazione) {
		this.statoApprovazione = statoApprovazione;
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
	
	public String getNumeroDelibera() {
		return numeroDelibera;
	}
	
	public void setNumeroDelibera(String numeroDelibera) {
		this.numeroDelibera = numeroDelibera;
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
	
	public Collection<PianoOrganizzativoDocumentoDto> getPianoOrganizzativoDocumenti() {
		return pianoOrganizzativoDocumenti;
	}
	
	public void setPianoOrganizzativoDocumenti(Collection<PianoOrganizzativoDocumentoDto> pianoOrganizzativoDocumenti) {
		this.pianoOrganizzativoDocumenti = pianoOrganizzativoDocumenti;
	}
	
	public PianoOrganizzativoProtocolloDto getUltimaProtocollazione() {
		return ultimaProtocollazione;
	}
	
	public void setUltimaProtocollazione(PianoOrganizzativoProtocolloDto ultimaProtocollazione) {
		this.ultimaProtocollazione = ultimaProtocollazione;
	}
	
	public MonitoraggioControlloViewDto getUltimoMonitoraggioControllo() {
		return ultimoMonitoraggioControllo;
	}
	
	public void setUltimoMonitoraggioControllo(MonitoraggioControlloViewDto ultimoMonitoraggioControllo) {
		this.ultimoMonitoraggioControllo = ultimoMonitoraggioControllo;
	}
	
	public String getIsSimplified() {
		return isSimplified;
	}
	
	public void setIsSimplified(String isSimplified) {
		this.isSimplified = isSimplified;
	}
}
