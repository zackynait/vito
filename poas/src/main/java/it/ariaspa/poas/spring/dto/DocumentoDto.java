package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class DocumentoDto implements Serializable {
	private static final long serialVersionUID = -7175337578978352160L;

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
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	private DocumentoProceduraDto documentoProcedura;
	private Long numeroOccorrenzePianiOrganizzativi;
	private String isSimplified;
	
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
	
	public DocumentoProceduraDto getDocumentoProcedura() {
		return documentoProcedura;
	}
	
	public void setDocumentoProcedura(DocumentoProceduraDto documentoProcedura) {
		this.documentoProcedura = documentoProcedura;
	}
	
	public Long getNumeroOccorrenzePianiOrganizzativi() {
		return numeroOccorrenzePianiOrganizzativi;
	}
	
	public void setNumeroOccorrenzePianiOrganizzativi(Long numeroOccorrenzePianiOrganizzativi) {
		this.numeroOccorrenzePianiOrganizzativi = numeroOccorrenzePianiOrganizzativi;
	}
	
	public String getIsSimplified() {
		return isSimplified;
	}
	
	public void setIsSimplified(String isSimplified) {
		this.isSimplified = isSimplified;
	}
}