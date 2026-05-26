package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="FL_FUNZIONE_T")
public class FunzioneSource implements Serializable {
	private static final long serialVersionUID = -8239040481786086531L;

	@EmbeddedId
    private FunzioneSourcePK funzioneSourcePK = new FunzioneSourcePK();
		
	@Column(name="FUNZ_DESC")
	private String descrizione;
	
	@Column(name="FUNZ_FLAG_DEFAULT")
	private String flagDefault;
	
	public FunzioneSourcePK getFunzioneSourcePK() {
		return funzioneSourcePK;
	}
	
	public void setFunzioneSourcePK(FunzioneSourcePK funzioneSourcePK) {
		this.funzioneSourcePK = funzioneSourcePK;
	}
	
	@Transient
	public String getCodice() {
		return getFunzioneSourcePK().getCodice();
	}

	public void setCodice(String codice) {
		getFunzioneSourcePK().setCodice(codice);
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public String getFlagDefault() {
		return flagDefault;
	}
	
	public void setFlagDefault(String flagDefault) {
		this.flagDefault = flagDefault;
	}
	
	@Transient
	public Date getDataInizioValidita() {
		return getFunzioneSourcePK().getDataInizioValidita();
	}

	public void setDataInizioValidita(Date dataInizioValidita) {
		getFunzioneSourcePK().setDataInizioValidita(dataInizioValidita);
	}

	@Transient
	public Date getDataFineValidita() {
		return getFunzioneSourcePK().getDataFineValidita();
	}

	public void setDataFineValidita(Date dataFineValidita) {
		getFunzioneSourcePK().setDataFineValidita(dataFineValidita);
	}
}