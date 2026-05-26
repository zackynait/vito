package it.ariaspa.poas.www.validators;

import java.util.Calendar;
import java.util.GregorianCalendar;

import org.apache.commons.collections4.CollectionUtils;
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

import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.www.attributes.PianoOrganizzativoAttribute;

@Component
public class PianoOrganizzativoValidator implements Validator {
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
			ValidationUtils.rejectIfEmpty(errors, "dataInizioValidita", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "dataFineValidita", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "dataInizioProtocollazione", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "dataFineProtocollazione", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			
			if (!errors.hasErrors()) {
				PianoOrganizzativoAttribute attribute = (PianoOrganizzativoAttribute) target;
				
				GregorianCalendar calendarInizioProtocollazione = new GregorianCalendar();
				calendarInizioProtocollazione.setTime(attribute.getDataInizioProtocollazione());
				int annoInizioProtocollazione = calendarInizioProtocollazione.get(Calendar.YEAR);
				
				if (attribute.getDataFineValidita().before(attribute.getDataInizioValidita())) {
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_AFTER_EQUAL, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_FINE_VALIDITA), environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_INIZIO_VALIDITA)}, StringUtils.EMPTY);
				} else if (attribute.getDataFineProtocollazione().before(attribute.getDataInizioProtocollazione())) {
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_AFTER_EQUAL, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_FINE_PROTOCOLLAZIONE), environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_INIZIO_PROTOCOLLAZIONE)}, StringUtils.EMPTY);
				} else if (annoInizioProtocollazione<attribute.getTempo().getPeriodoDa()) {
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_AFTER_EQUAL, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_INIZIO_PROTOCOLLAZIONE), environment.getProperty(PropertyConstants.PROPERTY_LABEL_PERIODO_DA)}, StringUtils.EMPTY);
				} else if (CollectionUtils.isEmpty(attribute.getPianoOrganizzativoDocumenti())) {
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_MANDATORY_COLLECTION_FIELD_MALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DOCUMENTO)}, StringUtils.EMPTY);
				}
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_SYSTEM, null, StringUtils.EMPTY);
		}
	}
}