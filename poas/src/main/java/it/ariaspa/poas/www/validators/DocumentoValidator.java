package it.ariaspa.poas.www.validators;

import java.util.Objects;
import java.util.regex.Pattern;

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
import it.ariaspa.poas.www.attributes.DocumentoAttribute;

@Component
public class DocumentoValidator implements Validator {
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
			ValidationUtils.rejectIfEmpty(errors, "nome", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "formato.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "tipologiaCaricamento.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "tipologiaDocumento.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "flagInvio", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "flagObbligatorio", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "ordine", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "dataInizioValidita", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "dataFineValidita", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
		
			if (!errors.hasErrors()) {
				DocumentoAttribute attribute = (DocumentoAttribute) target;
				
				if (StringUtils.isNotEmpty(attribute.getNome()) && !Pattern.matches(GenericConstants.PATTERN_ALFANUMERIC, attribute.getNome())) {
					errors.rejectValue("nome", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_PATTERN_ALFANUMERIC);
				} else if (Objects.nonNull(attribute.getTipologiaCaricamento()) && Objects.nonNull(attribute.getTipologiaCaricamento().getConfig()) && StringUtils.equals(attribute.getTipologiaCaricamento().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_TIPO_CARICAMENTO_PRE_CARICATO) && StringUtils.isEmpty(attribute.getDocumentoDaPrecaricare().getKey())) {
					errors.rejectValue("documentoDaPrecaricare.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
				} else if (StringUtils.isNotEmpty(attribute.getOrdine()) && !Pattern.matches(GenericConstants.PATTERN_INTEGER, attribute.getOrdine())) {
					errors.rejectValue("ordine", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_PATTERN_INTEGER);
				} else if (StringUtils.isNotEmpty(attribute.getDataInizioValidita()) && StringUtils.isNotEmpty(attribute.getDataFineValidita()) && DateUtils.parseDate(attribute.getDataFineValidita(), GenericConstants.FORMAT_DATE_DEFAULT).before(DateUtils.parseDate(attribute.getDataInizioValidita(), GenericConstants.FORMAT_DATE_DEFAULT))) {
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_AFTER_EQUAL, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_INIZIO_VALIDITA), environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_FINE_VALIDITA)}, StringUtils.EMPTY);
				}
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_SYSTEM, null, StringUtils.EMPTY);
		}
	}
}