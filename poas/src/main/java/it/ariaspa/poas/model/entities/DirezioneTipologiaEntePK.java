package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Embeddable
public class DirezioneTipologiaEntePK implements Serializable {
	private static final long serialVersionUID = -2531099609541534297L;

	@Column(name="DTE_KEY", insertable=true, updatable=false)
	private String key;

	@ManyToOne
	@JoinColumn(name="DTE_DIREZIONE_KEY", referencedColumnName="DIREZIONE_KEY", insertable=true, updatable=false)
	private Direzione direzione;
	
	@ManyToOne
	@JoinColumn(name="DTE_TIPOLOGIA_ENTE_KEY", referencedColumnName="TIPOLOGIA_ENTE_KEY", insertable=true, updatable=false)
	private TipologiaEnte tipologiaEnte;
	
	public DirezioneTipologiaEntePK() {}
	
    public DirezioneTipologiaEntePK(Direzione direzione, TipologiaEnte tipologiaEnte) {
    	this.direzione = direzione;
    	this.tipologiaEnte = tipologiaEnte;
    }
    
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public Direzione getDirezione() {
		return direzione;
	}
	
	public void setDirezione(Direzione direzione) {
		this.direzione = direzione;
	}
	
	public TipologiaEnte getTipologiaEnte() {
		return tipologiaEnte;
	}
	
	public void setTipologiaEnte(TipologiaEnte tipologiaEnte) {
		this.tipologiaEnte = tipologiaEnte;
	}
	
	@Override
    public boolean equals(Object object) {
    	if (this == object) return true;
    	if (Objects.isNull(object) || this.getClass() != object.getClass()) return false;
    	
    	DirezioneTipologiaEntePK direzioneTipologiaEntePK = (DirezioneTipologiaEntePK) object;
    	return 
    		Objects.equals(this.direzione, direzioneTipologiaEntePK.direzione) &&
    		Objects.equals(this.tipologiaEnte, direzioneTipologiaEntePK.tipologiaEnte);
    }

	@Override
	public int hashCode() {
		return Objects.hash(this.direzione, this.tipologiaEnte);
	}
}