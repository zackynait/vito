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
import org.hibernate.annotations.Type;

import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaFunzioneField;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaRelField;

@Entity
@Table(name="PS_UNITA_ORGANIZZATIVA_T")
public class UnitaOrganizzativa implements Serializable {
	private static final long serialVersionUID = -5910227630885657780L;

	@Id
	@Column(name="UORG_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="UORG_POAS_KEY", referencedColumnName="POAS_KEY", insertable=true, updatable=false)
	private PianoOrganizzativo pianoOrganizzativo;
	
	@Column(name="UORG_DIPGEST_COD", insertable=true, updatable=true)
	private String codiceDipartimentoGestionale;
	
	@ManyToOne(optional=false, fetch=FetchType.EAGER)
	@JoinColumnsOrFormulas({
		@JoinColumnOrFormula(column=@JoinColumn(name="UORG_PRESIDIO_COD", referencedColumnName="STRUTTURA_COD", insertable=true, updatable=false)),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT ENTE.ENTE_COD FROM PS_POAS_T POAS INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_KEY=POAS.POAS_ENTE_KEY WHERE POAS.POAS_KEY=UORG_POAS_KEY)", referencedColumnName="STRUTTURA_ENTE_COD")),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT STR_SRC.STRUTTURA_DATA_INIZIO_VAL FROM FL_STRUTTURA_T STR_SRC INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_COD=STR_SRC.STRUTTURA_ENTE_COD INNER JOIN PS_POAS_T POAS ON POAS.POAS_ENTE_KEY=ENTE.ENTE_KEY WHERE POAS.POAS_KEY=UORG_POAS_KEY AND STR_SRC.STRUTTURA_COD=UORG_PRESIDIO_COD AND STR_SRC.STRUTTURA_ENTE_COD=ENTE.ENTE_COD AND UORG_DATA_INS BETWEEN STR_SRC.STRUTTURA_DATA_INIZIO_VAL AND STR_SRC.STRUTTURA_DATA_FINE_VAL)", referencedColumnName="STRUTTURA_DATA_INIZIO_VAL")),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT STR_SRC.STRUTTURA_DATA_FINE_VAL FROM FL_STRUTTURA_T STR_SRC INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_COD=STR_SRC.STRUTTURA_ENTE_COD INNER JOIN PS_POAS_T POAS ON POAS.POAS_ENTE_KEY=ENTE.ENTE_KEY WHERE POAS.POAS_KEY=UORG_POAS_KEY AND STR_SRC.STRUTTURA_COD=UORG_PRESIDIO_COD AND STR_SRC.STRUTTURA_ENTE_COD=ENTE.ENTE_COD AND UORG_DATA_INS BETWEEN STR_SRC.STRUTTURA_DATA_INIZIO_VAL AND STR_SRC.STRUTTURA_DATA_FINE_VAL)", referencedColumnName="STRUTTURA_DATA_FINE_VAL"))
	})
	private PresidioSource presidioSource;
	
	@ManyToOne(optional=false, fetch=FetchType.EAGER)
	@JoinColumnsOrFormulas({
		@JoinColumnOrFormula(column=@JoinColumn(name="UORG_STRUTTURA_COD", referencedColumnName="UORG_COD", insertable=true, updatable=false)),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT TIPO_ENTE.TIPOLOGIA_ENTE_COD FROM PS_POAS_T POAS INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_KEY=POAS.POAS_ENTE_KEY INNER JOIN PS_TIPOLOGIA_ENTE_T TIPO_ENTE ON TIPO_ENTE.TIPOLOGIA_ENTE_KEY=ENTE.ENTE_TIPOLOGIA_ENTE_KEY WHERE POAS.POAS_KEY=UORG_POAS_KEY)", referencedColumnName="UORG_TIPOLOGIA_ENTE_COD")),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT UORG_SRC.UORG_DATA_INIZIO_VAL FROM FL_UNITA_ORGANIZZATIVA_T UORG_SRC WHERE UORG_SRC.UORG_TIPOLOGIA_ENTE_COD=(SELECT TIPO_ENTE.TIPOLOGIA_ENTE_COD FROM PS_POAS_T POAS INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_KEY=POAS.POAS_ENTE_KEY INNER JOIN PS_TIPOLOGIA_ENTE_T TIPO_ENTE ON TIPO_ENTE.TIPOLOGIA_ENTE_KEY=ENTE.ENTE_TIPOLOGIA_ENTE_KEY WHERE POAS.POAS_KEY=UORG_POAS_KEY) AND UORG_STRUTTURA_COD=UORG_SRC.UORG_COD AND UORG_DATA_INS BETWEEN UORG_SRC.UORG_DATA_INIZIO_VAL AND UORG_SRC.UORG_DATA_FINE_VAL)", referencedColumnName="UORG_DATA_INIZIO_VAL")),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT UORG_SRC.UORG_DATA_FINE_VAL FROM FL_UNITA_ORGANIZZATIVA_T UORG_SRC WHERE UORG_SRC.UORG_TIPOLOGIA_ENTE_COD=(SELECT TIPO_ENTE.TIPOLOGIA_ENTE_COD FROM PS_POAS_T POAS INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_KEY=POAS.POAS_ENTE_KEY INNER JOIN PS_TIPOLOGIA_ENTE_T TIPO_ENTE ON TIPO_ENTE.TIPOLOGIA_ENTE_KEY=ENTE.ENTE_TIPOLOGIA_ENTE_KEY WHERE POAS.POAS_KEY=UORG_POAS_KEY) AND UORG_STRUTTURA_COD=UORG_SRC.UORG_COD AND UORG_DATA_INS BETWEEN UORG_SRC.UORG_DATA_INIZIO_VAL AND UORG_SRC.UORG_DATA_FINE_VAL)", referencedColumnName="UORG_DATA_FINE_VAL"))
	})
	private UnitaOrganizzativaSource unitaOrganizzativaSource;
	
	@Column(name="UORG_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="UORG_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="UORG_PROGRESSIVO", insertable=true, updatable=false)
	private Integer progressivo;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="UORG_TIPOLOGIA_STRUTTURA_KEY", referencedColumnName="TIPOLOGIA_STRUTTURA_KEY", insertable=true, updatable=true)
	private TipologiaStruttura tipologiaStruttura;
	
	@Column(name="UORG_FLAG_STAFF", insertable=true, updatable=true)
	private String flagStaff;
	
	@ManyToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumn(name="UORG_INCARICO_KEY", referencedColumnName="INCARICO_KEY", insertable=true, updatable=true)
	private Incarico incarico;
	
	@ManyToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumn(name="UORG_AREA_KEY", referencedColumnName="AREA_KEY", insertable=true, updatable=true)
	private Area area;
	
	@Column(name="UORG_INDIRIZZO", insertable=true, updatable=true)
	private String indirizzo;
	
	@ManyToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumn(name="UORG_PROVINCIA_KEY", referencedColumnName="PROV_KEY", insertable=true, updatable=true)
	private Provincia provincia;
	
	@ManyToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumn(name="UORG_COMUNE_KEY", referencedColumnName="COMUNE_KEY", insertable=true, updatable=true)
	private Comune comune;
	
	@Column(name="UORG_FLAG_FUNZIONE", insertable=true, updatable=true)
	private String flagFunzione;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="UORG_AZIONE_KEY", referencedColumnName="AZIONE_KEY", insertable=true, updatable=true)
	private Azione azione;
	
	@Type(type="org.hibernate.type.StringType")
	@Column(name="UORG_COMPETENZA", insertable=true, updatable=true)
	private String competenza;
	
	@Column(name="UORG_NOTA", insertable=true, updatable=true)
	private String nota;
	
	@Column(name="UORG_DATA_ATTUAZIONE", insertable=true, updatable=true)
	private Date dataAttuazione;
	
	@Column(name="UORG_FLAG_APPROVAZIONE_DTA", insertable=true, updatable=true)
	private String flagApprovazioneDataAttuazione;
	
	@Column(name="UORG_DATA_TERMINE", insertable=true, updatable=true)
	private Date dataTermine;
	
	@Column(name="UORG_FLAG_APPROVAZIONE_DTT", insertable=true, updatable=true)
	private String flagApprovazioneDataTermine;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="UORG_CATEGORIA_KEY", referencedColumnName="CATEGORIA_KEY", insertable=true, updatable=true)
	private Categoria categoria;
	
	@Column(name="UORG_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="UORG_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="UORG_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="UORG_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	@OneToOne(fetch=FetchType.EAGER, cascade=CascadeType.ALL, mappedBy=UnitaOrganizzativaRelField.FIELD_UNITA_ORGANIZZATIVA_LIVELLO_2, orphanRemoval=true)
	private UnitaOrganizzativaRel unitaOrganizzativaRel;
	
	@OneToMany(fetch=FetchType.LAZY, cascade=CascadeType.ALL, mappedBy=UnitaOrganizzativaRelField.FIELD_UNITA_ORGANIZZATIVA_LIVELLO_1, orphanRemoval=true)
	private Set<UnitaOrganizzativaRel> unitaOrganizzativeLivello2 = new LinkedHashSet<>();
	
	@OneToMany(fetch=FetchType.LAZY, cascade=CascadeType.ALL, mappedBy=UnitaOrganizzativaFunzioneField.FIELD_UNITA_ORGANIZZATIVA, orphanRemoval=true)
	private Set<UnitaOrganizzativaFunzione> unitaOrganizzativaFunzioni = new LinkedHashSet<>();
	
	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public PianoOrganizzativo getPianoOrganizzativo() {
		return pianoOrganizzativo;
	}

	public void setPianoOrganizzativo(PianoOrganizzativo pianoOrganizzativo) {
		this.pianoOrganizzativo = pianoOrganizzativo;
	}
	
	public String getCodiceDipartimentoGestionale() {
		return codiceDipartimentoGestionale;
	}
	
	public void setCodiceDipartimentoGestionale(String codiceDipartimentoGestionale) {
		this.codiceDipartimentoGestionale = codiceDipartimentoGestionale;
	}
	
	public PresidioSource getPresidioSource() {
		return presidioSource;
	}
	
	public void setPresidioSource(PresidioSource presidioSource) {
		this.presidioSource = presidioSource;
	}
	
	public UnitaOrganizzativaSource getUnitaOrganizzativaSource() {
		return unitaOrganizzativaSource;
	}
	
	public void setUnitaOrganizzativaSource(UnitaOrganizzativaSource unitaOrganizzativaSource) {
		this.unitaOrganizzativaSource = unitaOrganizzativaSource;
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

	public Integer getProgressivo() {
		return progressivo;
	}

	public void setProgressivo(Integer progressivo) {
		this.progressivo = progressivo;
	}

	public TipologiaStruttura getTipologiaStruttura() {
		return tipologiaStruttura;
	}

	public void setTipologiaStruttura(TipologiaStruttura tipologiaStruttura) {
		this.tipologiaStruttura = tipologiaStruttura;
	}
	
	public Incarico getIncarico() {
		return incarico;
	}

	public void setIncarico(Incarico incarico) {
		this.incarico = incarico;
	}
	
	public String getFlagStaff() {
		return flagStaff;
	}
	
	public void setFlagStaff(String flagStaff) {
		this.flagStaff = flagStaff;
	}
	
	public Area getArea() {
		return area;
	}
	
	public void setArea(Area area) {
		this.area = area;
	}
	
	public String getIndirizzo() {
		return indirizzo;
	}
	
	public void setIndirizzo(String indirizzo) {
		this.indirizzo = indirizzo;
	}
	
	public Provincia getProvincia() {
		return provincia;
	}
	
	public void setProvincia(Provincia provincia) {
		this.provincia = provincia;
	}
	
	public Comune getComune() {
		return comune;
	}
	
	public void setComune(Comune comune) {
		this.comune = comune;
	}
	
	public String getFlagFunzione() {
		return flagFunzione;
	}
	
	public void setFlagFunzione(String flagFunzione) {
		this.flagFunzione = flagFunzione;
	}
	
	public Azione getAzione() {
		return azione;
	}

	public void setAzione(Azione azione) {
		this.azione = azione;
	}

	public String getCompetenza() {
		return competenza;
	}

	public void setCompetenza(String competenza) {
		this.competenza = competenza;
	}

	public String getNota() {
		return nota;
	}

	public void setNota(String nota) {
		this.nota = nota;
	}

	public Date getDataAttuazione() {
		return dataAttuazione;
	}

	public void setDataAttuazione(Date dataAttuazione) {
		this.dataAttuazione = dataAttuazione;
	}
	
	public String getFlagApprovazioneDataAttuazione() {
		return flagApprovazioneDataAttuazione;
	}
	
	public void setFlagApprovazioneDataAttuazione(String flagApprovazioneDataAttuazione) {
		this.flagApprovazioneDataAttuazione = flagApprovazioneDataAttuazione;
	}

	public Date getDataTermine() {
		return dataTermine;
	}

	public void setDataTermine(Date dataTermine) {
		this.dataTermine = dataTermine;
	}

	public String getFlagApprovazioneDataTermine() {
		return flagApprovazioneDataTermine;
	}
	
	public void setFlagApprovazioneDataTermine(String flagApprovazioneDataTermine) {
		this.flagApprovazioneDataTermine = flagApprovazioneDataTermine;
	}

	public Categoria getCategoria() {
		return categoria;
	}
	
	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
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
	
	public UnitaOrganizzativaRel getUnitaOrganizzativaRel() {
		return unitaOrganizzativaRel;
	}
	
	public void setUnitaOrganizzativaRel(UnitaOrganizzativaRel unitaOrganizzativaRel) {
		this.unitaOrganizzativaRel = unitaOrganizzativaRel;
	}

	public Set<UnitaOrganizzativaRel> getUnitaOrganizzativeLivello2() {
		return unitaOrganizzativeLivello2;
	}
	
	public void setUnitaOrganizzativeLivello2(Set<UnitaOrganizzativaRel> unitaOrganizzativeLivello2) {
		this.unitaOrganizzativeLivello2 = unitaOrganizzativeLivello2;
	}
	
	public Set<UnitaOrganizzativaFunzione> getUnitaOrganizzativaFunzioni() {
		return unitaOrganizzativaFunzioni;
	}
	
	public void setUnitaOrganizzativaFunzioni(Set<UnitaOrganizzativaFunzione> unitaOrganizzativaFunzioni) {
		this.unitaOrganizzativaFunzioni.addAll(unitaOrganizzativaFunzioni);
	}
}