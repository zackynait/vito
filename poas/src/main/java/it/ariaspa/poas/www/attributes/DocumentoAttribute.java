package it.ariaspa.poas.www.attributes;

import java.io.Serializable;

import it.ariaspa.poas.spring.dto.DocumentoDto;
import it.ariaspa.poas.spring.dto.FormatoDto;
import it.ariaspa.poas.spring.dto.TipologiaCaricamentoDto;
import it.ariaspa.poas.spring.dto.TipologiaDocumentoDto;

public class DocumentoAttribute implements Serializable {
	private static final long serialVersionUID = 5493789917139955165L;

	private String descrizioneFilter;
	private String keyFormatoFilter;
	private String key;
	private String codice;
	private String descrizione;
	private String nome;
	private FormatoDto formato;
	private TipologiaCaricamentoDto tipologiaCaricamento;
	private TipologiaDocumentoDto tipologiaDocumento;
	private DocumentoDto documentoDaPrecaricare;
	private String flagInvio;
	private String flagObbligatorio;
	private String ordine;
	private String dataInizioValidita;
	private String dataFineValidita;
	private String isSimplified;
	
	public String getDescrizioneFilter() {
		return descrizioneFilter;
	}
	
	public void setDescrizioneFilter(String descrizioneFilter) {
		this.descrizioneFilter = descrizioneFilter;
	}
	
	public String getKeyFormatoFilter() {
		return keyFormatoFilter;
	}
	
	public void setKeyFormatoFilter(String keyFormatoFilter) {
		this.keyFormatoFilter = keyFormatoFilter;
	}
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public String getCodice() {
		return codice;
	}
	
	public void setCodice(String codice) {
		this.codice = codice;
	}
	
	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public FormatoDto getFormato() {
		return formato;
	}
	
	public void setFormato(FormatoDto formato) {
		this.formato = formato;
	}
	
	public TipologiaCaricamentoDto getTipologiaCaricamento() {
		return tipologiaCaricamento;
	}
	
	public void setTipologiaCaricamento(TipologiaCaricamentoDto tipologiaCaricamento) {
		this.tipologiaCaricamento = tipologiaCaricamento;
	}
	
	public TipologiaDocumentoDto getTipologiaDocumento() {
		return tipologiaDocumento;
	}
	
	public void setTipologiaDocumento(TipologiaDocumentoDto tipologiaDocumento) {
		this.tipologiaDocumento = tipologiaDocumento;
	}
	
	public DocumentoDto getDocumentoDaPrecaricare() {
		return documentoDaPrecaricare;
	}
	
	public void setDocumentoDaPrecaricare(DocumentoDto documentoDaPrecaricare) {
		this.documentoDaPrecaricare = documentoDaPrecaricare;
	}
	
	public String getFlagInvio() {
		return flagInvio;
	}
	
	public void setFlagInvio(String flagInvio) {
		this.flagInvio = flagInvio;
	}
	
	public String getFlagObbligatorio() {
		return flagObbligatorio;
	}
	
	public void setFlagObbligatorio(String flagObbligatorio) {
		this.flagObbligatorio = flagObbligatorio;
	}
	
	public String getOrdine() {
		return ordine;
	}
	
	public void setOrdine(String ordine) {
		this.ordine = ordine;
	}
	
	public String getDataInizioValidita() {
		return dataInizioValidita;
	}
	
	public void setDataInizioValidita(String dataInizioValidita) {
		this.dataInizioValidita = dataInizioValidita;
	}
	
	public String getDataFineValidita() {
		return dataFineValidita;
	}
	
	public void setDataFineValidita(String dataFineValidita) {
		this.dataFineValidita = dataFineValidita;
	}
	
	public String getIsSimplified() {
		return isSimplified;
	}
	
	public void setIsSimplified(String isSimplified) {
		this.isSimplified = isSimplified;
	}
}