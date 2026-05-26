package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="FL_DIPARTIMENTO_GEST_T")
public class DipartimentoGestionaleSource implements Serializable {
	private static final long serialVersionUID = 588916433061934087L;

	@EmbeddedId
    private DipartimentoGestionaleSourcePK dipartimentoGestionaleSourcePK = new DipartimentoGestionaleSourcePK();
	
	@Column(name="DIP_DESC")
	private String descrizione;
	
	public DipartimentoGestionaleSourcePK getDipartimentoGestionaleSourcePK() {
		return dipartimentoGestionaleSourcePK;
	}
	
	public void setDipartimentoGestionaleSourcePK(DipartimentoGestionaleSourcePK dipartimentoGestionaleSourcePK) {
		this.dipartimentoGestionaleSourcePK = dipartimentoGestionaleSourcePK;
	}
	
	@Transient
	public String getCodice() {
		return getDipartimentoGestionaleSourcePK().getCodice();
	}

	public void setCodice(String codice) {
		getDipartimentoGestionaleSourcePK().setCodice(codice);
	}
	
	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}
	
	@Transient
	public TipologiaEnte getTipologiaEnte() {
		return getDipartimentoGestionaleSourcePK().getTipologiaEnte();
	}
	
	public void setTipologiaEnte(TipologiaEnte tipologiaEnte) {
		getDipartimentoGestionaleSourcePK().setTipologiaEnte(tipologiaEnte);
	}
	
	@Transient
	public Date getDataInizioValidita() {
		return getDipartimentoGestionaleSourcePK().getDataInizioValidita();
	}

	public void setDataInizioValidita(Date dataInizioValidita) {
		getDipartimentoGestionaleSourcePK().setDataInizioValidita(dataInizioValidita);
	}

	@Transient
	public Date getDataFineValidita() {
		return getDipartimentoGestionaleSourcePK().getDataFineValidita();
	}

	public void setDataFineValidita(Date dataFineValidita) {
		getDipartimentoGestionaleSourcePK().setDataFineValidita(dataFineValidita);
	}
}