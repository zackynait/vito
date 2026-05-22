package it.ariaspa.poas.www.attributes;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDocumentoDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoProtocolloDto;
import it.ariaspa.poas.spring.dto.StatoDto;
import it.ariaspa.poas.spring.dto.TempoDto;
import it.ariaspa.poas.spring.dto.VersioneDto;

public class PianoOrganizzativoAttribute implements Serializable {
	private static final long serialVersionUID = -6258959904015422766L;

	private String keyTempoFilter;
	private String keyVersioneFilter;
	private String keyTipologiaEnteFilter;
	private String keyEnteFilter;
	private String keyStatoFilter;
	private String keyStatoControlloFilter;
	private String key;
	private EnteDto ente;
	private TempoDto tempo;
	private VersioneDto versione;
	private StatoDto stato;
	private StatoDto statoApprovazione;
	@DateTimeFormat(pattern="dd/MM/yyyy")
	private Date dataInizioProtocollazione;
	@DateTimeFormat(pattern="dd/MM/yyyy")
	private Date dataFineProtocollazione;
	@DateTimeFormat(pattern="dd/MM/yyyy")
	private Date dataApprovazione;
	private String codiceProcessoDelibera;
	private String numeroDelibera;
	@DateTimeFormat(pattern="dd/MM/yyyy")
	private Date dataInizioValidita;
	@DateTimeFormat(pattern="dd/MM/yyyy")
	private Date dataFineValidita;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;	
	private String isSimplified;	
	private Collection<PianoOrganizzativoDocumentoDto> pianoOrganizzativoDocumenti = new ArrayList<>();
	private PianoOrganizzativoProtocolloDto ultimaProtocollazione;
	
	public String getKeyTempoFilter() {
		return keyTempoFilter;
	}

	public void setKeyTempoFilter(String keyTempoFilter) {
		this.keyTempoFilter = keyTempoFilter;
	}

	public String getKeyVersioneFilter() {
		return keyVersioneFilter;
	}

	public void setKeyVersioneFilter(String keyVersioneFilter) {
		this.keyVersioneFilter = keyVersioneFilter;
	}

	public String getKeyTipologiaEnteFilter() {
		return keyTipologiaEnteFilter;
	}

	public void setKeyTipologiaEnteFilter(String keyTipologiaEnteFilter) {
		this.keyTipologiaEnteFilter = keyTipologiaEnteFilter;
	}

	public String getKeyEnteFilter() {
		return keyEnteFilter;
	}

	public void setKeyEnteFilter(String keyEnteFilter) {
		this.keyEnteFilter = keyEnteFilter;
	}

	public String getKeyStatoFilter() {
		return keyStatoFilter;
	}

	public void setKeyStatoFilter(String keyStatoFilter) {
		this.keyStatoFilter = keyStatoFilter;
	}

	public String getKeyStatoControlloFilter() {
		return keyStatoControlloFilter;
	}

	public void setKeyStatoControlloFilter(String keyStatoControlloFilter) {
		this.keyStatoControlloFilter = keyStatoControlloFilter;
	}
	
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

	public String getIsSimplified() {
	return isSimplified;
	}

	public void setIsSimplified(String isSimplified) {
		this.isSimplified = isSimplified;
	}

}