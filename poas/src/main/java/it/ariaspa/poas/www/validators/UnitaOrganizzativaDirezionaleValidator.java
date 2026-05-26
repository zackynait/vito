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

import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.UnitaOrganizzativaDto;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.IUnitaOrganizzativaService;

@Component
public class UnitaOrganizzativaDirezionaleValidator implements Validator {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
	private Environment environment;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private IEnteService enteService;
	@Autowired
	private IUnitaOrganizzativaService unitaOrganizzativaService;

	@Override
	public boolean supports(Class<?> clazz) {
		return true;
	}
	
	@Override
	public void validate(Object target, Errors errors) {
		try {
			ValidationUtils.rejectIfEmpty(errors, "dipartimentoGestionale.codice", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "presidioSource.codice", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "unitaOrganizzativaSource.codice", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "progressivo", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "descrizione", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "tipologiaStruttura.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			ValidationUtils.rejectIfEmpty(errors, "azione.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
		
			String keyEnte = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY);
			EnteDto enteDto = enteService.getEnteByKey(keyEnte);

			UnitaOrganizzativaDto attribute = (UnitaOrganizzativaDto) target;
			
			if ((StringUtils.equals(attribute.getTipologiaStruttura().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_SEMPLICE_DISTRETTUALE) || StringUtils.equals(attribute.getTipologiaStruttura().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_ARTICOLAZIONI)) && (Objects.isNull(attribute.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1()) || StringUtils.isEmpty(attribute.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1().getKey())))
				errors.rejectValue("unitaOrganizzativaRel.unitaOrganizzativaLivello1.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			
			if (StringUtils.equals(enteDto.getTipologiaEnte().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_TIPO_ENTE_ASST) && (Objects.isNull(attribute.getArea()) || StringUtils.isEmpty(attribute.getArea().getKey())))
				errors.rejectValue("area.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			
			if (StringUtils.isEmpty(attribute.getFlagApprovazioneDataAttuazione()) && StringUtils.isEmpty(attribute.getDataAttuazione()))
				errors.rejectValue("dataAttuazione", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			
			if (StringUtils.equals(attribute.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE) && StringUtils.isEmpty(attribute.getFlagApprovazioneDataTermine()) && StringUtils.isEmpty(attribute.getDataTermine()))
				errors.rejectValue("dataTermine", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);

			if (StringUtils.equals(attribute.getUnitaOrganizzativaSource().getFlagDistrettoAfferenza(), GenericConstants.FLAG_Y) && StringUtils.isEmpty(attribute.getIndirizzo()))
				errors.rejectValue("indirizzo", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);

			if (StringUtils.equals(attribute.getUnitaOrganizzativaSource().getFlagDistrettoAfferenza(), GenericConstants.FLAG_Y) && (Objects.isNull(attribute.getProvincia()) || StringUtils.isEmpty(attribute.getProvincia().getKey()))) 
				errors.rejectValue("provincia.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			
			if (StringUtils.equals(attribute.getUnitaOrganizzativaSource().getFlagDistrettoAfferenza(), GenericConstants.FLAG_Y) && (Objects.isNull(attribute.getComune()) || StringUtils.isEmpty(attribute.getComune().getKey())))
				errors.rejectValue("comune.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
				
			if (!errors.hasErrors()) {
				if (StringUtils.equals(attribute.getFlagFunzione(), GenericConstants.FLAG_Y) && CollectionUtils.size(attribute.getUnitaOrganizzativaFunzioni()) == 0) {
					errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_OCCURRENCE_MINIMUM_FIELD, new String[] {GenericConstants.ARTICLE_UNA, environment.getProperty(PropertyConstants.PROPERTY_LABEL_FUNZIONE)}, StringUtils.EMPTY);
				} else if (Objects.nonNull(attribute.getAzione()) && Objects.nonNull(attribute.getAzione().getConfig()) && StringUtils.equals(attribute.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_DENOMINAZIONE)) {
					String codice = StringUtils.join(attribute.getUnitaOrganizzativaSource().getCodice(), StringUtils.leftPad(attribute.getProgressivo(), 2, Integer.toString(0)));
					UnitaOrganizzativaDto unitaOrganizzativaPreviousDto = unitaOrganizzativaService.getUnitaOrganizzativaPreviousByNaturalId(attribute.getPianoOrganizzativo().getKey(), codice, attribute.getPresidioSource().getCodice());

					if (Objects.nonNull(unitaOrganizzativaPreviousDto) && StringUtils.equalsIgnoreCase(attribute.getDescrizione(), unitaOrganizzativaPreviousDto.getDescrizione()) && !StringUtils.equals(unitaOrganizzativaPreviousDto.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_DENOMINAZIONE)) {
						errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_DIFFERENT, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DENOMINAZIONE)}, StringUtils.EMPTY);
					}
				} else if (Objects.nonNull(attribute.getAzione()) && Objects.nonNull(attribute.getAzione().getConfig()) && StringUtils.equals(attribute.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_AFFERENZA)) {
					if (StringUtils.equals(attribute.getTipologiaStruttura().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_COMPLESSA)) {
						String codice = StringUtils.join(attribute.getUnitaOrganizzativaSource().getCodice(), StringUtils.leftPad(attribute.getProgressivo(), 2, Integer.toString(0)));
						UnitaOrganizzativaDto unitaOrganizzativaPreviousDto = unitaOrganizzativaService.getUnitaOrganizzativaPreviousByNaturalId(attribute.getPianoOrganizzativo().getKey(), codice, attribute.getPresidioSource().getCodice());

						if (Objects.nonNull(unitaOrganizzativaPreviousDto) && StringUtils.equals(attribute.getDipartimentoGestionale().getCodice(), unitaOrganizzativaPreviousDto.getDipartimentoGestionale().getCodice()) && !StringUtils.equals(unitaOrganizzativaPreviousDto.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_AFFERENZA)) {
							errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_DIFFERENT, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DIREZIONE)}, StringUtils.EMPTY);
						}
					} else {
						String codice = StringUtils.join(attribute.getUnitaOrganizzativaSource().getCodice(), StringUtils.leftPad(attribute.getProgressivo(), 2, Integer.toString(0)));
						
						UnitaOrganizzativaDto unitaOrganizzativaAfferenteDto = StringUtils.isNotEmpty(attribute.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1().getKey()) ? unitaOrganizzativaService.getUnitaOrganizzativaByKey(attribute.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1().getKey()) : null;
						UnitaOrganizzativaDto unitaOrganizzativaPreviousDto = unitaOrganizzativaService.getUnitaOrganizzativaPreviousByNaturalId(attribute.getPianoOrganizzativo().getKey(), codice, attribute.getPresidioSource().getCodice());

						if (Objects.nonNull(unitaOrganizzativaPreviousDto) && StringUtils.equals(Objects.nonNull(unitaOrganizzativaAfferenteDto) ? unitaOrganizzativaAfferenteDto.getCodice() : StringUtils.EMPTY, Objects.nonNull(unitaOrganizzativaPreviousDto.getUnitaOrganizzativaRel()) ? unitaOrganizzativaPreviousDto.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1().getCodice() : StringUtils.EMPTY) && StringUtils.equals(Objects.nonNull(unitaOrganizzativaAfferenteDto) ? unitaOrganizzativaAfferenteDto.getPresidioSource().getCodice() : StringUtils.EMPTY, Objects.nonNull(unitaOrganizzativaPreviousDto.getUnitaOrganizzativaRel()) ? unitaOrganizzativaPreviousDto.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1().getPresidioSource().getCodice() : StringUtils.EMPTY) && !StringUtils.equals(unitaOrganizzativaPreviousDto.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_AFFERENZA)) {
							errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_DIFFERENT, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_STRUTTURA_AFFERENTE)}, StringUtils.EMPTY);
						}
					}
				} else if (StringUtils.equals(attribute.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE) && StringUtils.isNotEmpty(attribute.getDataAttuazione()) && StringUtils.isNotEmpty(attribute.getDataTermine())) {
					if (DateUtils.parseDate(attribute.getDataTermine(), GenericConstants.FORMAT_DATE_DEFAULT).before(DateUtils.parseDate(attribute.getDataAttuazione(), GenericConstants.FORMAT_DATE_DEFAULT))) {
						errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_AFTER_EQUAL, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_ATTIVAZIONE), environment.getProperty(PropertyConstants.PROPERTY_LABEL_DATA_TERMINE)}, StringUtils.EMPTY);
					}
				}
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_SYSTEM, null, StringUtils.EMPTY);
		}	
	}
}