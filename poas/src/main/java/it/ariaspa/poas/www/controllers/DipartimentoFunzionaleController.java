package it.ariaspa.poas.www.controllers;

import java.util.LinkedHashSet;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.databind.ObjectMapper;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.FunzioneDto;
import it.ariaspa.poas.spring.dto.UnitaOrganizzativaDto;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.IFunzioneService;
import it.ariaspa.poas.spring.services.IUnitaOrganizzativaService;

@Controller
public class DipartimentoFunzionaleController {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private ObjectMapper objectMapper;
	@Autowired
    private IEnteService enteService;
	@Autowired
    private IUnitaOrganizzativaService unitaOrganizzativaService;
	@Autowired
    private IFunzioneService funzioneService;
	
	@ResponseBody
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_ENTI + SpringConstants.REQUEST_MAPPING_LOAD, produces=MimeTypeUtils.APPLICATION_JSON_VALUE, method=RequestMethod.GET)
	public ResponseEntity<?> loadEnti(@RequestParam(name="keyDirezione") String keyDirezione) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String keyEnte = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY);
			
			Set<EnteDto> entiDto = new LinkedHashSet<>();
			if (StringUtils.isNotEmpty(keyEnte) && StringUtils.isNotEmpty(keyDirezione)) {
				EnteDto enteDto = enteService.getEnteByKey(keyEnte);
				entiDto.addAll(enteService.getEntiAssociatiByCriteria(keyDirezione, enteDto.getFlagEnteReale()));
			}
			
			logger.info("FINE EXECUTE " + getClass().getName());
			
			return ResponseEntity.ok(objectMapper.writeValueAsString(entiDto));
		} catch (ApplicationException exception) {
			logger.warn(exception.getMessage());
			return ResponseEntity.badRequest().body(objectMapper.writeValueAsString(exception.getMessage()));
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			return ResponseEntity.badRequest().body(objectMapper.writeValueAsString(messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_ERROR_SYSTEM, null, null)));
		}
	}
	
	@ResponseBody
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_UNITA_ORGANIZZATIVE + SpringConstants.REQUEST_MAPPING_LOAD, produces=MimeTypeUtils.APPLICATION_JSON_VALUE, method=RequestMethod.GET)
	public ResponseEntity<?> loadUnitaOrganizzative() throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);

			Set<UnitaOrganizzativaDto> unitaOrganizzativeDto = new LinkedHashSet<>();
			if (StringUtils.isNotEmpty(keyPianoOrganizzativo)) {
				unitaOrganizzativeDto.addAll(unitaOrganizzativaService.getUnitaOrganizzativeByKeyPianoOrganizzativo(keyPianoOrganizzativo));
			}
			
			logger.info("FINE EXECUTE " + getClass().getName());
			
			return ResponseEntity.ok(objectMapper.writeValueAsString(unitaOrganizzativeDto));
		} catch (ApplicationException exception) {
			logger.warn(exception.getMessage());
			return ResponseEntity.badRequest().body(objectMapper.writeValueAsString(exception.getMessage()));
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			return ResponseEntity.badRequest().body(objectMapper.writeValueAsString(messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_ERROR_SYSTEM, null, null)));
		}
	}
	
	@ResponseBody
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_FUNZIONI + SpringConstants.REQUEST_MAPPING_LOAD, produces=MimeTypeUtils.APPLICATION_JSON_VALUE, method=RequestMethod.GET)
	public ResponseEntity<?> loadFunzioni() throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);

			Set<FunzioneDto> funzioniDto = new LinkedHashSet<>(); 
			if (StringUtils.isNotEmpty(keyPianoOrganizzativo)) {
				funzioniDto.addAll(funzioneService.getFunzioniByKeyPianoOrganizzativo(keyPianoOrganizzativo));
			}
			
			logger.info("FINE EXECUTE " + getClass().getName());
			
			return ResponseEntity.ok(objectMapper.writeValueAsString(funzioniDto));
		} catch (ApplicationException exception) {
			logger.warn(exception.getMessage());
			return ResponseEntity.badRequest().body(objectMapper.writeValueAsString(exception.getMessage()));
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			return ResponseEntity.badRequest().body(objectMapper.writeValueAsString(messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_ERROR_SYSTEM, null, null)));
		}
	}
}