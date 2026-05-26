package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="FL_UNITA_ORGANIZZATIVA_T")
public class UnitaOrganizzativaSource implements Serializable {
	private static final long serialVersionUID = 2774641657960726274L;

	@EmbeddedId
    private UnitaOrganizzativaSourcePK unitaOrganizzativaSourcePK = new UnitaOrganizzativaSourcePK();
	
	@Column(name="UORG_DESC")
	private String descrizione;
	
	@Column(name="UORG_FLAG_DISTRETTO")
	private String flagDistretto;
	
	@Column(name="UORG_FLAG_DISTRETTO_AFF")
	private String flagDistrettoAfferenza;
	
	public UnitaOrganizzativaSourcePK getUnitaOrganizzativaSourcePK() {
		return unitaOrganizzativaSourcePK;
	}
	
	public void setUnitaOrganizzativaSourcePK(UnitaOrganizzativaSourcePK unitaOrganizzativaSourcePK) {
		this.unitaOrganizzativaSourcePK = unitaOrganizzativaSourcePK;
	}

	@Transient
	public String getCodice() {
		return getUnitaOrganizzativaSourcePK().getCodice();
	}

	public void setCodice(String codice) {
		getUnitaOrganizzativaSourcePK().setCodice(codice);
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}
	
	public String getFlagDistretto() {
		return flagDistretto;
	}
	
	public void setFlagDistretto(String flagDistretto) {
		this.flagDistretto = flagDistretto;
	}
	
	public String getFlagDistrettoAfferenza() {
		return flagDistrettoAfferenza;
	}
	
	public void setFlagDistrettoAfferenza(String flagDistrettoAfferenza) {
		this.flagDistrettoAfferenza = flagDistrettoAfferenza;
	}
	
	@Transient
	public TipologiaEnte getTipologiaEnte() {
		return getUnitaOrganizzativaSourcePK().getTipologiaEnte();
	}
	
	public void setTipologiaEnte(TipologiaEnte tipologiaEnte) {
		getUnitaOrganizzativaSourcePK().setTipologiaEnte(tipologiaEnte);
	}

	@Transient
	public Date getDataInizioValidita() {
		return getUnitaOrganizzativaSourcePK().getDataInizioValidita();
	}

	public void setDataInizioValidita(Date dataInizioValidita) {
		getUnitaOrganizzativaSourcePK().setDataInizioValidita(dataInizioValidita);
	}

	@Transient
	public Date getDataFineValidita() {
		return getUnitaOrganizzativaSourcePK().getDataFineValidita();
	}

	public void setDataFineValidita(Date dataFineValidita) {
		getUnitaOrganizzativaSourcePK().setDataFineValidita(dataFineValidita);
	}
}