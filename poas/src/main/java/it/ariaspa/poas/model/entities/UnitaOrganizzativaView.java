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
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.JoinColumnOrFormula;
import org.hibernate.annotations.JoinColumnsOrFormulas;
import org.hibernate.annotations.JoinFormula;

@Immutable
@Entity
@Table(name="PS_UNITA_ORGANIZZATIVA_V")
public class UnitaOrganizzativaView implements Serializable {
	private static final long serialVersionUID = 3507608274146733931L;

	@Id
	@Column(name="UORG_KEY", insertable=true, updatable=false)
	private String key;
	
	@OneToOne(optional=false)
	@JoinColumn(name="UORG_POAS_KEY", referencedColumnName="POAS_KEY", insertable=true, updatable=false)
	private PianoOrganizzativo pianoOrganizzativo;
	
	@Column(name="UORG_DIPGEST_COD", insertable=true, updatable=true)
	private String codiceDipartimentoGestionale;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumnsOrFormulas({
		@JoinColumnOrFormula(column=@JoinColumn(name="UORG_PRESIDIO_COD", referencedColumnName="STRUTTURA_COD", insertable=true, updatable=false)),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT ENTE.ENTE_COD FROM PS_POAS_T POAS INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_KEY=POAS.POAS_ENTE_KEY WHERE POAS.POAS_KEY=UORG_POAS_KEY)", referencedColumnName="STRUTTURA_ENTE_COD")),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT STR_SRC.STRUTTURA_DATA_INIZIO_VAL FROM FL_STRUTTURA_T STR_SRC WHERE STR_SRC.STRUTTURA_ENTE_COD=(SELECT ENTE.ENTE_COD FROM PS_POAS_T POAS INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_KEY=POAS.POAS_ENTE_KEY WHERE POAS.POAS_KEY=UORG_POAS_KEY) AND UORG_PRESIDIO_COD=STR_SRC.STRUTTURA_COD AND UORG_DATA_INS BETWEEN STR_SRC.STRUTTURA_DATA_INIZIO_VAL AND STR_SRC.STRUTTURA_DATA_FINE_VAL)", referencedColumnName="STRUTTURA_DATA_INIZIO_VAL")),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT STR_SRC.STRUTTURA_DATA_FINE_VAL FROM FL_STRUTTURA_T STR_SRC WHERE STR_SRC.STRUTTURA_ENTE_COD=(SELECT ENTE.ENTE_COD FROM PS_POAS_T POAS INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_KEY=POAS.POAS_ENTE_KEY WHERE POAS.POAS_KEY=UORG_POAS_KEY) AND UORG_PRESIDIO_COD=STR_SRC.STRUTTURA_COD AND UORG_DATA_INS BETWEEN STR_SRC.STRUTTURA_DATA_INIZIO_VAL AND STR_SRC.STRUTTURA_DATA_FINE_VAL)", referencedColumnName="STRUTTURA_DATA_FINE_VAL"))
	})
	private PresidioSource presidioSource;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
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
	
	@OneToOne(optional=false)
	@JoinColumn(name="UORG_TIPOLOGIA_STRUTTURA_KEY", referencedColumnName="TIPOLOGIA_STRUTTURA_KEY", insertable=true, updatable=true)
	private TipologiaStruttura tipologiaStruttura;
	
	@OneToOne(optional=true)
	@JoinColumn(name="UORG_INCARICO_KEY", referencedColumnName="INCARICO_KEY", insertable=true, updatable=true)
	private Incarico incarico;
	
	@Column(name="UORG_FLAG_STAFF", insertable=true, updatable=true)
	private String flagStaff;
	
	@OneToOne(optional=true)
	@JoinColumn(name="UORG_AREA_KEY", referencedColumnName="AREA_KEY", insertable=true, updatable=true)
	private Area area;
	
	@Column(name="UORG_FLAG_FUNZIONE", insertable=true, updatable=true)
	private String flagFunzione;
	
	@OneToOne(optional=false)
	@JoinColumn(name="UORG_AZIONE_KEY", referencedColumnName="AZIONE_KEY", insertable=true, updatable=true)
	private Azione azione;
	
	@Column(name="UORG_DATA_ATTUAZIONE", insertable=true, updatable=true)
	private Date dataAttuazione;
	
	@Column(name="UORG_FLAG_APPROVAZIONE_DTA", insertable=true, updatable=true)
	private String flagApprovazioneDataAttuazione;
	
	@Column(name="UORG_DATA_TERMINE", insertable=true, updatable=true)
	private Date dataTermine;
	
	@Column(name="UORG_FLAG_APPROVAZIONE_DTT", insertable=true, updatable=true)
	private String flagApprovazioneDataTermine;
	
	@OneToOne(optional=false)
	@JoinColumn(name="UORG_CATEGORIA_KEY", referencedColumnName="CATEGORIA_KEY", insertable=true, updatable=true)
	private Categoria categoria;
	
	@Column(name="UORG_LIV2_COUNT")
	private Integer numeroUnitaOrganizzativeLivello2;
	
	@Column(name="UORG_FUNZIONI_COUNT")
	private Integer numeroFunzioni;
	
	@Column(name="UORG_DIPARTIMENTI_FUNZ_COUNT")
	private Integer numeroDipartimentiFunzionali;
	
	@Column(name="UORG_ORDINE", insertable=true, updatable=true)
	private Integer ordine;
	
	@Column(name="UORG_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="UORG_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="UORG_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="UORG_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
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
	
	public Integer getNumeroUnitaOrganizzativeLivello2() {
		return numeroUnitaOrganizzativeLivello2;
	}
	
	public void setNumeroUnitaOrganizzativeLivello2(Integer numeroUnitaOrganizzativeLivello2) {
		this.numeroUnitaOrganizzativeLivello2 = numeroUnitaOrganizzativeLivello2;
	}
	
	public Integer getNumeroFunzioni() {
		return numeroFunzioni;
	}
	
	public void setNumeroFunzioni(Integer numeroFunzioni) {
		this.numeroFunzioni = numeroFunzioni;
	}
	
	public Integer getNumeroDipartimentiFunzionali() {
		return numeroDipartimentiFunzionali;
	}
	
	public void setNumeroDipartimentiFunzionali(Integer numeroDipartimentiFunzionali) {
		this.numeroDipartimentiFunzionali = numeroDipartimentiFunzionali;
	}
	
	public Integer getOrdine() {
		return ordine;
	}
	
	public void setOrdine(Integer ordine) {
		this.ordine = ordine;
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