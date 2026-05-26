package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Objects;

public class CoperturaUnitaOrganizzativaPK implements Serializable {
	private static final long serialVersionUID = 198391587172582315L;
	
	private RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo;
	private UnitaOrganizzativa unitaOrganizzativa;
	
	public CoperturaUnitaOrganizzativaPK() {}
	
    public CoperturaUnitaOrganizzativaPK(RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo, UnitaOrganizzativa unitaOrganizzativa) {
    	this.rilevazionePianoOrganizzativo = rilevazionePianoOrganizzativo;
    	this.unitaOrganizzativa = unitaOrganizzativa;
    }
    
    public RilevazionePianoOrganizzativo getRilevazionePianoOrganizzativo() {
		return rilevazionePianoOrganizzativo;
	}
    
    public void setRilevazionePianoOrganizzativo(RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo) {
		this.rilevazionePianoOrganizzativo = rilevazionePianoOrganizzativo;
	}
    
	public UnitaOrganizzativa getUnitaOrganizzativa() {
		return unitaOrganizzativa;
	}
	
	public void setUnitaOrganizzativa(UnitaOrganizzativa unitaOrganizzativa) {
		this.unitaOrganizzativa = unitaOrganizzativa;
	}
    
	@Override
    public boolean equals(Object object) {
    	if (this == object) return true;
    	if (Objects.isNull(object) || this.getClass() != object.getClass()) return false;
    	
    	CoperturaUnitaOrganizzativaPK coperturaUnitaOrganizzativaPK = (CoperturaUnitaOrganizzativaPK) object;
    	return 
    		Objects.equals(this.rilevazionePianoOrganizzativo, coperturaUnitaOrganizzativaPK.rilevazionePianoOrganizzativo) &&
    		Objects.equals(this.unitaOrganizzativa, coperturaUnitaOrganizzativaPK.unitaOrganizzativa);
    }

	@Override
	public int hashCode() {
		return Objects.hash(this.rilevazionePianoOrganizzativo, this.unitaOrganizzativa);
	}
}