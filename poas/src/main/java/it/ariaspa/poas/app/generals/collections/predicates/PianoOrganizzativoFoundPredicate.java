package it.ariaspa.poas.app.generals.collections.predicates;

import org.apache.commons.collections.Predicate;
import org.apache.commons.lang3.StringUtils;

import it.ariaspa.poas.model.entities.PianoOrganizzativo;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDto;

public class PianoOrganizzativoFoundPredicate implements Predicate {
	private String keyPianoOrganizzativo;
	
	public PianoOrganizzativoFoundPredicate(String keyPianoOrganizzativo) {
		this.keyPianoOrganizzativo = keyPianoOrganizzativo;
	}
	
	@Override
	public boolean evaluate(Object object) {
		if (object instanceof PianoOrganizzativoDto) {
			PianoOrganizzativoDto pianoOrganizzativoDto = (PianoOrganizzativoDto) object;
			if (StringUtils.equals(keyPianoOrganizzativo, pianoOrganizzativoDto.getKey())) return true;
		} else if (object instanceof PianoOrganizzativo) {
			PianoOrganizzativo pianoOrganizzativo = (PianoOrganizzativo) object;
			if (StringUtils.equals(keyPianoOrganizzativo, pianoOrganizzativo.getKey())) return true;
		}
		
		return false;
	}
}