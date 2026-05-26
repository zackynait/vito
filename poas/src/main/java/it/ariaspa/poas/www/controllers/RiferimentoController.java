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
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.spring.dto.ConfigDto;
import it.ariaspa.poas.spring.dto.ContattoDto;
import it.ariaspa.poas.spring.dto.TipologiaContattoDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IConfigService;
import it.ariaspa.poas.spring.services.IContattoService;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.ITipologiaContattoService;
import it.ariaspa.poas.www.attributes.RiferimentoAttribute;
import it.ariaspa.poas.www.validators.RiferimentoValidator;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI, SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI})
public class RiferimentoController {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
	private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private HttpServletRequest request;
	@Autowired
    private RiferimentoValidator validator;
	@Autowired
	private IConfigService configService;
	@Autowired
	private IEnteService enteService;
	@Autowired
	private ITipologiaContattoService tipologiaContattoService;
	@Autowired
	private IContattoService contattoService;
	
	@InitBinder
	protected void initBinder(WebDataBinder binder) {
		String operation = request.getParameter(AttributeConstants.PARAMETER_OPERATION);
		if (!StringUtils.equals(operation, GenericConstants.OPERATION_DELETE)) binder.setValidator(validator);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_PAGING_LOAD, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@ModelAttribute("attribute") RiferimentoAttribute attribute, ModelMap model,
			@RequestParam(name="currentPage", required=false, defaultValue="1") Long currentPage) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String nomeFilter = attribute.getNomeFilter();
			String cognomeFilter = attribute.getCognomeFilter();

			String url = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_URL);
			String keyEnte = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY);
			String codiceTipologiaRuoloTrascodificato = (String) request.getAttribute(AttributeConstants.ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC);
			
			String codiceTipologiaContatto = StringUtils.EMPTY;
			if (StringUtils.contains(url, SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI)) {
				codiceTipologiaContatto = ((ConfigDto) configService.getConfigByCodice(ConfigConstants.CONFIG_CODICE_TIPO_CONTATTO_PIANO_ORGANIZZATIVO)).getCodiceRiferimento();
			} else if (StringUtils.contains(url, SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI)) {
				codiceTipologiaContatto = ((ConfigDto) configService.getConfigByCodice(ConfigConstants.CONFIG_CODICE_TIPO_CONTATTO_MONITORAGGIO_COPERTURA)).getCodiceRiferimento();
			}
			
			Set<ContattoDto> contattiDto = new LinkedHashSet<>();
			Long totalRecords = Long.valueOf(0);
			
			if (StringUtils.isNotEmpty(codiceTipologiaRuoloTrascodificato) && ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI.contains(codiceTipologiaRuoloTrascodificato) && StringUtils.isNotEmpty(keyEnte)) {
				contattiDto.addAll(contattoService.getContattiByFiltri(keyEnte, nomeFilter, cognomeFilter, codiceTipologiaContatto, currentPage));
				totalRecords = contattoService.getContattiByFiltriCount(keyEnte, nomeFilter, cognomeFilter, codiceTipologiaContatto);
			} else if (StringUtils.isNotEmpty(codiceTipologiaRuoloTrascodificato) && ConfigConstants.CONFIG_RUOLI_UTENTI.contains(codiceTipologiaRuoloTrascodificato) && StringUtils.isNotEmpty(keyEnte)) {
				contattiDto.addAll(contattoService.getContattiByFiltri(keyEnte, nomeFilter, cognomeFilter, codiceTipologiaContatto, currentPage));
				totalRecords = contattoService.getContattiByFiltriCount(keyEnte, nomeFilter, cognomeFilter, codiceTipologiaContatto);
			}
			
			model.addAttribute("contatti", contattiDto);
			model.addAttribute(AttributeConstants.ATTRIBUTE_CURRENT_TOTAL_RECORDS, totalRecords);
			model.addAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PAGE, currentPage);
			
			logger.info("FINE EXECUTE " + getClass().getName());
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
			
			return new ModelAndView(SpringConstants.MODEL_VIEW_ERROR, model); 
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_RIFERIMENTI, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_LOAD, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@ModelAttribute("attribute") RiferimentoAttribute attribute, BindingResult bindingResult, ModelMap model,
			@RequestParam(name="operation", required=false) String operation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			ContattoDto contattoDto = new ContattoDto();
			if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_MODIFY)) {
				contattoDto = contattoService.getContattoByKey(attribute.getKey());
				BeanUtils.copyProperties(contattoDto, attribute);
			}
			
			model.addAttribute("attribute", attribute);
			model.addAttribute("operation", operation);
			
			logger.info("FINE EXECUTE " + getClass().getName());
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
			
			return new ModelAndView(SpringConstants.MODEL_VIEW_RIFERIMENTI, model); 
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_RIFERIMENTO, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_MANAGE, method={RequestMethod.POST})
	public ModelAndView manage(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@Valid @ModelAttribute("attribute") RiferimentoAttribute attribute, BindingResult bindingResult, ModelMap model,
			@RequestParam(name="operation", required=false) String operation) throws Exception {
		String url = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_URL);
		
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			if (!StringUtils.equals(operation, GenericConstants.OPERATION_DELETE) && bindingResult.hasErrors()) {
				if (CollectionUtils.isNotEmpty(bindingResult.getGlobalErrors()))
					model.addAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, messageSource.getMessage(bindingResult.getGlobalError().getCode(), bindingResult.getGlobalError().getArguments(), null));
				return load(attribute, bindingResult, model, operation);
			}
			
			ContattoDto contattoDto = new ContattoDto();
			BeanUtils.copyProperties(attribute, contattoDto);
			
			UtenteViewDto utenteViewDto = (UtenteViewDto) authentication.getPrincipal();
			if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_INSERT)) {
				String keyEnte = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY);
				
				contattoDto.setKey(UUID.randomUUID().toString());
				contattoDto.setEnte(enteService.getEnteByKey(keyEnte));
				
				if (StringUtils.contains(url, SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI)) {
					ConfigDto configDto = configService.getConfigByCodice(ConfigConstants.CONFIG_CODICE_TIPO_CONTATTO_PIANO_ORGANIZZATIVO);
					TipologiaContattoDto tipologiaContattoDto = tipologiaContattoService.getTipologiaContattoByKey(configDto.getCodiceRiferimento());
					
					contattoDto.setTipologiaContatto(tipologiaContattoDto);
				} else if (StringUtils.contains(url, SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI)) {
					ConfigDto configDto = configService.getConfigByCodice(ConfigConstants.CONFIG_CODICE_TIPO_CONTATTO_MONITORAGGIO_COPERTURA);
					TipologiaContattoDto tipologiaContattoDto = tipologiaContattoService.getTipologiaContattoByKey(configDto.getCodiceRiferimento());
					
					contattoDto.setTipologiaContatto(tipologiaContattoDto);
				}
				
				contattoDto.setDataInserimento(new Timestamp(System.currentTimeMillis()));
				contattoDto.setUtenteInserimento(utenteViewDto.getUsername());
				contattoService.insert(contattoDto);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_INSERT_MALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_CONTATTO)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_MODIFY)) {
				String keyEnte = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY);
				
				contattoDto.setEnte(enteService.getEnteByKey(keyEnte));
				contattoDto.setDataModifica(new Timestamp(System.currentTimeMillis()));
				contattoDto.setUtenteModifica(utenteViewDto.getUsername());
				contattoService.modify(contattoDto);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_MODIFY_MALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_CONTATTO)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_DELETE)) {
				contattoService.delete(contattoDto);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_DELETE_MALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_CONTATTO)}, null));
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
		
		if (StringUtils.contains(url, SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI)) 
			return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_PIANI_ORGANIZZATIVI_RIFERIMENTI, model);
		else if (StringUtils.contains(url, SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI))
			return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_COPERTURE_RIFERIMENTI, model);
		else 
			return new ModelAndView(SpringConstants.MODEL_VIEW_ERROR);
	}
}