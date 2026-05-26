package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class DocumentoRuoloDto implements Serializable {
	private static final long serialVersionUID = 7032176898383222035L;

	private String key;
	private DocumentoDto documento;
	private RuoloDto ruolo;
	private PermessoDto permesso;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public DocumentoDto getDocumento() {
		return documento;
	}
	
	public void setDocumento(DocumentoDto documento) {
		this.documento = documento;
	}
	
	public RuoloDto getRuolo() {
		return ruolo;
	}
	
	public void setRuolo(RuoloDto ruolo) {
		this.ruolo = ruolo;
	}
	
	public PermessoDto getPermesso() {
		return permesso;
	}
	
	public void setPermesso(PermessoDto permesso) {
		this.permesso = permesso;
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