package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Embeddable
public class UnitaOrganizzativaSourcePK implements Serializable {
	private static final long serialVersionUID = 6876113457346678110L;

	@Column(name="UORG_COD")
	private String codice;
	
	@OneToOne(optional=false)
	@JoinColumn(name="UORG_TIPOLOGIA_ENTE_COD", referencedColumnName="TIPOLOGIA_ENTE_COD", insertable=false, updatable=false)
	private TipologiaEnte tipologiaEnte;

	@Column(name="UORG_DATA_INIZIO_VAL")
	private Date dataInizioValidita;
	
	@Column(name="UORG_DATA_FINE_VAL")
	private Date dataFineValidita;
	
	public UnitaOrganizzativaSourcePK() {}
	
    public UnitaOrganizzativaSourcePK(String codice, TipologiaEnte tipologiaEnte, Date dataInizioValidita, Date dataFineValidita) {
    	this.codice = codice;
    	this.tipologiaEnte = tipologiaEnte;
    	this.dataInizioValidita = dataInizioValidita;
    	this.dataFineValidita = dataFineValidita;
    }
    
	public String getCodice() {
		return codice;
	}

	public void setCodice(String codice) {
		this.codice = codice;
	}
	
	public TipologiaEnte getTipologiaEnte() {
		return tipologiaEnte;
	}
	
	public void setTipologiaEnte(TipologiaEnte tipologiaEnte) {
		this.tipologiaEnte = tipologiaEnte;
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
    	
    	UnitaOrganizzativaSourcePK unitaOrganizzativaSourcePK = (UnitaOrganizzativaSourcePK) object;
    	return 
    		Objects.equals(this.codice, unitaOrganizzativaSourcePK.codice) &&
    		Objects.equals(this.tipologiaEnte, unitaOrganizzativaSourcePK.tipologiaEnte) &&
    		(this.dataInizioValidita.after(unitaOrganizzativaSourcePK.getDataInizioValidita()) && this.dataInizioValidita.before(unitaOrganizzativaSourcePK.getDataFineValidita())) ||
    		(this.dataFineValidita.before(unitaOrganizzativaSourcePK.getDataFineValidita()) && this.dataFineValidita.after(unitaOrganizzativaSourcePK.getDataInizioValidita()));
    }

	@Override
	public int hashCode() {
		return Objects.hash(this.codice, this.tipologiaEnte, this.dataInizioValidita, this.dataFineValidita);
	}
}