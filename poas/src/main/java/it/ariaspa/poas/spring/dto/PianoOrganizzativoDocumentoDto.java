package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import com.fasterxml.jackson.annotation.JsonBackReference;

public class PianoOrganizzativoDocumentoDto implements Serializable {
	private static final long serialVersionUID = -4912015005745097765L;

	private String key;
	@JsonBackReference
	private PianoOrganizzativoDto pianoOrganizzativo;
	@JsonBackReference
	private DocumentoDto documento;
	private String uuidProcesso;
	private Timestamp dataProcesso;
	private String utenteProcesso;
	private StatoDocumentoDto statoDocumento;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	private PermessoDto permessoAttivo;
	
	public String getKey() {
		return key;
	}
    
    public void setKey(String key) {
		this.key = key;
	}
    
	public PianoOrganizzativoDto getPianoOrganizzativo() {
		return pianoOrganizzativo;
	}
	
	public void setPianoOrganizzativo(PianoOrganizzativoDto pianoOrganizzativo) {
		this.pianoOrganizzativo = pianoOrganizzativo;
	}
	
	public DocumentoDto getDocumento() {
		return documento;
	}
	
	public void setDocumento(DocumentoDto documento) {
		this.documento = documento;
	}
	
	public String getUuidProcesso() {
		return uuidProcesso;
	}

	public void setUuidProcesso(String uuidProcesso) {
		this.uuidProcesso = uuidProcesso;
	}

	public Timestamp getDataProcesso() {
		return dataProcesso;
	}

	public void setDataProcesso(Timestamp dataProcesso) {
		this.dataProcesso = dataProcesso;
	}

	public String getUtenteProcesso() {
		return utenteProcesso;
	}

	public void setUtenteProcesso(String utenteProcesso) {
		this.utenteProcesso = utenteProcesso;
	}
	
	public StatoDocumentoDto getStatoDocumento() {
		return statoDocumento;
	}
	
	public void setStatoDocumento(StatoDocumentoDto statoDocumento) {
		this.statoDocumento = statoDocumento;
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
	
	public PermessoDto getPermessoAttivo() {
		return permessoAttivo;
	}
	
	public void setPermessoAttivo(PermessoDto permessoAttivo) {
		this.permessoAttivo = permessoAttivo;
	}
}