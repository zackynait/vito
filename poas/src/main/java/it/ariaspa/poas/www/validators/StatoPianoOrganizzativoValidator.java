package it.ariaspa.poas.www.validators;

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
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.commons.CommonsMultipartResolver;

import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.spring.dto.ConfigDto;
import it.ariaspa.poas.spring.services.IConfigService;
import it.ariaspa.poas.www.attributes.StatoPianoOrganizzativoAttribute;

@Component
public class StatoPianoOrganizzativoValidator implements Validator {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private CommonsMultipartResolver multipartResolver;
	@Autowired
	private IConfigService configService;
	
	@Override
	public boolean supports(Class<?> clazz) {
		return true;
	}
	
	@Override
	public void validate(Object target, Errors errors) {
		try {
			ValidationUtils.rejectIfEmpty(errors, "keyStatoIniziale", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "keyTipologiaEnte", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "keysEnte", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "keyStatoFinale", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			
			if (!errors.hasErrors()) {
				StatoPianoOrganizzativoAttribute attribute = (StatoPianoOrganizzativoAttribute) target;
				
				String keyStatoFinale = attribute.getKeyStatoFinale();
				String dataApprovazione = attribute.getDataApprovazione();
				String numeroDelibera = attribute.getNumeroDelibera();
				MultipartFile documentoDelibera = attribute.getDocumentoDelibera();
				
				if (StringUtils.isNotEmpty(keyStatoFinale)) {
					ConfigDto configDto = configService.getConfigByCodiceRiferimento(keyStatoFinale);
					String codiceStatoFinaleTrascodificato = configDto.getCodice();

					if (StringUtils.isNotEmpty(codiceStatoFinaleTrascodificato) && ConfigConstants.CONFIG_STATI_APPROVATI.contains(codiceStatoFinaleTrascodificato) && StringUtils.isEmpty(dataApprovazione)) {
						ValidationUtils.rejectIfEmpty(errors, "dataApprovazione", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
					}
					
					if (StringUtils.isNotEmpty(codiceStatoFinaleTrascodificato) && ConfigConstants.CONFIG_STATI_APPROVATI.contains(codiceStatoFinaleTrascodificato) && StringUtils.isEmpty(numeroDelibera)) {
						ValidationUtils.rejectIfEmpty(errors, "numeroDelibera", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
					}
					
					if (StringUtils.isNotEmpty(codiceStatoFinaleTrascodificato) && ConfigConstants.CONFIG_STATI_APPROVATI.contains(codiceStatoFinaleTrascodificato) && StringUtils.isEmpty(documentoDelibera.getOriginalFilename())) {
						errors.rejectValue("documentoDelibera", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
					}
					
					if (!errors.hasErrors()) {
						if (StringUtils.isNotEmpty(codiceStatoFinaleTrascodificato) && ConfigConstants.CONFIG_STATI_APPROVATI.contains(codiceStatoFinaleTrascodificato) && !StringUtils.equals(documentoDelibera.getContentType(), request.getServletContext().getMimeType(GenericConstants.FILE_EXTENSION_PDF))) {
							errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FILE_CONTENT_TYPE, null, StringUtils.EMPTY);
						} else if (StringUtils.isNotEmpty(codiceStatoFinaleTrascodificato) && ConfigConstants.CONFIG_STATI_APPROVATI.contains(codiceStatoFinaleTrascodificato) && Long.valueOf(documentoDelibera.getSize()).compareTo(Long.valueOf(multipartResolver.getFileUpload().getSizeMax())) > 0) {
							errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FILE_SIZE, null, StringUtils.EMPTY);
						}
					}
				}
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_SYSTEM, null, StringUtils.EMPTY);
		}
	}
}