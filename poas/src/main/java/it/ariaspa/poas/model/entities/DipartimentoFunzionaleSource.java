package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="FL_DIPARTIMENTO_FUNZ_T")
public class DipartimentoFunzionaleSource implements Serializable {
	private static final long serialVersionUID = 5361291620150657854L;

	@EmbeddedId
    private DipartimentoFunzionaleSourcePK dipartimentoFunzionaleSourcePK = new DipartimentoFunzionaleSourcePK();
	
	@Column(name="DIP_DESC")
	private String descrizione;

	public DipartimentoFunzionaleSourcePK getDipartimentoFunzionaleSourcePK() {
		return dipartimentoFunzionaleSourcePK;
	}
	
	public void setDipartimentoFunzionaleSourcePK(DipartimentoFunzionaleSourcePK dipartimentoFunzionaleSourcePK) {
		this.dipartimentoFunzionaleSourcePK = dipartimentoFunzionaleSourcePK;
	}
	
	@Transient
	public String getCodice() {
		return getDipartimentoFunzionaleSourcePK().getCodice();
	}

	public void setCodice(String codice) {
		getDipartimentoFunzionaleSourcePK().setCodice(codice);
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}
	
	@Transient
	public Date getDataInizioValidita() {
		return getDipartimentoFunzionaleSourcePK().getDataInizioValidita();
	}

	public void setDataInizioValidita(Date dataInizioValidita) {
		getDipartimentoFunzionaleSourcePK().setDataInizioValidita(dataInizioValidita);
	}

	@Transient
	public Date getDataFineValidita() {
		return getDipartimentoFunzionaleSourcePK().getDataFineValidita();
	}

	public void setDataFineValidita(Date dataFineValidita) {
		getDipartimentoFunzionaleSourcePK().setDataFineValidita(dataFineValidita);
	}
}