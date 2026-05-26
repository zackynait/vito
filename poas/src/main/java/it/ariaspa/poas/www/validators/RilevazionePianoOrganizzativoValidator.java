package it.ariaspa.poas.www.validators;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.spring.dto.RilevazionePianoOrganizzativoDto;
import it.ariaspa.poas.spring.services.IRilevazionePianoOrganizzativoService;
import it.ariaspa.poas.www.attributes.RilevazionePianoOrganizzativoAttribute;

@Component
public class RilevazionePianoOrganizzativoValidator implements Validator {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private IRilevazionePianoOrganizzativoService rilevazionePianoOrganizzativoService;
	
	@Override
	public boolean supports(Class<?> clazz) {
		return true;
	}
	
	@Override
	public void validate(Object target, Errors errors) {
		try {
			ValidationUtils.rejectIfEmpty(errors, "statoRilevazione.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "dataScadenza", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);

			if (!errors.hasErrors()) {
				RilevazionePianoOrganizzativoAttribute attribute = (RilevazionePianoOrganizzativoAttribute) target;
				
				RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = rilevazionePianoOrganizzativoService.getRilevazionePianoOrganizzativoByKey(attribute.getKey());
				if (DateUtils.parseDate(attribute.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).before(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getRilevazione().getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT)) 
						&& !DateUtils.isSameDay(DateUtils.parseDate(attribute.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getRilevazione().getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT))) {
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_DATE_SCADENZA_BEFORE, null, StringUtils.EMPTY);
				}
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_SYSTEM, null, StringUtils.EMPTY);
		}
	}
}