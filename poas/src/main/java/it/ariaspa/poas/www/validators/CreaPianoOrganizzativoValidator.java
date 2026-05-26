package it.ariaspa.poas.www.validators;

import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections4.CollectionUtils;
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
import org.springframework.web.servlet.HandlerMapping;

import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.spring.dto.DocumentoEnteDto;
import it.ariaspa.poas.spring.dto.TempoDto;
import it.ariaspa.poas.spring.services.ITempoService;
import it.ariaspa.poas.www.attributes.CreaPianoOrganizzativoAttribute;

@Component
public class CreaPianoOrganizzativoValidator implements Validator {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
	private Environment environment;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private ITempoService tempoService;
	
	@Override
	public boolean supports(Class<?> clazz) {
		return true;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public void validate(Object target, Errors errors) {
		try {
			Map<String, String> map = Objects.nonNull(request.getAttribute(HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE)) ? (Map<String, String>) request.getAttribute(HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE) : new HashMap<>();
			String step = map.get("step");
			
			CreaPianoOrganizzativoAttribute attribute = (CreaPianoOrganizzativoAttribute) target;

			if (Objects.nonNull(step) && Integer.valueOf(step).compareTo(Integer.valueOf(2)) == 0) {
				ValidationUtils.rejectIfEmpty(errors, "scelta", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			} else if (Objects.nonNull(step) && Integer.valueOf(step).compareTo(Integer.valueOf(3)) == 0) {
				if (attribute.getScelta().compareTo(Integer.valueOf(1)) == 0) {
					ValidationUtils.rejectIfEmpty(errors, "periodoDa", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
					ValidationUtils.rejectIfEmpty(errors, "periodoA", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
				
					Pattern pattern = Pattern.compile(GenericConstants.PATTERN_INTEGER);
				    if (!pattern.matcher(attribute.getPeriodoDa()).matches()) {
						errors.rejectValue("periodoDa", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_PATTERN_INTEGER);
				    }
				    
				    if (!pattern.matcher(attribute.getPeriodoA()).matches()) {
						errors.rejectValue("periodoA", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_PATTERN_INTEGER);
				    }
				    
				    if (!errors.hasErrors()) {
				    	if (Integer.valueOf(attribute.getPeriodoDa())>=Integer.valueOf(attribute.getPeriodoA())) {
							errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_AFTER, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_PERIODO_DA), environment.getProperty(PropertyConstants.PROPERTY_LABEL_PERIODO_A)}, StringUtils.EMPTY);
				    	}
				    }
				}
			} else if (Objects.nonNull(step) && Integer.valueOf(step).compareTo(Integer.valueOf(4)) == 0) {
				if (attribute.getScelta().compareTo(Integer.valueOf(1)) == 0) {
					ValidationUtils.rejectIfEmpty(errors, "dataInizioValidita", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
					ValidationUtils.rejectIfEmpty(errors, "dataFineValidita", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
	
					if (!errors.hasErrors()) {
						if (StringUtils.isNotEmpty(attribute.getDataInizioValidita()) && StringUtils.isNotEmpty(attribute.getDataFineValidita()) && DateUtils.parseDate(attribute.getDataFineValidita(), GenericConstants.FORMAT_DATE_DEFAULT).before(DateUtils.parseDate(attribute.getDataInizioValidita(), GenericConstants.FORMAT_DATE_DEFAULT))) {
							errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_AFTER_EQUAL, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_FINE_VALIDITA), environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_INIZIO_VALIDITA)}, StringUtils.EMPTY);
						}
						
						GregorianCalendar calendarInizioValidita = new GregorianCalendar();
						calendarInizioValidita.setTime(DateUtils.parseDate(attribute.getDataInizioValidita(), GenericConstants.FORMAT_DATE_DEFAULT));
						int annoInizioValidita = calendarInizioValidita.get(Calendar.YEAR);
						
						if (attribute.getScelta().compareTo(Integer.valueOf(1)) == 0) {
							if (annoInizioValidita<Integer.parseInt(attribute.getPeriodoDa()) || annoInizioValidita>Integer.parseInt(attribute.getPeriodoA())) {
								errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_INTERVAL_RANGE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_INIZIO_VALIDITA), environment.getProperty(PropertyConstants.PROPERTY_LABEL_PERIODO_DA), environment.getProperty(PropertyConstants.PROPERTY_LABEL_PERIODO_A)}, StringUtils.EMPTY);
							}
						} else if (attribute.getScelta().compareTo(Integer.valueOf(2)) == 0) {
							TempoDto tempoDto = tempoService.getTempoByKey(attribute.getKeyTempo());
							
							if (annoInizioValidita<tempoDto.getPeriodoDa() || annoInizioValidita>tempoDto.getPeriodoA()) {
								errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_INTERVAL_RANGE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_INIZIO_VALIDITA), environment.getProperty(PropertyConstants.PROPERTY_LABEL_PERIODO_DA), environment.getProperty(PropertyConstants.PROPERTY_LABEL_PERIODO_A)}, StringUtils.EMPTY);
							}
						}
					}
				} else if (attribute.getScelta().compareTo(Integer.valueOf(2)) == 0) {
					ValidationUtils.rejectIfEmpty(errors, "keyTempo", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
				}
			} else if (Objects.nonNull(step) && Integer.valueOf(step).compareTo(Integer.valueOf(5)) == 0) {
				ValidationUtils.rejectIfEmpty(errors, "dataInizioProtocollazione", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
				ValidationUtils.rejectIfEmpty(errors, "dataFineProtocollazione", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
				
				if (StringUtils.isNotEmpty(attribute.getDataInizioProtocollazione()) && StringUtils.isNotEmpty(attribute.getDataFineProtocollazione()) && DateUtils.parseDate(attribute.getDataFineProtocollazione(), GenericConstants.FORMAT_DATE_DEFAULT).before(DateUtils.parseDate(attribute.getDataInizioProtocollazione(), GenericConstants.FORMAT_DATE_DEFAULT))) {
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_AFTER_EQUAL, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_FINE_PROTOCOLLAZIONE), environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_INIZIO_PROTOCOLLAZIONE)}, StringUtils.EMPTY);
				}
			} else if (Objects.nonNull(step) && Integer.valueOf(step).compareTo(Integer.valueOf(6)) == 0) {
				List<DocumentoEnteDto> documentiEnti = Arrays.asList(attribute.getDocumentoEnti());
				if (CollectionUtils.isNotEmpty(documentiEnti)) {
					boolean found = false;
					
					Iterator<DocumentoEnteDto> itDocumentoEnti = documentiEnti.iterator();
					while (itDocumentoEnti.hasNext()) {
						DocumentoEnteDto documentoEnteDto = itDocumentoEnti.next();
						
						if (StringUtils.isNotEmpty(documentoEnteDto.getKeyDocumento())) {
							found = true;
							
							if (CollectionUtils.isEmpty(documentoEnteDto.getKeysEnte())) {
								errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_MANDATORY_COLLECTION_FIELD_MALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_ENTE)}, StringUtils.EMPTY);
								break;
							}
						}
					}
					
					if (!found) errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_MANDATORY_COLLECTION_FIELD_MALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DOCUMENTO)}, StringUtils.EMPTY);
				}
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_SYSTEM, null, StringUtils.EMPTY);
		}
	}
}