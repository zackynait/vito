package it.ariaspa.poas.www.validators;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import it.ariaspa.poas.app.generals.constants.PropertyConstants;

@Component
public class ReportConteggioCopertureValidator implements Validator {
	@Override
	public boolean supports(Class<?> clazz) {
		return true;
	}
	
	@Override
	public void validate(Object target, Errors errors) {
		ValidationUtils.rejectIfEmpty(errors, "keyTipologiaAggregazioneFilter", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
		ValidationUtils.rejectIfEmpty(errors, "keyTempoFilter", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
		ValidationUtils.rejectIfEmpty(errors, "keyRilevazioneFilter", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
		ValidationUtils.rejectIfEmpty(errors, "keyEnteFilter", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
	}
}