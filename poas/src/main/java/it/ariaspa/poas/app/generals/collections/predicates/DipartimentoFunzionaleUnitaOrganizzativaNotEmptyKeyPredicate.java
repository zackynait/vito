package it.ariaspa.poas.app.generals.collections.predicates;

import java.util.Objects;

import org.apache.commons.collections.Predicate;
import org.apache.commons.lang3.StringUtils;

import it.ariaspa.poas.model.entities.DipartimentoFunzionaleUnitaOrganizzativa;
import it.ariaspa.poas.spring.dto.DipartimentoFunzionaleUnitaOrganizzativaDto;

public class DipartimentoFunzionaleUnitaOrganizzativaNotEmptyKeyPredicate implements Predicate {
	@Override
	public boolean evaluate(Object object) {
		if (object instanceof DipartimentoFunzionaleUnitaOrganizzativaDto) {
			DipartimentoFunzionaleUnitaOrganizzativaDto dipartimentoFunzionaleUnitaOrganizzativaDto = (DipartimentoFunzionaleUnitaOrganizzativaDto) object;
			if (Objects.nonNull(dipartimentoFunzionaleUnitaOrganizzativaDto.getUnitaOrganizzativa()) && StringUtils.isNotEmpty(dipartimentoFunzionaleUnitaOrganizzativaDto.getUnitaOrganizzativa().getKey())) return true;
		} else if (object instanceof DipartimentoFunzionaleUnitaOrganizzativa) {
			DipartimentoFunzionaleUnitaOrganizzativa dipartimentoFunzionaleUnitaOrganizzativa = (DipartimentoFunzionaleUnitaOrganizzativa) object;
			if (Objects.nonNull(dipartimentoFunzionaleUnitaOrganizzativa.getUnitaOrganizzativa()) && StringUtils.isNotEmpty(dipartimentoFunzionaleUnitaOrganizzativa.getUnitaOrganizzativa().getKey())) return true;
		}
		
		return false;
	}
}