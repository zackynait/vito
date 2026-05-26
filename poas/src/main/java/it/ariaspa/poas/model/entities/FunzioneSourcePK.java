package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class FunzioneSourcePK implements Serializable {
	private static final long serialVersionUID = 3301360491153269524L;

	@Column(name="FUNZ_COD")
	private String codice;
	
	@Column(name="FUNZ_DATA_INIZIO_VAL")
	private Date dataInizioValidita;
	
	@Column(name="FUNZ_DATA_FINE_VAL")
	private Date dataFineValidita;
	
	public FunzioneSourcePK() {}
	
    public FunzioneSourcePK(String codice, Date dataInizioValidita, Date dataFineValidita) {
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
    	
    	FunzioneSourcePK funzioneSourcePK = (FunzioneSourcePK) object;
    	return 
    		Objects.equals(this.codice, funzioneSourcePK.codice) &&
    		(this.dataInizioValidita.after(funzioneSourcePK.getDataInizioValidita()) && this.dataInizioValidita.before(funzioneSourcePK.getDataFineValidita())) ||
    		(this.dataFineValidita.before(funzioneSourcePK.getDataFineValidita()) && this.dataFineValidita.after(funzioneSourcePK.getDataInizioValidita()));
    }

	@Override
	public int hashCode() {
		return Objects.hash(this.codice, this.dataInizioValidita, this.dataFineValidita);
	}
}