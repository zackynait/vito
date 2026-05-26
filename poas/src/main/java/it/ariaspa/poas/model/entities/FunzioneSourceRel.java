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
@Table(name="FL_FUNZIONE_REL_T")
public class FunzioneSourceRel implements Serializable {
	private static final long serialVersionUID = -1379748048938249850L;

	@Id
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumns({
		@JoinColumn(name="FREL_FUNZ_COD", referencedColumnName="FUNZ_COD", insertable=true, updatable=false),
		@JoinColumn(name="FREL_DATA_INIZIO_VAL", referencedColumnName="FUNZ_DATA_INIZIO_VAL", insertable=true, updatable=false),
		@JoinColumn(name="FREL_DATA_FINE_VAL", referencedColumnName="FUNZ_DATA_FINE_VAL", insertable=true, updatable=false)
	})
	private FunzioneSource funzioneSource;
	
	@Id
	@ManyToOne(optional=false)
	@JoinColumn(name="FREL_CATEGORIA_COD", referencedColumnName="CATEGORIA_COD", insertable=true, updatable=true)
	private Categoria categoria;
	
	@Id
	@ManyToOne(optional=false)
	@JoinColumn(name="FREL_TIPOLOGIA_ENTE_COD", referencedColumnName="TIPOLOGIA_ENTE_COD", insertable=true, updatable=true)
	private TipologiaEnte tipologiaEnte;
	
	@Column(name="FREL_DIP_COD")
	private String codiceDipartimento;
	
	@Id
	@Column(name="FREL_DATA_INIZIO_VAL")
	private Date dataInizioValidita;
	
	@Id
	@Column(name="FREL_DATA_FINE_VAL")
	private Date dataFineValidita;
	
	public FunzioneSource getFunzioneSource() {
		return funzioneSource;
	}
	
	public void setFunzioneSource(FunzioneSource funzioneSource) {
		this.funzioneSource = funzioneSource;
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
	
	public String getCodiceDipartimento() {
		return codiceDipartimento;
	}
	
	public void setCodiceDipartimento(String codiceDipartimento) {
		this.codiceDipartimento = codiceDipartimento;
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
    	
    	FunzioneSourceRel funzioneSourceRel = (FunzioneSourceRel) object;
    	return 
    		Objects.equals(this.funzioneSource, funzioneSourceRel.funzioneSource) &&
    		Objects.equals(this.categoria, funzioneSourceRel.categoria) &&
    		Objects.equals(this.tipologiaEnte, funzioneSourceRel.tipologiaEnte) &&
    		((this.dataInizioValidita.after(funzioneSourceRel.getDataInizioValidita()) && this.dataInizioValidita.before(funzioneSourceRel.getDataFineValidita())) ||
    		(this.dataFineValidita.before(funzioneSourceRel.getDataFineValidita()) && this.dataFineValidita.after(funzioneSourceRel.getDataInizioValidita())));
    }

	@Override
	public int hashCode() {
		return Objects.hash(this.funzioneSource, this.categoria, this.tipologiaEnte, this.dataInizioValidita, this.dataFineValidita);
	}

}