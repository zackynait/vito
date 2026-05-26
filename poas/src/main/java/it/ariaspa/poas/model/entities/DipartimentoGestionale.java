package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Formula;
import org.hibernate.annotations.JoinColumnOrFormula;
import org.hibernate.annotations.JoinColumnsOrFormulas;
import org.hibernate.annotations.JoinFormula;
import org.hibernate.annotations.Type;

import it.ariaspa.poas.model.generals.queries.DipartimentoGestionaleSql;

@Entity
@Table(name="PS_DIPARTIMENTO_GEST_T")
public class DipartimentoGestionale implements Serializable {
	private static final long serialVersionUID = 44619819554775600L;

	@Id
	@Column(name="DIPGEST_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="DIPGEST_POAS_KEY", referencedColumnName="POAS_KEY", insertable=true, updatable=false)
	private PianoOrganizzativo pianoOrganizzativo;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumnsOrFormulas({
		@JoinColumnOrFormula(column=@JoinColumn(name="DIPGEST_DIP_COD", referencedColumnName="DIP_COD", insertable=true, updatable=false)),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT TIPO_ENTE.TIPOLOGIA_ENTE_COD FROM PS_POAS_T POAS INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_KEY=POAS.POAS_ENTE_KEY INNER JOIN PS_TIPOLOGIA_ENTE_T TIPO_ENTE ON TIPO_ENTE.TIPOLOGIA_ENTE_KEY=ENTE.ENTE_TIPOLOGIA_ENTE_KEY WHERE POAS.POAS_KEY=DIPGEST_POAS_KEY)", referencedColumnName="DIP_TIPOLOGIA_ENTE_COD")),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT DIP_SRC.DIP_DATA_INIZIO_VAL FROM FL_DIPARTIMENTO_GEST_T DIP_SRC WHERE DIP_SRC.DIP_TIPOLOGIA_ENTE_COD=(SELECT TIPO_ENTE.TIPOLOGIA_ENTE_COD FROM PS_POAS_T POAS INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_KEY=POAS.POAS_ENTE_KEY INNER JOIN  PS_TIPOLOGIA_ENTE_T TIPO_ENTE ON TIPO_ENTE.TIPOLOGIA_ENTE_KEY=ENTE.ENTE_TIPOLOGIA_ENTE_KEY WHERE POAS.POAS_KEY=DIPGEST_POAS_KEY) AND DIPGEST_DIP_COD=DIP_SRC.DIP_COD AND DIPGEST_DATA_INS BETWEEN DIP_SRC.DIP_DATA_INIZIO_VAL AND DIP_SRC.DIP_DATA_FINE_VAL)", referencedColumnName="DIP_DATA_INIZIO_VAL")),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT DIP_SRC.DIP_DATA_FINE_VAL FROM FL_DIPARTIMENTO_GEST_T DIP_SRC WHERE DIP_SRC.DIP_TIPOLOGIA_ENTE_COD=(SELECT TIPO_ENTE.TIPOLOGIA_ENTE_COD FROM PS_POAS_T POAS INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_KEY=POAS.POAS_ENTE_KEY INNER JOIN  PS_TIPOLOGIA_ENTE_T TIPO_ENTE ON TIPO_ENTE.TIPOLOGIA_ENTE_KEY=ENTE.ENTE_TIPOLOGIA_ENTE_KEY WHERE POAS.POAS_KEY=DIPGEST_POAS_KEY) AND DIPGEST_DIP_COD=DIP_SRC.DIP_COD AND DIPGEST_DATA_INS BETWEEN DIP_SRC.DIP_DATA_INIZIO_VAL AND DIP_SRC.DIP_DATA_FINE_VAL)", referencedColumnName="DIP_DATA_FINE_VAL"))
	})
	private DipartimentoGestionaleSource dipartimentoGestionaleSource;
	
	@Column(name="DIPGEST_COD", insertable=true, updatable=false)
	private String codice;
	
	@Column(name="DIPGEST_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@Column(name="DIPGEST_PROGRESSIVO", insertable=true, updatable=false)
	private Integer progressivo;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="DIPGEST_DIREZIONE_KEY", referencedColumnName="DIREZIONE_KEY", insertable=true, updatable=true)
	private Direzione direzione;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="DIPGEST_AZIONE_KEY", referencedColumnName="AZIONE_KEY", insertable=true, updatable=true)
	private Azione azione;
	
	@Type(type="org.hibernate.type.StringType")
	@Column(name="DIPGEST_COMPETENZA", insertable=true, updatable=true)
	private String competenza;
	
	@Column(name="DIPGEST_NOTA", insertable=true, updatable=true)
	private String nota;
	
	@Column(name="DIPGEST_DATA_ATTUAZIONE", insertable=true, updatable=true)
	private Date dataAttuazione;
	
	@Column(name="DIPGEST_FLAG_APPROVAZIONE_DTA", insertable=true, updatable=true)
	private String flagApprovazioneDataAttuazione;
	
	@Column(name="DIPGEST_DATA_TERMINE", insertable=true, updatable=true)
	private Date dataTermine;

	@Column(name="DIPGEST_FLAG_APPROVAZIONE_DTT", insertable=true, updatable=true)
	private String flagApprovazioneDataTermine;
	
	@Column(name="DIPGEST_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="DIPGEST_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="DIPGEST_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="DIPGEST_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;

	@Formula(value=DipartimentoGestionaleSql.SQL_QUERY_NUMERO_UNITA_ORGANIZZATIVE)
	private Integer numeroUnitaOrganizzative;
	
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

	public DipartimentoGestionaleSource getDipartimentoGestionaleSource() {
		return dipartimentoGestionaleSource;
	}
	
	public void setDipartimentoGestionaleSource(DipartimentoGestionaleSource dipartimentoGestionaleSource) {
		this.dipartimentoGestionaleSource = dipartimentoGestionaleSource;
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
	
	public Integer getNumeroUnitaOrganizzative() {
		return numeroUnitaOrganizzative;
	}
	
	public void setNumeroUnitaOrganizzative(Integer numeroUnitaOrganizzative) {
		this.numeroUnitaOrganizzative = numeroUnitaOrganizzative;
	}
}