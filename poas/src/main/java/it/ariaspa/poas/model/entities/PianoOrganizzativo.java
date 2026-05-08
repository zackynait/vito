package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.JoinColumnOrFormula;
import org.hibernate.annotations.JoinColumnsOrFormulas;
import org.hibernate.annotations.JoinFormula;
import org.hibernate.annotations.SortComparator;

import it.ariaspa.poas.app.generals.comparators.PianoOrganizzativoDocumentoComparator;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoDocumentoField;

@Entity
@Table(name="PS_POAS_T")
public class PianoOrganizzativo implements Serializable {
	private static final long serialVersionUID = -4099334848685761510L;

	@Id
	@Column(name="POAS_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="POAS_ENTE_KEY", referencedColumnName="ENTE_KEY", insertable=true, updatable=false)
	private Ente ente;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="POAS_TEMPO_KEY", referencedColumnName="TEMPO_KEY", insertable=true, updatable=false)
	private Tempo tempo;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="POAS_VERSIONE_KEY", referencedColumnName="VERSIONE_KEY", insertable=true, updatable=false)
	private Versione versione;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="POAS_STATO_KEY", referencedColumnName="STATO_KEY", insertable=true, updatable=false)
	private Stato stato;
	
	@ManyToOne(optional=true)
	@JoinColumn(name="POAS_APPR_STATO_KEY", referencedColumnName="STATO_KEY", insertable=true, updatable=false)
	private Stato statoApprovazione;
	
	@Column(name="POAS_DATA_INIZIO_PROT", insertable=true, updatable=true)
	private Date dataInizioProtocollazione;
	
	@Column(name="POAS_DATA_FINE_PROT", insertable=true, updatable=true)
	private Date dataFineProtocollazione;
	
	@Column(name="POAS_DATA_APPROVAZIONE", insertable=true, updatable=true)
	private Date dataApprovazione;
	
	@Column(name="POAS_UUID_DELIBERA", insertable=true, updatable=true)
	private String codiceProcessoDelibera;
	
	@Column(name="POAS_NUM_DELIBERA", insertable=true, updatable=true)
	private String numeroDelibera;
	
	@Column(name="POAS_DATA_INIZIO_VAL", insertable=true, updatable=true)
	private Date dataInizioValidita;

	@Column(name="POAS_DATA_FINE_VAL", insertable=true, updatable=true)
	private Date dataFineValidita;
	
	@Column(name="POAS_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="POAS_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="POAS_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="POAS_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	@Column(name="POAS_IS_SEMPLIFICATO", insertable=true, updatable=true)
	private String isSimplified;
	
	@OneToMany(fetch=FetchType.LAZY, cascade=CascadeType.ALL, mappedBy=PianoOrganizzativoDocumentoField.FIELD_PIANO_ORGANIZZATIVO, orphanRemoval=true)
	@SortComparator(value=PianoOrganizzativoDocumentoComparator.class)
	private Set<PianoOrganizzativoDocumento> pianoOrganizzativoDocumenti = new LinkedHashSet<>();
	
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
	
	public Stato getStatoApprovazione() {
		return statoApprovazione;
	}
	
	public void setStatoApprovazione(Stato statoApprovazione) {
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
	
	public Set<PianoOrganizzativoDocumento> getPianoOrganizzativoDocumenti() {
		return pianoOrganizzativoDocumenti;
	}
	
	public void setPianoOrganizzativoDocumenti(Set<PianoOrganizzativoDocumento> pianoOrganizzativoDocumenti) {
		this.pianoOrganizzativoDocumenti = pianoOrganizzativoDocumenti;
	}
	
	public PianoOrganizzativoProtocollo getUltimaProtocollazione() {
		return ultimaProtocollazione;
	}
	
	public void setUltimaProtocollazione(PianoOrganizzativoProtocollo ultimaProtocollazione) {
		this.ultimaProtocollazione = ultimaProtocollazione;
	}
	
	public String getIsSimplified() {
		return isSimplified;
	}
	
	public void setIsSimplified(String isSimplified) {
		this.isSimplified = isSimplified;
	}
}