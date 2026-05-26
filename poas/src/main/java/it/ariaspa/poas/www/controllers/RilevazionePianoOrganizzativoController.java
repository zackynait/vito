package it.ariaspa.poas.www.controllers;

import java.sql.Timestamp;
import java.util.LinkedHashSet;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.core.env.Environment;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.RilevazioneDto;
import it.ariaspa.poas.spring.dto.RilevazionePianoOrganizzativoDto;
import it.ariaspa.poas.spring.dto.StatoRilevazioneDto;
import it.ariaspa.poas.spring.dto.TempoDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.IRilevazionePianoOrganizzativoService;
import it.ariaspa.poas.spring.services.IRilevazioneService;
import it.ariaspa.poas.spring.services.IStatoRilevazioneService;
import it.ariaspa.poas.spring.services.ITempoService;
import it.ariaspa.poas.www.attributes.RilevazionePianoOrganizzativoAttribute;
import it.ariaspa.poas.www.validators.RilevazionePianoOrganizzativoValidator;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_RILEVAZIONI_PIANI_ORGANIZZATIVI})
public class RilevazionePianoOrganizzativoController {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private HttpServletRequest request;
	@Autowired
    private RilevazionePianoOrganizzativoValidator validator;
	@Autowired
    private ITempoService tempoService;
	@Autowired
    private IEnteService enteService;
	@Autowired
	private IStatoRilevazioneService statoRilevazioneService;
	@Autowired
	private IRilevazioneService rilevazioneService;
	@Autowired
	private IRilevazionePianoOrganizzativoService rilevazionePianoOrganizzativoService;
	
	@InitBinder
	protected void initBinder(WebDataBinder binder) {
		String operation = request.getParameter(AttributeConstants.PARAMETER_OPERATION);
		if (!StringUtils.equals(operation, GenericConstants.OPERATION_DELETE)) binder.setValidator(validator);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_PAGING_LOAD, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@ModelAttribute("attribute") RilevazionePianoOrganizzativoAttribute attribute, ModelMap model,
			@RequestParam(name="currentPage", required=false, defaultValue="1") Long currentPage) throws Exception {
		logger.info("INIZIO EXECUTE " + getClass().getName());
		
		String keyTempoFilter = attribute.getKeyTempoFilter();
		String keyEnteFilter = attribute.getKeyEnteFilter();
		String keyRilevazioneFilter = attribute.getKeyRilevazioneFilter();
		String keyStatoRilevazioneFilter = attribute.getKeyStatoRilevazioneFilter();
		
		Set<TempoDto> tempiDto = new LinkedHashSet<>(tempoService.getTempiPianiOrganizzativi());
		Set<EnteDto> entiDto = new LinkedHashSet<>(enteService.getEnti());
		Set<RilevazioneDto> rilevazioniDto = new LinkedHashSet<>(rilevazioneService.getRilevazioni());
		Set<StatoRilevazioneDto> statoRilevazioniDto = statoRilevazioneService.getStati();
		
		Set<RilevazionePianoOrganizzativoDto> rilevazioniPianiOrganizzativi = new LinkedHashSet<>(rilevazionePianoOrganizzativoService.getRilevazioniPianiOrganizzativiByFiltri(keyTempoFilter, keyEnteFilter, keyRilevazioneFilter, keyStatoRilevazioneFilter, currentPage));
		Long totalRecords = rilevazionePianoOrganizzativoService.getRilevazioniPianiOrganizzativiByFiltriCount(keyTempoFilter, keyEnteFilter, keyRilevazioneFilter, keyStatoRilevazioneFilter);
				
		model.addAttribute("tempi", tempiDto);
		model.addAttribute("enti", entiDto);
		model.addAttribute("rilevazioni", rilevazioniDto);
		model.addAttribute("statoRilevazioni", statoRilevazioniDto);
		model.addAttribute("rilevazioniPianiOrganizzativi", rilevazioniPianiOrganizzativi);
		model.addAttribute(AttributeConstants.ATTRIBUTE_CURRENT_TOTAL_RECORDS, totalRecords);
		model.addAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PAGE, currentPage);
		
		logger.info("FINE EXECUTE " + getClass().getName());
		return new ModelAndView(SpringConstants.MODEL_VIEW_RILEVAZIONI_PIANI_ORGANIZZATIVI, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_LOAD, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@ModelAttribute("attribute") RilevazionePianoOrganizzativoAttribute attribute, BindingResult bindingResult, ModelMap model,
			@RequestParam(name="operation", required=false) String operation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			Set<StatoRilevazioneDto> statoRilevazioniDto = new LinkedHashSet<>(statoRilevazioneService.getStati());
			
			if (StringUtils.isNotEmpty(operation) && !StringUtils.equals(operation, GenericConstants.OPERATION_INSERT)) {
				RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = rilevazionePianoOrganizzativoService.getRilevazionePianoOrganizzativoByKey(attribute.getKey());
				if (!bindingResult.hasErrors()) BeanUtils.copyProperties(rilevazionePianoOrganizzativoDto, attribute);
				else BeanUtils.copyProperties(rilevazionePianoOrganizzativoDto, attribute, "dataScadenza");
			}

			model.addAttribute("statoRilevazioni", statoRilevazioniDto);
			model.addAttribute("attribute", attribute);
			model.addAttribute("operation", operation);
			
			logger.info("FINE EXECUTE " + getClass().getName());
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
			
			return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_RILEVAZIONI_PIANI_ORGANIZZATIVI, model); 
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_RILEVAZIONE_PIANO_ORGANIZZATIVO, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_MANAGE, method={RequestMethod.POST})
	public ModelAndView manage(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@Valid @ModelAttribute("attribute") RilevazionePianoOrganizzativoAttribute attribute, BindingResult bindingResult, ModelMap model,
			@RequestParam(name="operation", required=false) String operation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			if (!StringUtils.equals(operation, GenericConstants.OPERATION_DELETE) && bindingResult.hasErrors()) {
				if (CollectionUtils.isNotEmpty(bindingResult.getGlobalErrors()))
					model.addAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, messageSource.getMessage(bindingResult.getGlobalError().getCode(), bindingResult.getGlobalError().getArguments(), null));
				return load(attribute, bindingResult, model, operation);
			}
	
			UtenteViewDto utenteViewDto = (UtenteViewDto) authentication.getPrincipal();
			
			RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = new RilevazionePianoOrganizzativoDto();
			BeanUtils.copyProperties(attribute, rilevazionePianoOrganizzativoDto);

			if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_MODIFY)) {
				rilevazionePianoOrganizzativoDto.setDataModifica(new Timestamp(System.currentTimeMillis()));
				rilevazionePianoOrganizzativoDto.setUtenteModifica(utenteViewDto.getUsername());
				rilevazionePianoOrganizzativoService.modify(rilevazionePianoOrganizzativoDto);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_MODIFY_MALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_RILEVAZIONE)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			}
			
			logger.info("FINE EXECUTE " + getClass().getName());
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_RILEVAZIONI_PIANI_ORGANIZZATIVI, model);
	}
}