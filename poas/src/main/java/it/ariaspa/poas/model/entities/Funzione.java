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
import javax.persistence.Table;

import org.hibernate.annotations.JoinColumnOrFormula;
import org.hibernate.annotations.JoinColumnsOrFormulas;
import org.hibernate.annotations.JoinFormula;
import org.hibernate.annotations.Type;

import it.ariaspa.poas.model.generals.fields.DipartimentoFunzionaleFunzioneField;

@Entity
@Table(name="PS_FUNZIONE_T")
public class Funzione implements Serializable {
	private static final long serialVersionUID = 7595739152233510191L;

	@Id
	@Column(name="FUNZ_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="FUNZ_POAS_KEY", referencedColumnName="POAS_KEY", insertable=true, updatable=false)
	private PianoOrganizzativo pianoOrganizzativo;
	
	@Column(name="FUNZ_STAFF_COD", insertable=true, updatable=false)
	private String codiceStaffSource;
	
	@Column(name="FUNZ_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="FUNZ_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="FUNZ_PROGRESSIVO", insertable=true, updatable=false)
	private Integer progressivo;
	
	@ManyToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumn(name="FUNZ_UORG_KEY", referencedColumnName="UORG_KEY", insertable=true, updatable=true)
	private UnitaOrganizzativa unitaOrganizzativa;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="FUNZ_AZIONE_KEY", referencedColumnName="AZIONE_KEY", insertable=true, updatable=true)
	private Azione azione;
	
	@Type(type="org.hibernate.type.StringType")
	@Column(name="FUNZ_COMPETENZA", insertable=true, updatable=true)
	private String competenza;
	
	@Column(name="FUNZ_NOTA", insertable=true, updatable=true)
	private String nota;
	
	@Column(name="FUNZ_DATA_ATTUAZIONE", insertable=true, updatable=true)
	private Date dataAttuazione;
	
	@Column(name="FUNZ_FLAG_APPROVAZIONE_DTA", insertable=true, updatable=true)
	private String flagApprovazioneDataAttuazione;
	
	@Column(name="FUNZ_DATA_TERMINE", insertable=true, updatable=true)
	private Date dataTermine;
	
	@Column(name="FUNZ_FLAG_APPROVAZIONE_DTT", insertable=true, updatable=true)
	private String flagApprovazioneDataTermine;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="FUNZ_CATEGORIA_KEY", referencedColumnName="CATEGORIA_KEY", insertable=true, updatable=true)
	private Categoria categoria;
	
	@Column(name="FUNZ_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="FUNZ_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="FUNZ_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="FUNZ_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumnsOrFormulas({
		@JoinColumnOrFormula(column=@JoinColumn(name="FUNZ_FUNZIONE_COD", referencedColumnName="FUNZ_COD", insertable=true, updatable=false)),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT FUN_SRC.FUNZ_DATA_INIZIO_VAL FROM FL_FUNZIONE_REL_T FUN_REL_SRC INNER JOIN PS_TIPOLOGIA_ENTE_T TIPO_ENTE ON TIPO_ENTE.TIPOLOGIA_ENTE_COD=FUN_REL_SRC.FREL_TIPOLOGIA_ENTE_COD INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_TIPOLOGIA_ENTE_KEY=TIPO_ENTE.TIPOLOGIA_ENTE_KEY INNER JOIN PS_POAS_T POAS ON POAS.POAS_ENTE_KEY=ENTE.ENTE_KEY RIGHT JOIN FL_FUNZIONE_T FUN_SRC ON FUN_SRC.FUNZ_COD=FUN_REL_SRC.FREL_FUNZ_COD AND FUN_SRC.FUNZ_DATA_INIZIO_VAL=FUN_REL_SRC.FREL_DATA_INIZIO_VAL AND FUN_SRC.FUNZ_DATA_FINE_VAL=FUN_REL_SRC.FREL_DATA_FINE_VAL WHERE (FUN_SRC.FUNZ_FLAG_DEFAULT='Y' AND FUN_SRC.FUNZ_COD=FUNZ_FUNZIONE_COD) OR (FUN_REL_SRC.FREL_CATEGORIA_COD=(SELECT CAT.CATEGORIA_COD FROM PS_CATEGORIA_T CAT WHERE CAT.CATEGORIA_KEY=FUNZ_CATEGORIA_KEY) AND FUN_REL_SRC.FREL_TIPOLOGIA_ENTE_COD=TIPO_ENTE.TIPOLOGIA_ENTE_COD AND FUNZ_FUNZIONE_COD=FUN_REL_SRC.FREL_FUNZ_COD AND FUNZ_DATA_INS BETWEEN FUN_REL_SRC.FREL_DATA_INIZIO_VAL AND FUN_REL_SRC.FREL_DATA_FINE_VAL) AND POAS.POAS_KEY=FUNZ_POAS_KEY)", referencedColumnName="FUNZ_DATA_INIZIO_VAL")),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT FUN_SRC.FUNZ_DATA_FINE_VAL FROM FL_FUNZIONE_REL_T FUN_REL_SRC INNER JOIN PS_TIPOLOGIA_ENTE_T TIPO_ENTE ON TIPO_ENTE.TIPOLOGIA_ENTE_COD=FUN_REL_SRC.FREL_TIPOLOGIA_ENTE_COD	INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_TIPOLOGIA_ENTE_KEY=TIPO_ENTE.TIPOLOGIA_ENTE_KEY INNER JOIN PS_POAS_T POAS ON POAS.POAS_ENTE_KEY=ENTE.ENTE_KEY RIGHT JOIN FL_FUNZIONE_T FUN_SRC ON FUN_SRC.FUNZ_COD=FUN_REL_SRC.FREL_FUNZ_COD AND FUN_SRC.FUNZ_DATA_INIZIO_VAL=FUN_REL_SRC.FREL_DATA_INIZIO_VAL AND FUN_SRC.FUNZ_DATA_FINE_VAL=FUN_REL_SRC.FREL_DATA_FINE_VAL WHERE (FUN_SRC.FUNZ_FLAG_DEFAULT='Y' AND FUN_SRC.FUNZ_COD=FUNZ_FUNZIONE_COD) OR (FUN_REL_SRC.FREL_CATEGORIA_COD=(SELECT CAT.CATEGORIA_COD FROM PS_CATEGORIA_T CAT WHERE CAT.CATEGORIA_KEY=FUNZ_CATEGORIA_KEY) AND FUN_REL_SRC.FREL_TIPOLOGIA_ENTE_COD=TIPO_ENTE.TIPOLOGIA_ENTE_COD AND FUNZ_FUNZIONE_COD=FUN_REL_SRC.FREL_FUNZ_COD AND FUNZ_DATA_INS BETWEEN FUN_REL_SRC.FREL_DATA_INIZIO_VAL AND FUN_REL_SRC.FREL_DATA_FINE_VAL) AND POAS.POAS_KEY=FUNZ_POAS_KEY)", referencedColumnName="FUNZ_DATA_FINE_VAL"))
	})
	private FunzioneSource funzioneSource;
	
	@OneToMany(fetch=FetchType.LAZY, cascade=CascadeType.ALL, mappedBy=DipartimentoFunzionaleFunzioneField.FIELD_FUNZIONE)
	private Set<DipartimentoFunzionaleFunzione> dipartimentoFunzionaleFunzioni = new LinkedHashSet<>();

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

	public String getCodiceStaffSource() {
		return codiceStaffSource;
	}
	
	public void setCodiceStaffSource(String codiceStaffSource) {
		this.codiceStaffSource = codiceStaffSource;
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
	
	public UnitaOrganizzativa getUnitaOrganizzativa() {
		return unitaOrganizzativa;
	}
	
	public void setUnitaOrganizzativa(UnitaOrganizzativa unitaOrganizzativa) {
		this.unitaOrganizzativa = unitaOrganizzativa;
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
	
	public FunzioneSource getFunzioneSource() {
		return funzioneSource;
	}
	
	public void setFunzioneSource(FunzioneSource funzioneSource) {
		this.funzioneSource = funzioneSource;
	}
	
	public Set<DipartimentoFunzionaleFunzione> getDipartimentoFunzionaleFunzioni() {
		return dipartimentoFunzionaleFunzioni;
	}
	
	public void setDipartimentoFunzionaleFunzioni(Set<DipartimentoFunzionaleFunzione> dipartimentoFunzionaleFunzioni) {
		this.dipartimentoFunzionaleFunzioni.addAll(dipartimentoFunzionaleFunzioni);
	}
}