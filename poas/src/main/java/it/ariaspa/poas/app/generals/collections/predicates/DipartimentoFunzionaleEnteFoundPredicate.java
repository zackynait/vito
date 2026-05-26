package it.ariaspa.poas.app.generals.collections.predicates;

import java.util.Objects;

import org.apache.commons.collections.Predicate;
import org.apache.commons.lang3.StringUtils;

import it.ariaspa.poas.model.entities.DipartimentoFunzionaleEnte;
import it.ariaspa.poas.spring.dto.DipartimentoFunzionaleEnteDto;

public class DipartimentoFunzionaleEnteFoundPredicate implements Predicate {
	private String keyEnte;
	
	public DipartimentoFunzionaleEnteFoundPredicate(String keyEnte) {
		this.keyEnte = keyEnte;
	}
	
	@Override
	public boolean evaluate(Object object) {
		if (object instanceof DipartimentoFunzionaleEnte) {
			DipartimentoFunzionaleEnte dipartimentoFunzionaleEnte = (DipartimentoFunzionaleEnte) object;
			if (Objects.nonNull(dipartimentoFunzionaleEnte) && Objects.nonNull(dipartimentoFunzionaleEnte.getEnte()) && StringUtils.equals(dipartimentoFunzionaleEnte.getEnte().getKey(), keyEnte)) return true;
		} else if (object instanceof DipartimentoFunzionaleEnteDto) {
			DipartimentoFunzionaleEnteDto dipartimentoFunzionaleEnteDto = (DipartimentoFunzionaleEnteDto) object;
			if (Objects.nonNull(dipartimentoFunzionaleEnteDto) && Objects.nonNull(dipartimentoFunzionaleEnteDto.getEnte()) && StringUtils.equals(dipartimentoFunzionaleEnteDto.getEnte().getKey(), keyEnte)) return true;
		}
		
		return false;
	}
}