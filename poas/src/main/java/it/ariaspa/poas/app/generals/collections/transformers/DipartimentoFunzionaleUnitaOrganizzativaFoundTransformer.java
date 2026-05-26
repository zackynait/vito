package it.ariaspa.poas.app.generals.collections.transformers;

import org.apache.commons.collections.Transformer;
import org.apache.commons.lang3.StringUtils;

import it.ariaspa.poas.spring.dto.DipartimentoFunzionaleUnitaOrganizzativaDto;
import it.ariaspa.poas.spring.dto.DipartimentoGestionaleDto;

public class DipartimentoFunzionaleUnitaOrganizzativaFoundTransformer implements Transformer {
	private String keyUnitaOrganizzativa;
	private DipartimentoGestionaleDto dipartimentoGestionaleDto;
	
	public DipartimentoFunzionaleUnitaOrganizzativaFoundTransformer(String keyUnitaOrganizzativa, DipartimentoGestionaleDto dipartimentoGestionaleDto) {
		this.keyUnitaOrganizzativa = keyUnitaOrganizzativa;
		this.dipartimentoGestionaleDto = dipartimentoGestionaleDto;
	}

	@Override
	public Object transform(Object object) {
		DipartimentoFunzionaleUnitaOrganizzativaDto dipartimentoFunzionaleUnitaOrganizzativaDto = (DipartimentoFunzionaleUnitaOrganizzativaDto) object;
		
		if (StringUtils.equals(dipartimentoFunzionaleUnitaOrganizzativaDto.getUnitaOrganizzativa().getKey(), keyUnitaOrganizzativa)) {
			dipartimentoFunzionaleUnitaOrganizzativaDto.getUnitaOrganizzativa().setDipartimentoGestionale(dipartimentoGestionaleDto);
			return dipartimentoFunzionaleUnitaOrganizzativaDto;
		}
		
		return dipartimentoFunzionaleUnitaOrganizzativaDto;
	}
}