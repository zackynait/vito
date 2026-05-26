package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Objects;

public class CoperturaDipartimentoFunzionalePK implements Serializable {
	private static final long serialVersionUID = -9031919092057355945L;
	
	private RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo;
	private DipartimentoFunzionale dipartimentoFunzionale;
	
	public CoperturaDipartimentoFunzionalePK() {}
	
    public CoperturaDipartimentoFunzionalePK(RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo, DipartimentoFunzionale dipartimentoFunzionale) {
    	this.rilevazionePianoOrganizzativo = rilevazionePianoOrganizzativo;
    	this.dipartimentoFunzionale = dipartimentoFunzionale;
    }
    
    public RilevazionePianoOrganizzativo getRilevazionePianoOrganizzativo() {
		return rilevazionePianoOrganizzativo;
	}
    
    public void setRilevazionePianoOrganizzativo(RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo) {
		this.rilevazionePianoOrganizzativo = rilevazionePianoOrganizzativo;
	}
    
	public DipartimentoFunzionale getDipartimentoFunzionale() {
		return dipartimentoFunzionale;
	}
	
	public void setDipartimentoFunzionale(DipartimentoFunzionale dipartimentoFunzionale) {
		this.dipartimentoFunzionale = dipartimentoFunzionale;
	}
    
	@Override
    public boolean equals(Object object) {
    	if (this == object) return true;
    	if (Objects.isNull(object) || this.getClass() != object.getClass()) return false;
    	
    	CoperturaDipartimentoFunzionalePK coperturaDipartimentoFunzionalePK = (CoperturaDipartimentoFunzionalePK) object;
    	return 
    		Objects.equals(this.rilevazionePianoOrganizzativo, coperturaDipartimentoFunzionalePK.rilevazionePianoOrganizzativo) &&
    		Objects.equals(this.dipartimentoFunzionale, coperturaDipartimentoFunzionalePK.dipartimentoFunzionale);
    }

	@Override
	public int hashCode() {
		return Objects.hash(this.rilevazionePianoOrganizzativo, this.dipartimentoFunzionale);
	}
}