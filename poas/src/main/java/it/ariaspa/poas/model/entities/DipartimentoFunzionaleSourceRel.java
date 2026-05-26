package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="FL_DIPARTIMENTO_FUNZ_REL_T")
public class DipartimentoFunzionaleSourceRel implements Serializable {
	private static final long serialVersionUID = 5962069892293189660L;

	@Id
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumns({
		@JoinColumn(name="DFREL_DIP_COD", referencedColumnName="DIP_COD", insertable=true, updatable=false),
		@JoinColumn(name="DFREL_DATA_INIZIO_VAL", referencedColumnName="DIP_DATA_INIZIO_VAL", insertable=true, updatable=false),
		@JoinColumn(name="DFREL_DATA_FINE_VAL", referencedColumnName="DIP_DATA_FINE_VAL", insertable=true, updatable=false)
	})
	private DipartimentoFunzionaleSource dipartimentoFunzionaleSource;
	
	@Id
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="DFREL_CATEGORIA_COD", referencedColumnName="CATEGORIA_COD", insertable=true, updatable=true)
	private Categoria categoria;
	
	@Id
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="DFREL_TIPOLOGIA_ENTE_COD", referencedColumnName="TIPOLOGIA_ENTE_COD", insertable=true, updatable=true)
	private TipologiaEnte tipologiaEnte;
	
	@Id
	@Column(name="DFREL_DATA_INIZIO_VAL")
	private Date dataInizioValidita;
	
	@Id
	@Column(name="DFREL_DATA_FINE_VAL")
	private Date dataFineValidita;

	public DipartimentoFunzionaleSource getDipartimentoFunzionaleSource() {
		return dipartimentoFunzionaleSource;
	}
	
	public void setDipartimentoFunzionaleSource(DipartimentoFunzionaleSource dipartimentoFunzionaleSource) {
		this.dipartimentoFunzionaleSource = dipartimentoFunzionaleSource;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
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
    	
    	DipartimentoFunzionaleSourceRel dipartimentoFunzionaleSourceRel = (DipartimentoFunzionaleSourceRel) object;
    	return 
    		Objects.equals(this.dipartimentoFunzionaleSource, dipartimentoFunzionaleSourceRel.dipartimentoFunzionaleSource) &&
    		(this.dataInizioValidita.after(dipartimentoFunzionaleSourceRel.getDataInizioValidita()) && this.dataInizioValidita.before(dipartimentoFunzionaleSourceRel.getDataFineValidita())) ||
    		(this.dataFineValidita.before(dipartimentoFunzionaleSourceRel.getDataFineValidita()) && this.dataFineValidita.after(dipartimentoFunzionaleSourceRel.getDataInizioValidita()));
    }

	@Override
	public int hashCode() {
		return Objects.hash(this.dipartimentoFunzionaleSource, this.dataInizioValidita, this.dataFineValidita);
	}
}