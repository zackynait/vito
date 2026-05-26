package it.ariaspa.poas.www.validators;

import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.www.attributes.RiferimentoAttribute;

@Component
public class RiferimentoValidator implements Validator {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
    private Environment environment;
	
	@Override
	public boolean supports(Class<?> clazz) {
		return true;
	}
	
	@Override
	public void validate(Object target, Errors errors) {
		try {
			ValidationUtils.rejectIfEmpty(errors, "nome", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "cognome", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "telefono", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "email", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			
			if (!errors.hasErrors()) {
				RiferimentoAttribute attribute = (RiferimentoAttribute) target;
				if (StringUtils.isNotEmpty(attribute.getTelefono()) && !Pattern.compile(GenericConstants.PATTERN_INTEGER, Pattern.CASE_INSENSITIVE).matcher(attribute.getTelefono()).matches()) {
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_COMPLIANT_FIELD, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_TELEFONO)}, StringUtils.EMPTY);
				} else if (StringUtils.isNotEmpty(attribute.getEmail()) && !Pattern.compile(GenericConstants.PATTERN_EMAIL, Pattern.CASE_INSENSITIVE).matcher(attribute.getEmail()).matches()) {
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_COMPLIANT_FIELD, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_EMAIL)}, StringUtils.EMPTY);
				}
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_SYSTEM, null, StringUtils.EMPTY);
		}
	}
}