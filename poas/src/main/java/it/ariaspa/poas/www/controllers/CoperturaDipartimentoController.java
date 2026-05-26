package it.ariaspa.poas.www.controllers;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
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
import it.ariaspa.poas.spring.dto.CategoriaDto;
import it.ariaspa.poas.spring.dto.CoperturaDipartimentoDto;
import it.ariaspa.poas.spring.dto.CoperturaDipartimentoViewDto;
import it.ariaspa.poas.spring.dto.DirezioneDto;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.MenuDto;
import it.ariaspa.poas.spring.dto.RilevazionePianoOrganizzativoDto;
import it.ariaspa.poas.spring.dto.TipologiaCoperturaDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.ICoperturaDipartimentoService;
import it.ariaspa.poas.spring.services.ICoperturaDipartimentoViewService;
import it.ariaspa.poas.spring.services.IDirezioneService;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.IRilevazionePianoOrganizzativoService;
import it.ariaspa.poas.spring.services.ITipologiaCoperturaService;
import it.ariaspa.poas.www.validators.CoperturaDipartimentoValidator;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_COPERTURE_DIPARTIMENTI})
public class CoperturaDipartimentoController {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private CoperturaDipartimentoValidator validator;
	@Autowired
    private IDirezioneService direzioneService;
	@Autowired
	private IEnteService enteService;
	@Autowired
	private ITipologiaCoperturaService tipologiaCoperturaService;
	@Autowired
	private IRilevazionePianoOrganizzativoService rilevazionePianoOrganizzativoService;
	@Autowired
    private ICoperturaDipartimentoViewService coperturaDipartimentoViewService;
	@Autowired
	private ICoperturaDipartimentoService coperturaDipartimentoService;
	
	@InitBinder
	protected void initBinder(WebDataBinder binder) {
		binder.setValidator(validator);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_PAGING_LOAD, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@ModelAttribute("attribute") CoperturaDipartimentoDto attribute, ModelMap model,
			@RequestParam(name="currentPage", required=false, defaultValue="1") Long currentPage) throws Exception {
		try {
			String codiceFilter = attribute.getCodiceFilter();
			String descrizioneFilter = attribute.getDescrizioneFilter();
			String keyDirezioneFilter = attribute.getKeyDirezioneFilter();
			String keyTipologiaCoperturaFilter = attribute.getKeyTipologiaCoperturaFilter();
			String flagTipologiaCoperturaFilter = attribute.getFlagTipologiaCoperturaFilter();
			
			String keyEnte = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY);
			String keyRilevazionePianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY);
			
			EnteDto enteDto = enteService.getEnteByKey(keyEnte);
			RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = rilevazionePianoOrganizzativoService.getRilevazionePianoOrganizzativoByKey(keyRilevazionePianoOrganizzativo);
			
			Set<DirezioneDto> direzioniDto = new LinkedHashSet<>();
			Set<TipologiaCoperturaDto> tipologieCopertureDto = new LinkedHashSet<>();
			List<CoperturaDipartimentoViewDto> copertureDipartimentiViewDto = new ArrayList<>();
			Long totalRecords = Long.valueOf(0);
			
			if (Objects.nonNull(rilevazionePianoOrganizzativoDto) && Objects.nonNull(enteDto)) {
				direzioniDto.addAll(direzioneService.getDirezioni(enteDto.getTipologiaEnte().getKey()));
				
				CategoriaDto categoriaDto = ((MenuDto) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU)).getCategoria();
				tipologieCopertureDto.addAll(tipologiaCoperturaService.getTipologieCopertureValide(categoriaDto.getKey(), rilevazionePianoOrganizzativoDto.getRilevazione().getDataRilevazione()));
			
				copertureDipartimentiViewDto.addAll(coperturaDipartimentoViewService.getCopertureByFiltri(codiceFilter, descrizioneFilter, keyDirezioneFilter, keyTipologiaCoperturaFilter, flagTipologiaCoperturaFilter, rilevazionePianoOrganizzativoDto.getKey(), currentPage));
				totalRecords = coperturaDipartimentoViewService.getCopertureCountByFiltri(codiceFilter, descrizioneFilter, keyDirezioneFilter, keyTipologiaCoperturaFilter, flagTipologiaCoperturaFilter, rilevazionePianoOrganizzativoDto.getKey());
			}
			
			model.addAttribute("direzioni", direzioniDto);
			model.addAttribute("tipologieCoperture", tipologieCopertureDto);
			model.addAttribute("copertureDipartimenti", copertureDipartimentiViewDto);
			model.addAttribute(AttributeConstants.ATTRIBUTE_CURRENT_TOTAL_RECORDS, totalRecords);
			model.addAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PAGE, currentPage);
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
			
			return new ModelAndView(SpringConstants.MODEL_VIEW_ERROR, model);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}

		return new ModelAndView(SpringConstants.MODEL_VIEW_COPERTURE_DIPARTIMENTI, model);
	}
	
	@RequestMapping(value={SpringConstants.REQUEST_MAPPING_LOAD, SpringConstants.REQUEST_MAPPING_LOAD_ERROR}, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@ModelAttribute("attribute") CoperturaDipartimentoDto attribute, ModelMap model, 
			@RequestParam(name="operation", required=false) String operation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			Set<TipologiaCoperturaDto> tipologieCopertureDto = new LinkedHashSet<>();
			
			if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_MODIFY)) {
				CoperturaDipartimentoDto coperturaDipartimentoDto = null;
				if (StringUtils.equals(attribute.getCategoria().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_CATEGORIA_DIP_GESTIONALI)) {
					coperturaDipartimentoDto = coperturaDipartimentoService.getCoperturaDipartimentoGestionaleByKey(attribute.getKey());
				} else if (StringUtils.equals(attribute.getCategoria().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_CATEGORIA_DIP_FUNZIONALE_AZIENDALE)) {
					coperturaDipartimentoDto = coperturaDipartimentoService.getCoperturaDipartimentoFunzionaleByKey(attribute.getKey());
				}

				CategoriaDto categoriaDto = ((MenuDto) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU)).getCategoria();
				tipologieCopertureDto.addAll(tipologiaCoperturaService.getTipologieCopertureValide(categoriaDto.getKey(), coperturaDipartimentoDto.getRilevazionePianoOrganizzativo().getRilevazione().getDataRilevazione()));
				
				if (!StringUtils.contains(request.getRequestURI(), SpringConstants.REQUEST_MAPPING_LOAD_ERROR)) 
					BeanUtils.copyProperties(coperturaDipartimentoDto, attribute, "codiceFilter", "descrizioneFilter", "keyDirezioneFilter", "keyTipologiaCoperturaFilter", "flagTipologiaCoperturaFilter");
				else
					BeanUtils.copyProperties(coperturaDipartimentoDto, attribute, "codiceFilter", "descrizioneFilter", "keyDirezioneFilter", "keyTipologiaCoperturaFilter", "flagTipologiaCoperturaFilter", "tipologiaCopertura", "nominativoTitolare", "codiceFiscaleTitolare");
			}
			
			model.addAttribute("tipologieCoperture", tipologieCopertureDto);
			model.addAttribute("attribute", attribute);
			model.addAttribute("operation", operation);
			if (Objects.nonNull(request.getAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute")))
				model.addAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute", request.getAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute"));
			
			logger.info("FINE EXECUTE " + getClass().getName());
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
			
			return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_COPERTURE_DIPARTIMENTI, model); 
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_COPERTURA_DIPARTIMENTO, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_MANAGE, method={RequestMethod.POST})
	public ModelAndView manage(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@Valid @ModelAttribute("attribute") CoperturaDipartimentoDto attribute, BindingResult bindingResult, ModelMap model,
			@RequestParam(name="currentPage", required=false, defaultValue="1") Long currentPage, @RequestParam(name="operation", required=false) String operation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			if (bindingResult.hasErrors()) {
				if (CollectionUtils.isNotEmpty(bindingResult.getGlobalErrors()))
					model.addAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, messageSource.getMessage(bindingResult.getGlobalError().getCode(), bindingResult.getGlobalError().getArguments(), null));
				request.setAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute", bindingResult);
				return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_COPERTURE_DIPARTIMENTI_ERROR, model);
			}
			
			String keyRilevazionePianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY);
			RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = rilevazionePianoOrganizzativoService.getRilevazionePianoOrganizzativoByKey(keyRilevazionePianoOrganizzativo);
			
			UtenteViewDto utenteViewDto = (UtenteViewDto) authentication.getPrincipal();
			if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_MODIFY)) {
				coperturaDipartimentoService.modify(attribute);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_SAVE_COPERTURA, null, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_CONFIRM)) {
				rilevazionePianoOrganizzativoDto.setUtenteModifica(utenteViewDto.getUsername());
				rilevazionePianoOrganizzativoService.confirm(rilevazionePianoOrganizzativoDto);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_CONFIRM_COPERTURE, null, null));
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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_COPERTURE_DIPARTIMENTI, model);
	}
}