package it.ariaspa.poas.www.validators;

import java.util.Objects;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections.CollectionUtils;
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

import it.ariaspa.poas.app.generals.collections.predicates.DipartimentoFunzionaleEnteFoundPredicate;
import it.ariaspa.poas.app.generals.collections.predicates.DipartimentoFunzionaleEnteNotEmptyKeyPredicate;
import it.ariaspa.poas.app.generals.collections.predicates.DipartimentoFunzionaleUnitaOrganizzativaNotEmptyKeyPredicate;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.spring.dto.DipartimentoFunzionaleDto;
import it.ariaspa.poas.spring.dto.DipartimentoFunzionaleEnteDto;
import it.ariaspa.poas.spring.services.IDipartimentoFunzionaleService;

@Component
public class DipartimentoFunzionaleInteraziendaleValidator implements Validator {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private IDipartimentoFunzionaleService dipartimentoFunzionaleService;

	@Override
	public boolean supports(Class<?> clazz) {
		return true;
	}
	
	@Override
	public void validate(Object target, Errors errors) {
		try {
			ValidationUtils.rejectIfEmpty(errors, "dipartimentoFunzionaleSource.codice", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "progressivo", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "descrizione", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "direzione.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "azione.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			
			DipartimentoFunzionaleDto attribute = (DipartimentoFunzionaleDto) target;
			
			if (StringUtils.isEmpty(attribute.getFlagApprovazioneDataAttuazione()) && StringUtils.isEmpty(attribute.getDataAttuazione()))
				errors.rejectValue("dataAttuazione", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			
			if (StringUtils.equals(attribute.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE) && StringUtils.isEmpty(attribute.getFlagApprovazioneDataTermine()) && StringUtils.isEmpty(attribute.getDataTermine()))
				errors.rejectValue("dataTermine", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);

			if (!errors.hasErrors()) {
				String keyEnte = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY);
				
				if (Objects.nonNull(attribute.getAzione()) && Objects.nonNull(attribute.getAzione().getConfig()) && StringUtils.equals(attribute.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_DENOMINAZIONE)) {
					String codice = StringUtils.join(attribute.getDipartimentoFunzionaleSource().getCodice(), StringUtils.leftPad(attribute.getProgressivo(), 2, Integer.toString(0)));
					DipartimentoFunzionaleDto dipartimentoFunzionalePreviousDto = dipartimentoFunzionaleService.getDipartimentoFunzionalePreviousByNaturalId(attribute.getPianoOrganizzativo().getKey(), codice);

					if (Objects.nonNull(dipartimentoFunzionalePreviousDto) && StringUtils.equalsIgnoreCase(attribute.getDescrizione(), dipartimentoFunzionalePreviousDto.getDescrizione()) && !StringUtils.equals(dipartimentoFunzionalePreviousDto.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_DENOMINAZIONE)) {
						errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_DIFFERENT, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DENOMINAZIONE)}, StringUtils.EMPTY);
					}
				} else if (StringUtils.equals(attribute.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE) && StringUtils.isNotEmpty(attribute.getDataAttuazione()) && StringUtils.isNotEmpty(attribute.getDataTermine())) {
					if (DateUtils.parseDate(attribute.getDataTermine(), GenericConstants.FORMAT_DATE_DEFAULT).before(DateUtils.parseDate(attribute.getDataAttuazione(), GenericConstants.FORMAT_DATE_DEFAULT)))
						errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_AFTER_EQUAL, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_ATTIVAZIONE), environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_TERMINE)}, StringUtils.EMPTY);
				} 
				
				DipartimentoFunzionaleEnteDto dipartimentoFunzionaleEnteDto = (DipartimentoFunzionaleEnteDto) CollectionUtils.find(attribute.getDipartimentoFunzionaleEnti(), new DipartimentoFunzionaleEnteFoundPredicate(keyEnte));
				if (Objects.nonNull(dipartimentoFunzionaleEnteDto) && StringUtils.equals(dipartimentoFunzionaleEnteDto.getFlagCapofila(), GenericConstants.FLAG_N) && StringUtils.isEmpty(dipartimentoFunzionaleEnteDto.getFlagAccettazione())) 
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_MANDATORY_FLAG_ACCETTAZIONE, null, StringUtils.EMPTY);
				
				if (Objects.nonNull(attribute.getDipartimentoFunzionaleEnti()) && CollectionUtils.countMatches(attribute.getDipartimentoFunzionaleEnti(), new DipartimentoFunzionaleEnteNotEmptyKeyPredicate()) < 2)
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_OCCURRENCE_MINIMUM_FIELD, new String[] {GenericConstants.ARTICLE_DUE, environment.getProperty(PropertyConstants.PROPERTY_LABEL_ENTI)}, StringUtils.EMPTY);
				
				if (
					(Objects.nonNull(dipartimentoFunzionaleEnteDto) && StringUtils.equals(dipartimentoFunzionaleEnteDto.getFlagCapofila(), GenericConstants.FLAG_Y)) ||
					(Objects.nonNull(dipartimentoFunzionaleEnteDto) && StringUtils.equals(dipartimentoFunzionaleEnteDto.getFlagCapofila(), GenericConstants.FLAG_N) && StringUtils.isNotEmpty(dipartimentoFunzionaleEnteDto.getFlagAccettazione()) && StringUtils.equals(dipartimentoFunzionaleEnteDto.getFlagAccettazione(), GenericConstants.FLAG_Y))
				) {
					if (CollectionUtils.countMatches(attribute.getDipartimentoFunzionaleUnitaOrganizzative(), new DipartimentoFunzionaleUnitaOrganizzativaNotEmptyKeyPredicate()) < 1)
						errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_OCCURRENCE_MINIMUM_FIELD, new String[] {GenericConstants.ARTICLE_UNA, environment.getProperty(PropertyConstants.PROPERTY_LABEL_STRUTTURA)}, StringUtils.EMPTY);
				}
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_SYSTEM, null, StringUtils.EMPTY);
		}
	}
}