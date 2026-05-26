package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.JoinColumnOrFormula;
import org.hibernate.annotations.JoinColumnsOrFormulas;
import org.hibernate.annotations.JoinFormula;

@Entity
@Table(name="PS_UNITA_ORGANIZZATIVA_FUNZ_T")
public class UnitaOrganizzativaFunzione implements Serializable {
	private static final long serialVersionUID = 5530287833909751729L;

	@Id
	@Column(name="UFUN_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="UFUN_UORG_KEY", referencedColumnName="UORG_KEY", insertable=true, updatable=false)
	private UnitaOrganizzativa unitaOrganizzativa;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumnsOrFormulas({
		@JoinColumnOrFormula(column=@JoinColumn(name="UFUN_FUNZIONE_COD", referencedColumnName="FUNZ_COD", insertable=true, updatable=false)),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT CASE WHEN FUN_REL_SRC.FREL_DATA_INIZIO_VAL IS NOT NULL THEN FUN_REL_SRC.FREL_DATA_INIZIO_VAL ELSE FUN.FUNZ_DATA_INIZIO_VAL END FROM FL_FUNZIONE_REL_T FUN_REL_SRC INNER JOIN PS_TIPOLOGIA_ENTE_T TIPO_ENTE ON TIPO_ENTE.TIPOLOGIA_ENTE_COD=FUN_REL_SRC.FREL_TIPOLOGIA_ENTE_COD INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_TIPOLOGIA_ENTE_KEY=TIPO_ENTE.TIPOLOGIA_ENTE_KEY INNER JOIN PS_POAS_T POAS ON POAS.POAS_ENTE_KEY=ENTE.ENTE_KEY RIGHT JOIN FL_FUNZIONE_T FUN ON FUN.FUNZ_COD=FUN_REL_SRC.FREL_FUNZ_COD AND FUN.FUNZ_DATA_INIZIO_VAL=FUN_REL_SRC.FREL_DATA_INIZIO_VAL AND FUN.FUNZ_DATA_FINE_VAL=FUN_REL_SRC.FREL_DATA_FINE_VAL WHERE (FUN.FUNZ_FLAG_DEFAULT='Y' AND FUN.FUNZ_COD=UFUN_FUNZIONE_COD) OR (FUN_REL_SRC.FREL_CATEGORIA_COD=(SELECT CAT.CATEGORIA_COD FROM PS_CATEGORIA_T CAT WHERE CAT.CATEGORIA_KEY=(SELECT UORG.UORG_CATEGORIA_KEY FROM PS_UNITA_ORGANIZZATIVA_T UORG WHERE UORG.UORG_KEY=UFUN_UORG_KEY)) AND FUN_REL_SRC.FREL_TIPOLOGIA_ENTE_COD=TIPO_ENTE.TIPOLOGIA_ENTE_COD AND UFUN_FUNZIONE_COD=FUN_REL_SRC.FREL_FUNZ_COD AND UFUN_DATA_INS BETWEEN FUN_REL_SRC.FREL_DATA_INIZIO_VAL AND FUN_REL_SRC.FREL_DATA_FINE_VAL) AND POAS.POAS_KEY=(SELECT UORG.UORG_POAS_KEY FROM PS_UNITA_ORGANIZZATIVA_T UORG WHERE UORG.UORG_KEY=UFUN_UORG_KEY))", referencedColumnName="FUNZ_DATA_INIZIO_VAL")),
		@JoinColumnOrFormula(formula=@JoinFormula(value="(SELECT CASE WHEN FUN_REL_SRC.FREL_DATA_FINE_VAL IS NOT NULL THEN FUN_REL_SRC.FREL_DATA_FINE_VAL ELSE FUN.FUNZ_DATA_FINE_VAL END FROM FL_FUNZIONE_REL_T FUN_REL_SRC INNER JOIN PS_TIPOLOGIA_ENTE_T TIPO_ENTE ON TIPO_ENTE.TIPOLOGIA_ENTE_COD=FUN_REL_SRC.FREL_TIPOLOGIA_ENTE_COD INNER JOIN PS_ENTE_T ENTE ON ENTE.ENTE_TIPOLOGIA_ENTE_KEY=TIPO_ENTE.TIPOLOGIA_ENTE_KEY INNER JOIN PS_POAS_T POAS ON POAS.POAS_ENTE_KEY=ENTE.ENTE_KEY RIGHT JOIN FL_FUNZIONE_T FUN ON FUN.FUNZ_COD=FUN_REL_SRC.FREL_FUNZ_COD AND FUN.FUNZ_DATA_INIZIO_VAL=FUN_REL_SRC.FREL_DATA_INIZIO_VAL AND FUN.FUNZ_DATA_FINE_VAL=FUN_REL_SRC.FREL_DATA_FINE_VAL WHERE (FUN.FUNZ_FLAG_DEFAULT='Y' AND FUN.FUNZ_COD=UFUN_FUNZIONE_COD) OR (FUN_REL_SRC.FREL_CATEGORIA_COD=(SELECT CAT.CATEGORIA_COD FROM PS_CATEGORIA_T CAT WHERE CAT.CATEGORIA_KEY=(SELECT UORG.UORG_CATEGORIA_KEY FROM PS_UNITA_ORGANIZZATIVA_T UORG WHERE UORG.UORG_KEY=UFUN_UORG_KEY)) AND FUN_REL_SRC.FREL_TIPOLOGIA_ENTE_COD=TIPO_ENTE.TIPOLOGIA_ENTE_COD AND UFUN_FUNZIONE_COD=FUN_REL_SRC.FREL_FUNZ_COD AND UFUN_DATA_INS BETWEEN FUN_REL_SRC.FREL_DATA_INIZIO_VAL AND FUN_REL_SRC.FREL_DATA_FINE_VAL) AND POAS.POAS_KEY=(SELECT UORG.UORG_POAS_KEY FROM PS_UNITA_ORGANIZZATIVA_T UORG WHERE UORG.UORG_KEY=UFUN_UORG_KEY))", referencedColumnName="FUNZ_DATA_FINE_VAL"))
	})
	private FunzioneSource funzioneSource;

	@Column(name="UFUN_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="UFUN_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="UFUN_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="UFUN_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public UnitaOrganizzativa getUnitaOrganizzativa() {
		return unitaOrganizzativa;
	}
	
	public void setUnitaOrganizzativa(UnitaOrganizzativa unitaOrganizzativa) {
		this.unitaOrganizzativa = unitaOrganizzativa;
	}
	
	public FunzioneSource getFunzioneSource() {
		return funzioneSource;
	}
	
	public void setFunzioneSource(FunzioneSource funzioneSource) {
		this.funzioneSource = funzioneSource;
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