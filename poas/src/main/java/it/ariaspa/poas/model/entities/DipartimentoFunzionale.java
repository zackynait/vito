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
import javax.persistence.OrderBy;
import javax.persistence.Table;

import org.hibernate.annotations.JoinColumnOrFormula;
import org.hibernate.annotations.JoinColumnsOrFormulas;
import org.hibernate.annotations.JoinFormula;
import org.hibernate.annotations.Type;

import it.ariaspa.poas.model.generals.fields.DipartimentoFunzionaleEnteField;
import it.ariaspa.poas.model.generals.fields.DipartimentoFunzionaleFunzioneField;
import it.ariaspa.poas.model.generals.fields.DipartimentoFunzionaleUnitaOrganizzativaField;

@Entity
@Table(name="PS_DIPARTIMENTO_FUNZ_T")
public class DipartimentoFunzionale implements Serializable {
	private static final long serialVersionUID = 6273256250087502012L;

	@Id
	@Column(name="DIPFUNZ_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="DIPFUNZ_POAS_KEY", referencedColumnName="POAS_KEY", insertable=true, updatable=false)
	private PianoOrganizzativo pianoOrganizzativo;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumnsOrFormulas({
		@JoinColumnOrFormula(column=@JoinColumn(name="DIPFUNZ_DIP_COD", referencedColumnName="DIP_COD", insertable=true, updatable=false)),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT DIPFUN_SRC.DIP_DATA_INIZIO_VAL FROM FL_DIPARTIMENTO_FUNZ_REL_T DIPFUN_REL_SRC RIGHT JOIN FL_DIPARTIMENTO_FUNZ_T DIPFUN_SRC ON DIPFUN_SRC.DIP_COD=DIPFUN_REL_SRC.DFREL_DIP_COD AND DIPFUN_SRC.DIP_DATA_INIZIO_VAL=DIPFUN_REL_SRC.DFREL_DATA_INIZIO_VAL AND DIPFUN_SRC.DIP_DATA_FINE_VAL=DIPFUN_REL_SRC.DFREL_DATA_FINE_VAL WHERE DIPFUN_REL_SRC.DFREL_CATEGORIA_COD=(SELECT CAT.CATEGORIA_COD FROM PS_CATEGORIA_T CAT WHERE CAT.CATEGORIA_KEY=DIPFUNZ_CATEGORIA_KEY) AND DIPFUN_REL_SRC.DFREL_TIPOLOGIA_ENTE_COD=(SELECT TIPO_ENTE.TIPOLOGIA_ENTE_COD FROM PS_POAS_T POAS INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_KEY=POAS.POAS_ENTE_KEY INNER JOIN PS_TIPOLOGIA_ENTE_T TIPO_ENTE ON TIPO_ENTE.TIPOLOGIA_ENTE_KEY=ENTE.ENTE_TIPOLOGIA_ENTE_KEY WHERE POAS.POAS_KEY=DIPFUNZ_POAS_KEY) AND DIPFUNZ_DIP_COD=DIPFUN_SRC.DIP_COD AND DIPFUNZ_DATA_INS BETWEEN DIPFUN_SRC.DIP_DATA_INIZIO_VAL AND DIPFUN_SRC.DIP_DATA_FINE_VAL)", referencedColumnName="DIP_DATA_INIZIO_VAL")),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT DIPFUN_SRC.DIP_DATA_FINE_VAL FROM FL_DIPARTIMENTO_FUNZ_REL_T DIPFUN_REL_SRC RIGHT JOIN FL_DIPARTIMENTO_FUNZ_T DIPFUN_SRC ON DIPFUN_SRC.DIP_COD=DIPFUN_REL_SRC.DFREL_DIP_COD AND DIPFUN_SRC.DIP_DATA_INIZIO_VAL=DIPFUN_REL_SRC.DFREL_DATA_INIZIO_VAL AND DIPFUN_SRC.DIP_DATA_FINE_VAL=DIPFUN_REL_SRC.DFREL_DATA_FINE_VAL WHERE DIPFUN_REL_SRC.DFREL_CATEGORIA_COD=(SELECT CAT.CATEGORIA_COD FROM PS_CATEGORIA_T CAT WHERE CAT.CATEGORIA_KEY=DIPFUNZ_CATEGORIA_KEY) AND DIPFUN_REL_SRC.DFREL_TIPOLOGIA_ENTE_COD=(SELECT TIPO_ENTE.TIPOLOGIA_ENTE_COD FROM PS_POAS_T POAS INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_KEY=POAS.POAS_ENTE_KEY INNER JOIN PS_TIPOLOGIA_ENTE_T TIPO_ENTE ON TIPO_ENTE.TIPOLOGIA_ENTE_KEY=ENTE.ENTE_TIPOLOGIA_ENTE_KEY WHERE POAS.POAS_KEY=DIPFUNZ_POAS_KEY) AND DIPFUNZ_DIP_COD=DIPFUN_SRC.DIP_COD AND DIPFUNZ_DATA_INS BETWEEN DIPFUN_SRC.DIP_DATA_INIZIO_VAL AND DIPFUN_SRC.DIP_DATA_FINE_VAL)", referencedColumnName="DIP_DATA_FINE_VAL"))
	})
	private DipartimentoFunzionaleSource dipartimentoFunzionaleSource;
	
	@Column(name="DIPFUNZ_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="DIPFUNZ_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="DIPFUNZ_PROGRESSIVO", insertable=true, updatable=false)
	private Integer progressivo;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="DIPFUNZ_CATEGORIA_KEY", referencedColumnName="CATEGORIA_KEY", insertable=true, updatable=true)
	private Categoria categoria;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="DIPFUNZ_DIREZIONE_KEY", referencedColumnName="DIREZIONE_KEY", insertable=true, updatable=true)
	private Direzione direzione;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="DIPFUNZ_AZIONE_KEY", referencedColumnName="AZIONE_KEY", insertable=true, updatable=true)
	private Azione azione;
	
	@Type(type="org.hibernate.type.StringType")
	@Column(name="DIPFUNZ_COMPETENZA", insertable=true, updatable=true)
	private String competenza;
	
	@Column(name="DIPFUNZ_NOTA", insertable=true, updatable=true)
	private String nota;
	
	@Column(name="DIPFUNZ_DATA_ATTUAZIONE", insertable=true, updatable=true)
	private Date dataAttuazione;
	
	@Column(name="DIPFUNZ_FLAG_APPROVAZIONE_DTA", insertable=true, updatable=true)
	private String flagApprovazioneDataAttuazione;
	
	@Column(name="DIPFUNZ_DATA_TERMINE", insertable=true, updatable=true)
	private Date dataTermine;
	
	@Column(name="DIPFUNZ_FLAG_APPROVAZIONE_DTT", insertable=true, updatable=true)
	private String flagApprovazioneDataTermine;
	
	@Column(name="DIPFUNZ_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="DIPFUNZ_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="DIPFUNZ_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="DIPFUNZ_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	@OneToMany(fetch=FetchType.LAZY, cascade=CascadeType.ALL, mappedBy=DipartimentoFunzionaleEnteField.FIELD_DIPARTIMENTO_FUNZIONALE, orphanRemoval=true)
	@OrderBy("DFE_ORDINE ASC")
	private Set<DipartimentoFunzionaleEnte> dipartimentoFunzionaleEnti = new LinkedHashSet<>();

	@OneToMany(fetch=FetchType.LAZY, cascade=CascadeType.ALL, mappedBy=DipartimentoFunzionaleUnitaOrganizzativaField.FIELD_DIPARTIMENTO_FUNZIONALE, orphanRemoval=true)
	private Set<DipartimentoFunzionaleUnitaOrganizzativa> dipartimentoFunzionaleUnitaOrganizzative = new LinkedHashSet<>();

	@OneToMany(fetch=FetchType.LAZY, cascade=CascadeType.ALL, mappedBy=DipartimentoFunzionaleFunzioneField.FIELD_DIPARTIMENTO_FUNZIONALE, orphanRemoval=true)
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

	public DipartimentoFunzionaleSource getDipartimentoFunzionaleSource() {
		return dipartimentoFunzionaleSource;
	}
	
	public void setDipartimentoFunzionaleSource(DipartimentoFunzionaleSource dipartimentoFunzionaleSource) {
		this.dipartimentoFunzionaleSource = dipartimentoFunzionaleSource;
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
	
	public Categoria getCategoria() {
		return categoria;
	}
	
	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public Direzione getDirezione() {
		return direzione;
	}

	public void setDirezione(Direzione direzione) {
		this.direzione = direzione;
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

	public Set<DipartimentoFunzionaleEnte> getDipartimentoFunzionaleEnti() {
		return dipartimentoFunzionaleEnti;
	}

	public void setDipartimentoFunzionaleEnti(Set<DipartimentoFunzionaleEnte> dipartimentoFunzionaleEnti) {
		this.dipartimentoFunzionaleEnti = dipartimentoFunzionaleEnti;
	}
	
	public Set<DipartimentoFunzionaleUnitaOrganizzativa> getDipartimentoFunzionaleUnitaOrganizzative() {
		return dipartimentoFunzionaleUnitaOrganizzative;
	}

	public void setDipartimentoFunzionaleUnitaOrganizzative(Set<DipartimentoFunzionaleUnitaOrganizzativa> dipartimentoFunzionaleUnitaOrganizzative) {
		this.dipartimentoFunzionaleUnitaOrganizzative = dipartimentoFunzionaleUnitaOrganizzative;
	}
	
	public Set<DipartimentoFunzionaleFunzione> getDipartimentoFunzionaleFunzioni() {
		return dipartimentoFunzionaleFunzioni;
	}
	
	public void setDipartimentoFunzionaleFunzioni(Set<DipartimentoFunzionaleFunzione> dipartimentoFunzionaleFunzioni) {
		this.dipartimentoFunzionaleFunzioni = dipartimentoFunzionaleFunzioni;
	}
}