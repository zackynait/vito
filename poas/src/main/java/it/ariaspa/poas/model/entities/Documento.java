package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Formula;

import it.ariaspa.poas.model.generals.fields.DocumentoProceduraField;
import it.ariaspa.poas.model.generals.queries.DocumentoSql;

@Entity
@Table(name="PS_DOCUMENTO_T")
public class Documento implements Serializable {
	private static final long serialVersionUID = -7555485008254103891L;

	@Id
	@Column(name="DOCUMENTO_KEY", insertable=true, updatable=false)
	private String key;
	
	@Column(name="DOCUMENTO_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="DOCUMENTO_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="DOCUMENTO_NOME", insertable=true, updatable=true)
	private String nome;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="DOCUMENTO_FORMATO_KEY", referencedColumnName="FORMATO_KEY", insertable=true, updatable=true)
	private Formato formato;

	@ManyToOne(optional=false)
	@JoinColumn(name="DOCUMENTO_TIPOLOGIA_CAR_KEY", referencedColumnName="TIPOLOGIA_CAR_KEY", insertable=true, updatable=true)
	private TipologiaCaricamento tipologiaCaricamento;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="DOCUMENTO_TIPOLOGIA_DOC_KEY", referencedColumnName="TIPOLOGIA_DOC_KEY", insertable=true, updatable=true)
	private TipologiaDocumento tipologiaDocumento;
	
	@ManyToOne(optional=true)
	@JoinColumn(name="DOCUMENTO_PRE_DOCUMENTO_KEY", referencedColumnName="DOCUMENTO_KEY", insertable=true, updatable=true)
	private Documento documentoDaPrecaricare;
	
	@Column(name="DOCUMENTO_FLAG_INVIO", insertable=true, updatable=true)
	private String flagInvio;
	
	@Column(name="DOCUMENTO_FLAG_OBBLIG", insertable=true, updatable=true)
	private String flagObbligatorio;
	
	@Column(name="DOCUMENTO_ORDINE", insertable=true, updatable=true)
	private Integer ordine;
	
	@Column(name="DOCUMENTO_DATA_INIZIO_VAL", insertable=true, updatable=true)
	private Date dataInizioValidita;
	
	@Column(name="DOCUMENTO_DATA_FINE_VAL", insertable=true, updatable=true)
	private Date dataFineValidita;
	
	@Column(name="DOCUMENTO_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="DOCUMENTO_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="DOCUMENTO_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="DOCUMENTO_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;

	@OneToOne(fetch=FetchType.LAZY, cascade=CascadeType.ALL, mappedBy=DocumentoProceduraField.FIELD_DOCUMENTO)
	private DocumentoProcedura documentoProcedura;
	
	@Formula(value=DocumentoSql.SQL_QUERY_NUMERO_OCCORRENZE_PIANI_ORGANIZZATIVI)
	private Long numeroOccorrenzePianiOrganizzativi;
	
	@Column(name="DOCUMENTO_IS_SEMPL", insertable=true, updatable=true)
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
	
	public Formato getFormato() {
		return formato;
	}
	
	public void setFormato(Formato formato) {
		this.formato = formato;
	}
	
	public TipologiaCaricamento getTipologiaCaricamento() {
		return tipologiaCaricamento;
	}
	
	public void setTipologiaCaricamento(TipologiaCaricamento tipologiaCaricamento) {
		this.tipologiaCaricamento = tipologiaCaricamento;
	}
	
	public TipologiaDocumento getTipologiaDocumento() {
		return tipologiaDocumento;
	}
	
	public void setTipologiaDocumento(TipologiaDocumento tipologiaDocumento) {
		this.tipologiaDocumento = tipologiaDocumento;
	}
	
	public Documento getDocumentoDaPrecaricare() {
		return documentoDaPrecaricare;
	}
	
	public void setDocumentoDaPrecaricare(Documento documentoDaPrecaricare) {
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
	
	public Integer getOrdine() {
		return ordine;
	}
	
	public void setOrdine(Integer ordine) {
		this.ordine = ordine;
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
	
	public DocumentoProcedura getDocumentoProcedura() {
		return documentoProcedura;
	}
	
	public void setDocumentoProcedura(DocumentoProcedura documentoProcedura) {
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