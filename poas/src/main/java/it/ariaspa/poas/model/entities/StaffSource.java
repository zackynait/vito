package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="FL_STAFF_T")
public class StaffSource implements Serializable {
	private static final long serialVersionUID = 1630677799723899565L;

	@EmbeddedId
    private StaffSourcePK staffSourcePK = new StaffSourcePK();
	
	@Column(name="STAFF_DESC", insertable=true, updatable=true)
	private String descrizione;
	
	@OneToOne(optional=true)
	@JoinColumn(name="STAFF_DIREZIONE_COD", referencedColumnName="DIREZIONE_COD", insertable=true, updatable=true)
	private Direzione direzione;
	
	public StaffSourcePK getStaffSourcePK() {
		return staffSourcePK;
	}
	
	public void setStaffSourcePK(StaffSourcePK staffSourcePK) {
		this.staffSourcePK = staffSourcePK;
	}
	
	@Transient
	public String getCodice() {
		return getStaffSourcePK().getCodice();
	}

	public void setCodice(String codice) {
		getStaffSourcePK().setCodice(codice);
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public Direzione getDirezione() {
		return direzione;
	}
	
	public void setDirezione(Direzione direzione) {
		this.direzione = direzione;
	}
	
	@Transient
	public TipologiaEnte getTipologiaEnte() {
		return getStaffSourcePK().getTipologiaEnte();
	}
	
	public void setTipologiaEnte(TipologiaEnte tipologiaEnte) {
		getStaffSourcePK().setTipologiaEnte(tipologiaEnte);
	}
	
	@Transient
	public Categoria getCategoria() {
		return getStaffSourcePK().getCategoria();
	}
	
	public void setCategoria(Categoria categoria) {
		getStaffSourcePK().setCategoria(categoria);
	}

	@Transient
	public Date getDataInizioValidita() {
		return getStaffSourcePK().getDataInizioValidita();
	}

	public void setDataInizioValidita(Date dataInizioValidita) {
		getStaffSourcePK().setDataInizioValidita(dataInizioValidita);
	}

	@Transient
	public Date getDataFineValidita() {
		return getStaffSourcePK().getDataFineValidita();
	}

	public void setDataFineValidita(Date dataFineValidita) {
		getStaffSourcePK().setDataFineValidita(dataFineValidita);
	}
}