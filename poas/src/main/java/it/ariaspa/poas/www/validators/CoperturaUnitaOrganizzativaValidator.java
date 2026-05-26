package it.ariaspa.poas.www.validators;

import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.spring.dto.CoperturaUnitaOrganizzativaDto;
import it.ariaspa.poas.spring.dto.RilevazionePianoOrganizzativoDto;
import it.ariaspa.poas.spring.services.IContattoService;
import it.ariaspa.poas.spring.services.IRilevazionePianoOrganizzativoService;

@Component
public class CoperturaUnitaOrganizzativaValidator implements Validator {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private IRilevazionePianoOrganizzativoService rilevazionePianoOrganizzativoService;
	@Autowired
	private IContattoService contattoService;
	
	@Override
	public boolean supports(Class<?> clazz) {
		return true;
	}
	
	@Override
	public void validate(Object target, Errors errors) {
		try {
			String keyRilevazionePianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY);
			RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = rilevazionePianoOrganizzativoService.getRilevazionePianoOrganizzativoByKey(keyRilevazionePianoOrganizzativo);

			CoperturaUnitaOrganizzativaDto attribute = (CoperturaUnitaOrganizzativaDto) target;
			
			if (StringUtils.equals(request.getParameter(AttributeConstants.PARAMETER_OPERATION), GenericConstants.OPERATION_MODIFY)) {
				ValidationUtils.rejectIfEmpty(errors, "tipologiaCopertura.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
				
				if (StringUtils.equals(attribute.getTipologiaCopertura().getFlagTitolareAttivo(), GenericConstants.FLAG_Y)) {
					ValidationUtils.rejectIfEmpty(errors, "nominativoTitolare", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
					
					Pattern pattern = Pattern.compile(GenericConstants.PATTERN_CODICE_FISCALE);
				    if (!pattern.matcher(attribute.getCodiceFiscaleTitolare()).matches()) {
				    	errors.rejectValue("codiceFiscaleTitolare", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_PATTERN_INCONSISTENT);
				    }
				}
			} else if (StringUtils.equals(request.getParameter(AttributeConstants.PARAMETER_OPERATION), GenericConstants.OPERATION_CONFIRM) && rilevazionePianoOrganizzativoService.getRilevazioniCopertureEmptyByKeyCount(rilevazionePianoOrganizzativoDto.getKey()).compareTo(Long.valueOf(0)) > 0) {
				errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_COPERTURE_EMPTY, null, StringUtils.EMPTY);
			} else if (StringUtils.equals(request.getParameter(AttributeConstants.PARAMETER_OPERATION), GenericConstants.OPERATION_CONFIRM) && contattoService.getContattiPresentiCount(rilevazionePianoOrganizzativoDto.getPianoOrganizzativo().getEnte().getKey(), ConfigConstants.CONFIG_CODICE_TIPO_CONTATTO_MONITORAGGIO_COPERTURA).compareTo(Long.valueOf(0)) == 0) {
				errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_CONTATTI_EMPTY, null, StringUtils.EMPTY);
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_SYSTEM, null, StringUtils.EMPTY);
		}
	}
}