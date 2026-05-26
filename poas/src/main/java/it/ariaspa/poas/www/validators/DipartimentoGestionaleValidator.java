package it.ariaspa.poas.www.validators;

import java.util.Objects;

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

import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.spring.dto.DipartimentoGestionaleDto;
import it.ariaspa.poas.spring.services.IDipartimentoGestionaleService;

@Component
public class DipartimentoGestionaleValidator implements Validator {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
	private Environment environment;
	@Autowired
	private IDipartimentoGestionaleService dipartimentoGestionaleService;

	@Override
	public boolean supports(Class<?> clazz) {
		return true;
	}
	
	@Override
	public void validate(Object target, Errors errors) {
		try {
			ValidationUtils.rejectIfEmpty(errors, "dipartimentoGestionaleSource.codice", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "descrizione", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "progressivo", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "direzione.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "azione.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);

			DipartimentoGestionaleDto attribute = (DipartimentoGestionaleDto) target;
			
			if (StringUtils.isEmpty(attribute.getFlagApprovazioneDataAttuazione()) && StringUtils.isEmpty(attribute.getDataAttuazione())) {
				errors.rejectValue("dataAttuazione", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			} else if (Objects.nonNull(attribute.getAzione()) && Objects.nonNull(attribute.getAzione().getConfig()) && StringUtils.equals(attribute.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE) && StringUtils.isEmpty(attribute.getFlagApprovazioneDataTermine()) && StringUtils.isEmpty(attribute.getDataTermine())) {
				errors.rejectValue("dataTermine", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			} else if (Objects.nonNull(attribute.getAzione()) && Objects.nonNull(attribute.getAzione().getConfig()) && StringUtils.equals(attribute.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_DENOMINAZIONE)) {
				String codice = StringUtils.join(attribute.getDipartimentoGestionaleSource().getCodice(), StringUtils.leftPad(attribute.getProgressivo(), 2, Integer.toString(0)));
				DipartimentoGestionaleDto dipartimentoGestionalePreviousDto = dipartimentoGestionaleService.getDipartimentoGestionalePreviousByNaturalId(attribute.getPianoOrganizzativo().getKey(), codice);

				if (Objects.nonNull(dipartimentoGestionalePreviousDto) && StringUtils.equalsIgnoreCase(attribute.getDescrizione(), dipartimentoGestionalePreviousDto.getDescrizione()) && !StringUtils.equals(dipartimentoGestionalePreviousDto.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_DENOMINAZIONE)) {
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_DIFFERENT, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DENOMINAZIONE)}, StringUtils.EMPTY);
				}
			} else if (Objects.nonNull(attribute.getAzione()) && Objects.nonNull(attribute.getAzione().getConfig()) && StringUtils.equals(attribute.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE) && StringUtils.isNotEmpty(attribute.getDataAttuazione()) && StringUtils.isNotEmpty(attribute.getDataTermine())) {
				if (DateUtils.parseDate(attribute.getDataTermine(), GenericConstants.FORMAT_DATE_DEFAULT).before(DateUtils.parseDate(attribute.getDataAttuazione(), GenericConstants.FORMAT_DATE_DEFAULT))) {
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_AFTER_EQUAL, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_ATTIVAZIONE), environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_TERMINE)}, StringUtils.EMPTY);
				}
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_SYSTEM, null, StringUtils.EMPTY);
		}
	}
}