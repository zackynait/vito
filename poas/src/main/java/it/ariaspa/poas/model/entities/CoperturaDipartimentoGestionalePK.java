package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Objects;

public class CoperturaDipartimentoGestionalePK implements Serializable {
	private static final long serialVersionUID = 4744855410818169805L;
	
	private RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo;
	private DipartimentoGestionale dipartimentoGestionale;
	
	public CoperturaDipartimentoGestionalePK() {}
	
    public CoperturaDipartimentoGestionalePK(RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo, DipartimentoGestionale dipartimentoGestionale) {
    	this.rilevazionePianoOrganizzativo = rilevazionePianoOrganizzativo;
    	this.dipartimentoGestionale = dipartimentoGestionale;
    }
    
    public RilevazionePianoOrganizzativo getRilevazionePianoOrganizzativo() {
		return rilevazionePianoOrganizzativo;
	}
    
    public void setRilevazionePianoOrganizzativo(RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo) {
		this.rilevazionePianoOrganizzativo = rilevazionePianoOrganizzativo;
	}
    
	public DipartimentoGestionale getDipartimentoGestionale() {
		return dipartimentoGestionale;
	}
	
	public void setDipartimentoGestionale(DipartimentoGestionale dipartimentoGestionale) {
		this.dipartimentoGestionale = dipartimentoGestionale;
	}
    
	@Override
    public boolean equals(Object object) {
    	if (this == object) return true;
    	if (Objects.isNull(object) || this.getClass() != object.getClass()) return false;
    	
    	CoperturaDipartimentoGestionalePK coperturaDipartimentoGestionalePK = (CoperturaDipartimentoGestionalePK) object;
    	return 
    		Objects.equals(this.rilevazionePianoOrganizzativo, coperturaDipartimentoGestionalePK.rilevazionePianoOrganizzativo) &&
    		Objects.equals(this.dipartimentoGestionale, coperturaDipartimentoGestionalePK.dipartimentoGestionale);
    }

	@Override
	public int hashCode() {
		return Objects.hash(this.rilevazionePianoOrganizzativo, this.dipartimentoGestionale);
	}
}