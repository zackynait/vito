package it.ariaspa.poas.www.validators;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.www.attributes.ReportConteggioStruttureAttribute;

@Component
public class ReportConteggioStruttureValidator implements Validator {
	@Autowired
	private Environment environment;
	
	@Override
	public boolean supports(Class<?> clazz) {
		return true;
	}
	
	@Override
	public void validate(Object target, Errors errors) {
		ValidationUtils.rejectIfEmpty(errors, "keyTipologiaAggregazioneFilter", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
		ValidationUtils.rejectIfEmpty(errors, "keyTempoFilter", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
		ValidationUtils.rejectIfEmpty(errors, "keyEnteFilter", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
		
		ReportConteggioStruttureAttribute attribute = (ReportConteggioStruttureAttribute) target;
		if (StringUtils.equals(attribute.getCodiceTipologiaAggregazioneFilter(), ConfigConstants.CONFIG_CODICE_TIPO_AGGREGAZIONE_ENTE) && !StringUtils.equals(attribute.getKeyTempoFilter(), environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_VALUE_VALID_LAST_POAS)) && !StringUtils.equals(attribute.getKeyEnteFilter(), environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_VALUE_ALL)) && StringUtils.isEmpty(attribute.getKeyVersioneFilter())) {
			ValidationUtils.rejectIfEmpty(errors, "keyVersioneFilter", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
		}
	}
}