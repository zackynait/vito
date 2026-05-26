package it.ariaspa.poas.www.validators;

import java.util.Objects;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.spring.dto.RilevazioneDto;
import it.ariaspa.poas.spring.services.IRilevazioneService;
import it.ariaspa.poas.www.attributes.RilevazioneAttribute;

@Component
public class RilevazioneValidator implements Validator {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private IRilevazioneService rilevazioneService;
	
	@Override
	public boolean supports(Class<?> clazz) {
		return true;
	}
	
	@Override
	public void validate(Object target, Errors errors) {
		try {
			ValidationUtils.rejectIfEmpty(errors, "descrizione", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "dataRilevazione", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "dataScadenza", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			
			RilevazioneAttribute attribute = (RilevazioneAttribute) target;
			
			if (StringUtils.equals(request.getParameter(AttributeConstants.PARAMETER_OPERATION), GenericConstants.OPERATION_INSERT)) {
				RilevazioneDto rilevazioneDto = rilevazioneService.getRilevazioneByDataRilevazione(attribute.getDataRilevazione());
				if (Objects.nonNull(rilevazioneDto)) {
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_RILEVAZIONE_FOUND);
				} else if (DateUtils.parseDate(attribute.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).before(DateUtils.parseDate(attribute.getDataRilevazione(), GenericConstants.FORMAT_DATE_DEFAULT))) {
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_AFTER_EQUAL, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_SCADENZA), environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_RILEVAZIONE)}, StringUtils.EMPTY);
				}
			} else if (StringUtils.equals(request.getParameter(AttributeConstants.PARAMETER_OPERATION), GenericConstants.OPERATION_MODIFY)) {
				if (DateUtils.parseDate(attribute.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).before(DateUtils.parseDate(attribute.getDataRilevazione(), GenericConstants.FORMAT_DATE_DEFAULT))) {
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_AFTER_EQUAL, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_SCADENZA), environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_RILEVAZIONE)}, StringUtils.EMPTY);
				}
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_SYSTEM, null, StringUtils.EMPTY);
		}
	}
}