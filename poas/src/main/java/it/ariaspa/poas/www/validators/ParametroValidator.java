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
import it.ariaspa.poas.www.attributes.ParametroAttribute;

@Component
public class ParametroValidator implements Validator {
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
			ValidationUtils.rejectIfEmpty(errors, "descrizione", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "valore", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "tipo", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			
			ParametroAttribute attribute = (ParametroAttribute) target;
			
			if (StringUtils.equals(attribute.getTipo(), GenericConstants.TYPE_ORACLE_DATE) && !Pattern.matches(GenericConstants.PATTERN_DATE, attribute.getValore())) {
				errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_COHERENT_FIELD, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_VALORE), environment.getProperty(PropertyConstants.PROPERTY_LABEL_TIPO)}, StringUtils.EMPTY);
			} else if (StringUtils.equals(attribute.getTipo(), GenericConstants.TYPE_ORACLE_INTEGER) && !Pattern.matches(GenericConstants.PATTERN_INTEGER, attribute.getValore())) {
				errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_COHERENT_FIELD, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_VALORE), environment.getProperty(PropertyConstants.PROPERTY_LABEL_TIPO)}, StringUtils.EMPTY);
			} else if (StringUtils.equals(attribute.getTipo(), GenericConstants.TYPE_ORACLE_VARCHAR) && !Pattern.matches(GenericConstants.PATTERN_ALFABETIC, attribute.getValore())) {
				errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_COHERENT_FIELD, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_VALORE), environment.getProperty(PropertyConstants.PROPERTY_LABEL_TIPO)}, StringUtils.EMPTY);
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_SYSTEM, null, StringUtils.EMPTY);
		}
	}
}