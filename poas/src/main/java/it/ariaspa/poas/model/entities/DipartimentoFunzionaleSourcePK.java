package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class DipartimentoFunzionaleSourcePK implements Serializable {
	private static final long serialVersionUID = 4438330988181934909L;

	@Column(name="DIP_COD")
	private String codice;
	
	@Column(name="DIP_DATA_INIZIO_VAL")
	private Date dataInizioValidita;
	
	@Column(name="DIP_DATA_FINE_VAL")
	private Date dataFineValidita;
	
	public DipartimentoFunzionaleSourcePK() {}
	
    public DipartimentoFunzionaleSourcePK(String codice, Date dataInizioValidita, Date dataFineValidita) {
    	this.codice = codice;
    	this.dataInizioValidita = dataInizioValidita;
    	this.dataFineValidita = dataFineValidita;
    }
    
	public String getCodice() {
		return codice;
	}

	public void setCodice(String codice) {
		this.codice = codice;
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

	@Override
    public boolean equals(Object object) {
    	if (this == object) return true;
    	if (Objects.isNull(object) || this.getClass() != object.getClass()) return false;
    	
    	DipartimentoFunzionaleSourcePK dipartimentoFunzionaleSourcePK = (DipartimentoFunzionaleSourcePK) object;
    	return 
    		Objects.equals(this.codice, dipartimentoFunzionaleSourcePK.codice) &&
    		(this.dataInizioValidita.after(dipartimentoFunzionaleSourcePK.getDataInizioValidita()) && this.dataInizioValidita.before(dipartimentoFunzionaleSourcePK.getDataFineValidita())) ||
    		(this.dataFineValidita.before(dipartimentoFunzionaleSourcePK.getDataFineValidita()) && this.dataFineValidita.after(dipartimentoFunzionaleSourcePK.getDataInizioValidita()));
    }

	@Override
	public int hashCode() {
		return Objects.hash(this.codice, this.dataInizioValidita, this.dataFineValidita);
	}
}