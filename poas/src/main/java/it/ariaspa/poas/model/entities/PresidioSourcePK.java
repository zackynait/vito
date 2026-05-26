package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Embeddable
public class PresidioSourcePK implements Serializable {
	private static final long serialVersionUID = 8097426298493670805L;

	@Column(name="STRUTTURA_COD")
	private String codice;

	@OneToOne(optional=false)
	@JoinColumn(name="STRUTTURA_ENTE_COD", referencedColumnName="ENTE_COD")
	private Ente ente;
	
	@Column(name="STRUTTURA_DATA_INIZIO_VAL")
	private Date dataInizioValidita;
	
	@Column(name="STRUTTURA_DATA_FINE_VAL")
	private Date dataFineValidita;
	
	public PresidioSourcePK() {}
	
    public PresidioSourcePK(String codice, Ente ente, Date dataInizioValidita, Date dataFineValidita) {
    	this.codice = codice;
    	this.ente = ente;
    	this.dataInizioValidita = dataInizioValidita;
    	this.dataFineValidita = dataFineValidita;
    }
    
	public String getCodice() {
		return codice;
	}

	public void setCodice(String codice) {
		this.codice = codice;
	}
	
	public Ente getEnte() {
		return ente;
	}
	
	public void setEnte(Ente ente) {
		this.ente = ente;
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
    	
    	PresidioSourcePK presidioSourcePK = (PresidioSourcePK) object;
    	return 
    		Objects.equals(this.codice, presidioSourcePK.codice) &&
    		Objects.equals(this.ente, presidioSourcePK.ente) &&
    		(this.dataInizioValidita.after(presidioSourcePK.getDataInizioValidita()) && this.dataInizioValidita.before(presidioSourcePK.getDataFineValidita())) ||
    		(this.dataFineValidita.before(presidioSourcePK.getDataFineValidita()) && this.dataFineValidita.after(presidioSourcePK.getDataInizioValidita()));
    }

	@Override
	public int hashCode() {
		return Objects.hash(this.codice, this.ente, this.dataInizioValidita, this.dataFineValidita);
	}
}