package it.ariaspa.poas.www.validators;

import java.util.List;
import java.util.Objects;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.MimeType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.commons.CommonsMultipartResolver;

import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDocumentoDto;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoDocumentoService;
import it.ariaspa.poas.www.attributes.ModuloAttribute;

@Component
public class ModuloValidator implements Validator {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private CommonsMultipartResolver multipartResolver;
	@Autowired
	private IPianoOrganizzativoDocumentoService pianoOrganizzativoDocumentoService;
	
	@Override
	public boolean supports(Class<?> clazz) {
		return true;
	}
	
	@Override
	public void validate(Object target, Errors errors) {
		try {
			ModuloAttribute attribute = (ModuloAttribute) target;

			MultipartFile file = attribute.getFile();
			if (StringUtils.isEmpty(file.getOriginalFilename())) {
				errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FILE_MANDATORY_FIELD, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DOCUMENTO)}, StringUtils.EMPTY);
			} else {
				PianoOrganizzativoDocumentoDto pianoOrganizzativoDocumentoDto = pianoOrganizzativoDocumentoService.getPianoOrganizzativoDocumentoByKey(attribute.getKey());
				if (Objects.nonNull(pianoOrganizzativoDocumentoDto)) {
					String estensioneDocumento = pianoOrganizzativoDocumentoDto.getDocumento().getFormato().getEstensione();
					
					List<MimeType> mimeTypes = MimeTypeUtils.parseMimeTypes(request.getServletContext().getMimeType(estensioneDocumento));
					logger.info("Content-Type del documento caricato: " + file.getContentType());
					logger.info("Tutti i Content-Types ammessi per l'estensione '" + estensioneDocumento + "' sono: " + StringUtils.join(mimeTypes, GenericConstants.FLAG_COMMA));
					
					if (!CollectionUtils.contains(mimeTypes.iterator(), MimeTypeUtils.parseMimeType(file.getContentType()))) {
						errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FILE_CONTENT_TYPE, null, StringUtils.EMPTY);
					} else if (Long.valueOf(file.getSize()).compareTo(Long.valueOf(multipartResolver.getFileUpload().getSizeMax())) > 0) {
						errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FILE_SIZE, null, StringUtils.EMPTY);
					}
				}				
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_SYSTEM, null, StringUtils.EMPTY);
		}
	}
}