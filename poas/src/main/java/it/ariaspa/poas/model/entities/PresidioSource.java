package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="FL_STRUTTURA_T")
public class PresidioSource implements Serializable {
	private static final long serialVersionUID = -7446258382660472141L;

	@EmbeddedId
    private PresidioSourcePK presidioSourcePK = new PresidioSourcePK();
	
	@Column(name="STRUTTURA_DESC")
	private String descrizione;
	
	public PresidioSourcePK getPresidioSourcePK() {
		return presidioSourcePK;
	}
	
	public void setPresidioSourcePK(PresidioSourcePK presidioSourcePK) {
		this.presidioSourcePK = presidioSourcePK;
	}
	
	@Transient
	public String getCodice() {
		return getPresidioSourcePK().getCodice();
	}

	public void setCodice(String codice) {
		getPresidioSourcePK().setCodice(codice);
	}
	
	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}
	
	@Transient
	public Ente getEnte() {
		return getPresidioSourcePK().getEnte();
	}
	
	public void setEnte(Ente ente) {
		getPresidioSourcePK().setEnte(ente);
	}

	@Transient
	public Date getDataInizioValidita() {
		return getPresidioSourcePK().getDataInizioValidita();
	}

	public void setDataInizioValidita(Date dataInizioValidita) {
		getPresidioSourcePK().setDataInizioValidita(dataInizioValidita);
	}

	@Transient
	public Date getDataFineValidita() {
		return getPresidioSourcePK().getDataFineValidita();
	}

	public void setDataFineValidita(Date dataFineValidita) {
		getPresidioSourcePK().setDataFineValidita(dataFineValidita);
	}
}