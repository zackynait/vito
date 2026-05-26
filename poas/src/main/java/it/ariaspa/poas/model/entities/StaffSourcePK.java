package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Embeddable
public class StaffSourcePK implements Serializable {
	private static final long serialVersionUID = -8697931542048212134L;

	@Column(name="STAFF_COD", insertable=true, updatable=false)
	private String codice;
	
	@OneToOne(optional=false)
	@JoinColumn(name="STAFF_TIPOLOGIA_ENTE_COD", referencedColumnName="TIPOLOGIA_ENTE_COD", insertable=true, updatable=false)
	private TipologiaEnte tipologiaEnte;
	
	@OneToOne(optional=false)
	@JoinColumn(name="STAFF_CATEGORIA_COD", referencedColumnName="CATEGORIA_COD", insertable=true, updatable=false)
	private Categoria categoria;
	
	@Column(name="STAFF_DATA_INIZIO_VAL")
	private Date dataInizioValidita;
	
	@Column(name="STAFF_DATA_FINE_VAL")
	private Date dataFineValidita;
	
	public StaffSourcePK() {}
	
    public StaffSourcePK(String codice, TipologiaEnte tipologiaEnte, Categoria categoria, Date dataInizioValidita, Date dataFineValidita) {
    	this.codice = codice;
    	this.tipologiaEnte = tipologiaEnte;
    	this.categoria = categoria;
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
	
	public Categoria getCategoria() {
		return categoria;
	}
	
	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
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
    	
    	StaffSourcePK staffSourcePK = (StaffSourcePK) object;
    	return 
    		Objects.equals(this.codice, staffSourcePK.codice) &&
    		Objects.equals(this.tipologiaEnte, staffSourcePK.tipologiaEnte) &&
    		Objects.equals(this.categoria, staffSourcePK.categoria) &&
    		(this.dataInizioValidita.after(staffSourcePK.getDataInizioValidita()) && this.dataInizioValidita.before(staffSourcePK.getDataFineValidita())) ||
    		(this.dataFineValidita.before(staffSourcePK.getDataFineValidita()) && this.dataFineValidita.after(staffSourcePK.getDataInizioValidita()));
    }

	@Override
	public int hashCode() {
		return Objects.hash(this.codice, this.tipologiaEnte, this.categoria, this.dataInizioValidita, this.dataFineValidita);
	}
}