package it.ariaspa.poas.app.generals.collections.predicates;

import org.apache.commons.collections.Predicate;
import org.apache.commons.lang3.StringUtils;

import it.ariaspa.poas.model.entities.RilevazionePianoOrganizzativo;
import it.ariaspa.poas.spring.dto.RilevazionePianoOrganizzativoDto;

public class RilevazionePianoOrganizzativoFoundPredicate implements Predicate {
	private String keyRilevazionePianoOrganizzativo;
	
	public RilevazionePianoOrganizzativoFoundPredicate(String keyRilevazionePianoOrganizzativo) {
		this.keyRilevazionePianoOrganizzativo = keyRilevazionePianoOrganizzativo;
	}
	
	@Override
	public boolean evaluate(Object object) {
		if (object instanceof RilevazionePianoOrganizzativoDto) {
			RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = (RilevazionePianoOrganizzativoDto) object;
			if (StringUtils.equals(keyRilevazionePianoOrganizzativo, rilevazionePianoOrganizzativoDto.getKey())) return true;
		} else if (object instanceof RilevazionePianoOrganizzativo) {
			RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo = (RilevazionePianoOrganizzativo) object;
			if (StringUtils.equals(keyRilevazionePianoOrganizzativo, rilevazionePianoOrganizzativo.getKey())) return true;
		}
		
		return false;
	}
}