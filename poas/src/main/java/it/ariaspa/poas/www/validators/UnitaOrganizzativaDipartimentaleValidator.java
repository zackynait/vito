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
public class UnitaOrganizzativaDipartimentaleValidator implements Validator {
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
			
			if (StringUtils.equals(attribute.getTipologiaStruttura().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_SEMPLICE) && (Objects.isNull(attribute.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1()) || StringUtils.isEmpty(attribute.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1().getKey())))
				errors.rejectValue("unitaOrganizzativaRel.unitaOrganizzativaLivello1.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);

			if (StringUtils.equals(enteDto.getTipologiaEnte().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_TIPO_ENTE_ASST) && (Objects.isNull(attribute.getArea()) || StringUtils.isEmpty(attribute.getArea().getKey())))
				errors.rejectValue("area.key", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			
			if (StringUtils.isEmpty(attribute.getFlagApprovazioneDataAttuazione()) && StringUtils.isEmpty(attribute.getDataAttuazione()))
				errors.rejectValue("dataAttuazione", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);
			
			if (StringUtils.equals(attribute.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE) && StringUtils.isEmpty(attribute.getFlagApprovazioneDataTermine()) && StringUtils.isEmpty(attribute.getDataTermine()))
				errors.rejectValue("dataTermine", PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_NOT_EMPTY);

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
					if (StringUtils.equals(attribute.getTipologiaStruttura().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_COMPLESSA) || StringUtils.equals(attribute.getTipologiaStruttura().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_SEMPLICE_DIPARTIMENTALE)) {
						String codice = StringUtils.join(attribute.getUnitaOrganizzativaSource().getCodice(), StringUtils.leftPad(attribute.getProgressivo(), 2, Integer.toString(0)));
						UnitaOrganizzativaDto unitaOrganizzativaPreviousDto = unitaOrganizzativaService.getUnitaOrganizzativaPreviousByNaturalId(attribute.getPianoOrganizzativo().getKey(), codice, attribute.getPresidioSource().getCodice());

						if (Objects.nonNull(unitaOrganizzativaPreviousDto) && StringUtils.equals(attribute.getDipartimentoGestionale().getCodice(), unitaOrganizzativaPreviousDto.getDipartimentoGestionale().getCodice()) && !StringUtils.equals(unitaOrganizzativaPreviousDto.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_AFFERENZA)) {
							errors.reject(PropertyConstants.PROPERTY_MESSAGE_ERROR_VALIDATION_FIELD_DIFFERENT, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DIPARTIMENTO_GESTIONALE)}, StringUtils.EMPTY);
						}
					} else {
						String codice = StringUtils.join(attribute.getUnitaOrganizzativaSource().getCodice(), StringUtils.leftPad(attribute.getProgressivo(), 2, Integer.toString(0)));
						
						UnitaOrganizzativaDto unitaOrganizzativaAfferenteDto = unitaOrganizzativaService.getUnitaOrganizzativaByKey(attribute.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1().getKey());
						UnitaOrganizzativaDto unitaOrganizzativaPreviousDto = unitaOrganizzativaService.getUnitaOrganizzativaPreviousByNaturalId(attribute.getPianoOrganizzativo().getKey(), codice, attribute.getPresidioSource().getCodice());

						if (Objects.nonNull(unitaOrganizzativaPreviousDto) && StringUtils.equals(unitaOrganizzativaAfferenteDto.getCodice(), unitaOrganizzativaPreviousDto.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1().getCodice()) && StringUtils.equals(unitaOrganizzativaAfferenteDto.getPresidioSource().getCodice(), unitaOrganizzativaPreviousDto.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1().getPresidioSource().getCodice()) && !StringUtils.equals(unitaOrganizzativaPreviousDto.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_AFFERENZA)) {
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