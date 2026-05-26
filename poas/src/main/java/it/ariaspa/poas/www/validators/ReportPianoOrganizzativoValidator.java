package it.ariaspa.poas.www.validators;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.www.attributes.ReportPianoOrganizzativoAttribute;

@Component
public class ReportPianoOrganizzativoValidator implements Validator {
	@Autowired
	private Environment environment;
	
	@Override
	public boolean supports(Class<?> clazz) {
		return true;
	}
	
	@Override
	public void validate(Object target, Errors errors) {
		ValidationUtils.rejectIfEmpty(errors, "keyTempoFilter", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
		ValidationUtils.rejectIfEmpty(errors, "keyTipologiaEnteFilter", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
		ValidationUtils.rejectIfEmpty(errors, "keysEnteFilter", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
		
		if (!errors.hasErrors()) {
			ReportPianoOrganizzativoAttribute attribute = (ReportPianoOrganizzativoAttribute) target;
			
			if (!StringUtils.equals(attribute.getKeyTempoFilter(), environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_VALUE_VALID_LAST_POAS)) && StringUtils.isEmpty(attribute.getKeyVersioneFilter())) {
				ValidationUtils.rejectIfEmpty(errors, "keyVersioneFilter", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			}
		}
	}
}