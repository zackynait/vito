package it.ariaspa.poas.www.controllers;

import java.sql.Timestamp;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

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
import it.ariaspa.poas.spring.dto.DocumentoDto;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.FormatoDto;
import it.ariaspa.poas.spring.dto.TipologiaCaricamentoDto;
import it.ariaspa.poas.spring.dto.TipologiaDocumentoDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IDocumentoService;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.IFormatoService;
import it.ariaspa.poas.spring.services.ITipologiaCaricamentoService;
import it.ariaspa.poas.spring.services.ITipologiaDocumentoService;
import it.ariaspa.poas.www.attributes.DocumentoAttribute;
import it.ariaspa.poas.www.validators.DocumentoValidator;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_DOCUMENTI})
public class DocumentoController {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private HttpServletRequest request;
	@Autowired
    private DocumentoValidator validator;
	@Autowired
	private IFormatoService formatoService;
	@Autowired
	private IEnteService enteService;
	@Autowired
	private ITipologiaCaricamentoService tipologiaCaricamentoService;
	@Autowired
	private ITipologiaDocumentoService tipologiaDocumentoService;
	@Autowired
	private IDocumentoService documentoService;
	
	@InitBinder
	protected void initBinder(WebDataBinder binder) {
		String operation = request.getParameter(AttributeConstants.PARAMETER_OPERATION);
		if (!StringUtils.equals(operation, GenericConstants.OPERATION_DELETE)) binder.setValidator(validator);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_PAGING_LOAD, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@ModelAttribute("attribute") DocumentoAttribute attribute, ModelMap model,
			@RequestParam(name="currentPage", required=false, defaultValue="1") Long currentPage) throws Exception {
		logger.info("INIZIO EXECUTE " + getClass().getName());
		
		String descrizioneFilter = attribute.getDescrizioneFilter();
		String codiceFormatoFilter = attribute.getKeyFormatoFilter();
		
		Set<FormatoDto> formatiDto = new LinkedHashSet<>(formatoService.getFormati());
		Set<EnteDto> entiDto = new LinkedHashSet<>(enteService.getEnti());
		
		Set<DocumentoDto> documentiDto = new LinkedHashSet<>(documentoService.getDocumentiByFiltri(descrizioneFilter, codiceFormatoFilter, currentPage));
		Long totalRecords = documentoService.getDocumentiByFiltriCount(descrizioneFilter, codiceFormatoFilter);
		
		model.addAttribute("formati", formatiDto);
		model.addAttribute("enti", entiDto);
		model.addAttribute("documenti", documentiDto);
		model.addAttribute(AttributeConstants.ATTRIBUTE_CURRENT_TOTAL_RECORDS, totalRecords);
		model.addAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PAGE, currentPage);
		
		logger.info("FINE EXECUTE " + getClass().getName());
		return new ModelAndView(SpringConstants.MODEL_VIEW_DOCUMENTI, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_LOAD, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@ModelAttribute("attribute") DocumentoAttribute attribute, BindingResult bindingResult, ModelMap model,
			@RequestParam(name="operation", required=false) String operation) throws Exception {
		logger.info("INIZIO EXECUTE " + getClass().getName());
		
		Set<FormatoDto> formatiDto = new LinkedHashSet<>(formatoService.getFormati());
		Set<TipologiaCaricamentoDto> tipologieCaricamentiDto = new LinkedHashSet<>(tipologiaCaricamentoService.getTipologieCaricamenti());
		Set<TipologiaDocumentoDto> tipologieDocumentiDto = new LinkedHashSet<>(tipologiaDocumentoService.getTipologieDocumenti());
		Set<DocumentoDto> documentiDto = new LinkedHashSet<>(documentoService.getDocumenti());
		
		if (StringUtils.isNotEmpty(operation) && !StringUtils.equals(operation, GenericConstants.OPERATION_INSERT)) {
			DocumentoDto documentoDto = documentoService.getDocumentoByKey(attribute.getKey());
			if (!bindingResult.hasErrors()) BeanUtils.copyProperties(documentoDto, attribute);
		}
		
		model.addAttribute("formati", formatiDto);
		model.addAttribute("tipologieCaricamenti", tipologieCaricamentiDto);
		model.addAttribute("tipologieDocumenti", tipologieDocumentiDto);
		model.addAttribute("documenti", documentiDto);
		model.addAttribute("attribute", attribute);
		model.addAttribute("operation", operation);
		
		logger.info("FINE EXECUTE " + getClass().getName());
		return new ModelAndView(SpringConstants.MODEL_VIEW_DOCUMENTO, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_MANAGE, method={RequestMethod.POST})
	public ModelAndView manage(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@Valid @ModelAttribute("attribute") DocumentoAttribute attribute, BindingResult bindingResult, ModelMap model,
			@RequestParam(name="operation", required=false) String operation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			if (!StringUtils.equals(operation, GenericConstants.OPERATION_DELETE) && bindingResult.hasErrors()) {
				if (CollectionUtils.isNotEmpty(bindingResult.getGlobalErrors()))
					model.addAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, messageSource.getMessage(bindingResult.getGlobalError().getCode(), bindingResult.getGlobalError().getArguments(), null));
				return load(attribute, bindingResult, model, operation);
			}
	
			UtenteViewDto utenteViewDto = (UtenteViewDto) authentication.getPrincipal();
			
			DocumentoDto documentoDto = new DocumentoDto();
			BeanUtils.copyProperties(attribute, documentoDto);
			
			if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_INSERT)) {
				documentoDto.setKey(UUID.randomUUID().toString());
				documentoDto.setCodice(UUID.randomUUID().toString());
				documentoDto.setDataInserimento(new Timestamp(System.currentTimeMillis()));
				documentoDto.setUtenteInserimento(utenteViewDto.getUsername());
				documentoService.insert(documentoDto);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_INSERT_MALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DOCUMENTO)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_MODIFY)) {
				documentoDto.setDataModifica(new Timestamp(System.currentTimeMillis()));
				documentoDto.setUtenteModifica(utenteViewDto.getUsername());
				documentoService.modify(documentoDto);
	
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_MODIFY_MALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DOCUMENTO)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_DELETE)) {
				documentoService.delete(documentoDto);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_DELETE_MALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DOCUMENTO)}, null));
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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_DOCUMENTI, model);
	}
}