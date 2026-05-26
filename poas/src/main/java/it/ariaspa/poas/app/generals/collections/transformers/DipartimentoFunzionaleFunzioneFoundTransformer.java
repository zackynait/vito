package it.ariaspa.poas.app.generals.collections.transformers;

import org.apache.commons.collections.Transformer;
import org.apache.commons.lang3.StringUtils;

import it.ariaspa.poas.spring.dto.DipartimentoFunzionaleFunzioneDto;
import it.ariaspa.poas.spring.dto.StaffSourceDto;

public class DipartimentoFunzionaleFunzioneFoundTransformer implements Transformer {
	private String keyFunzione;
	private StaffSourceDto staffSourceDto;
	
	public DipartimentoFunzionaleFunzioneFoundTransformer(String keyFunzione, StaffSourceDto staffSourceDto) {
		this.keyFunzione = keyFunzione;
		this.staffSourceDto = staffSourceDto;
	}

	@Override
	public Object transform(Object object) {
		DipartimentoFunzionaleFunzioneDto dipartimentoFunzionaleFunzioneDto = (DipartimentoFunzionaleFunzioneDto) object;
		
		if (StringUtils.equals(dipartimentoFunzionaleFunzioneDto.getFunzione().getKey(), keyFunzione)) {
			dipartimentoFunzionaleFunzioneDto.getFunzione().setStaffSource(staffSourceDto);
			return dipartimentoFunzionaleFunzioneDto;
		}
		
		return dipartimentoFunzionaleFunzioneDto;
	}
}