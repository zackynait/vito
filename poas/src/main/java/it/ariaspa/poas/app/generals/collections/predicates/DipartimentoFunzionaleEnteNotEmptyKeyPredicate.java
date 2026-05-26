package it.ariaspa.poas.app.generals.collections.predicates;

import java.util.Objects;

import org.apache.commons.collections.Predicate;
import org.apache.commons.lang3.StringUtils;

import it.ariaspa.poas.model.entities.DipartimentoFunzionaleEnte;
import it.ariaspa.poas.spring.dto.DipartimentoFunzionaleEnteDto;

public class DipartimentoFunzionaleEnteNotEmptyKeyPredicate implements Predicate {
	@Override
	public boolean evaluate(Object object) {
		if (object instanceof DipartimentoFunzionaleEnteDto) {
			DipartimentoFunzionaleEnteDto dipartimentoFunzionaleEnteDto = (DipartimentoFunzionaleEnteDto) object;
			if (Objects.nonNull(dipartimentoFunzionaleEnteDto) && Objects.nonNull(dipartimentoFunzionaleEnteDto.getEnte()) && StringUtils.isNotEmpty(dipartimentoFunzionaleEnteDto.getEnte().getKey())) return true;
		} else if (object instanceof DipartimentoFunzionaleEnte) {
			DipartimentoFunzionaleEnte dipartimentoFunzionaleEnte = (DipartimentoFunzionaleEnte) object;
			if (Objects.nonNull(dipartimentoFunzionaleEnte) && Objects.nonNull(dipartimentoFunzionaleEnte.getEnte()) && StringUtils.isNotEmpty(dipartimentoFunzionaleEnte.getEnte().getKey())) return true;
		}
		
		return false;
	}
}