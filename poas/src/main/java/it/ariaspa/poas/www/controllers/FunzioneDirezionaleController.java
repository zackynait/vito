package it.ariaspa.poas.www.controllers;

import java.sql.Timestamp;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.commons.collections4.CollectionUtils;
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
import it.ariaspa.poas.spring.dto.AzioneDto;
import it.ariaspa.poas.spring.dto.CategoriaDto;
import it.ariaspa.poas.spring.dto.ConfigDto;
import it.ariaspa.poas.spring.dto.DirezioneDto;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.FunzioneDto;
import it.ariaspa.poas.spring.dto.FunzioneSourceDto;
import it.ariaspa.poas.spring.dto.MenuDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDto;
import it.ariaspa.poas.spring.dto.StaffSourceDto;
import it.ariaspa.poas.spring.dto.UnitaOrganizzativaDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IAzioneService;
import it.ariaspa.poas.spring.services.IConfigService;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.IFunzioneService;
import it.ariaspa.poas.spring.services.IFunzioneSourceService;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoService;
import it.ariaspa.poas.spring.services.IStaffSourceService;
import it.ariaspa.poas.spring.services.IUnitaOrganizzativaService;
import it.ariaspa.poas.www.validators.FunzioneDirezionaleValidator;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_FUNZIONI_DIREZIONALI})
public class FunzioneDirezionaleController {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private FunzioneDirezionaleValidator validator;
	@Autowired
    private IConfigService configService;
	@Autowired
	private IEnteService enteService;
	@Autowired
	private IPianoOrganizzativoService pianoOrganizzativoService;
	@Autowired
    private IAzioneService azioneService;
	@Autowired
    private IFunzioneService funzioneService;
	@Autowired
    private IStaffSourceService staffSourceService;
	@Autowired
    private IFunzioneSourceService funzioneSourceService;
	@Autowired
    private IUnitaOrganizzativaService unitaOrganizzativaService;
	
	@InitBinder
	protected void initBinder(WebDataBinder binder) {
		String operation = request.getParameter(AttributeConstants.PARAMETER_OPERATION);
		if (!Arrays.asList(GenericConstants.OPERATION_DELETE, GenericConstants.OPERATION_UNDO).contains(operation)) 
			binder.setValidator(validator);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_PAGING_LOAD, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@ModelAttribute("attribute") FunzioneDto attribute, ModelMap model,
			@RequestParam(name="currentPage", required=false, defaultValue="1") Long currentPage) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String codiceStaffSourceFilter = attribute.getCodiceStaffSourceFilter();
			String codiceFilter = attribute.getCodiceFilter();
			String descrizioneFilter = attribute.getDescrizioneFilter();
			String keyAzioneFilter = attribute.getKeyAzioneFilter();
			String dataModificaDaFilter = attribute.getDataModificaDaFilter();
			String dataModificaAFilter = attribute.getDataModificaAFilter();
			
			String keyEnte = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY);
			String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
			
			Set<DirezioneDto> direzioniDto = new LinkedHashSet<>();
			Set<AzioneDto> azioniDto = new LinkedHashSet<>();
			Set<FunzioneDto> funzioniDto = new LinkedHashSet<>();
			Long totalRecords = Long.valueOf(0);
			
			if (StringUtils.isNotEmpty(keyEnte) && StringUtils.isNotEmpty(keyPianoOrganizzativo)) {
				CategoriaDto categoriaDto = ((MenuDto) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU)).getCategoria();
				EnteDto enteDto = enteService.getEnteByKey(keyEnte);
				
				azioniDto.addAll(azioneService.getAzioni(enteDto.getTipologiaEnte().getKey(), categoriaDto.getKey()));
 				funzioniDto.addAll(funzioneService.getFunzioniByFiltri(codiceStaffSourceFilter, codiceFilter, descrizioneFilter, keyAzioneFilter, dataModificaDaFilter, dataModificaAFilter, categoriaDto.getKey(), keyPianoOrganizzativo, currentPage));

 				totalRecords = funzioneService.getFunzioniCountByFiltri(codiceStaffSourceFilter, codiceFilter, descrizioneFilter, keyAzioneFilter, dataModificaDaFilter, dataModificaAFilter, categoriaDto.getKey(), keyPianoOrganizzativo);
 			}
			
			model.addAttribute("direzioni", direzioniDto);
			model.addAttribute("azioni", azioniDto);
			model.addAttribute("funzioni", funzioniDto);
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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_FUNZIONI_DIREZIONALI, model);
	}
	
	@RequestMapping(value={SpringConstants.REQUEST_MAPPING_LOAD, SpringConstants.REQUEST_MAPPING_LOAD_ERROR}, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@ModelAttribute("attribute") FunzioneDto attribute, ModelMap model,
			@RequestParam(name="operation", required=false) String operation, 
			@RequestParam(name="suboperation", required=false) String suboperation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
		
			CategoriaDto categoriaDto = ((MenuDto) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU)).getCategoria();
			String keyEnte = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY);
			String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);

			EnteDto enteDto = enteService.getEnteByKey(keyEnte);
			PianoOrganizzativoDto pianoOrganizzativoDto = pianoOrganizzativoService.getPianoOrganizzativoByKey(keyPianoOrganizzativo);
			
			Set<StaffSourceDto> staffsDto = new LinkedHashSet<>();
			Set<FunzioneSourceDto> funzioniDto = new LinkedHashSet<>();
			Set<UnitaOrganizzativaDto> unitaOrganizzativeDto = new LinkedHashSet<>();
			Set<AzioneDto> azioniDto = new LinkedHashSet<>();
			
			if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_MODIFY)) {
				FunzioneDto funzioneDto = funzioneService.getFunzioneByKey(attribute.getKey());
				if (!StringUtils.equals(suboperation, GenericConstants.OPERATION_RELOAD) && !StringUtils.contains(request.getRequestURI(), SpringConstants.REQUEST_MAPPING_LOAD_ERROR)) 
					BeanUtils.copyProperties(funzioneDto, attribute, "codiceFilter", "descrizioneFilter", "keyAzioneFilter", "dataModificaDaFilter", "dataModificaAFilter");
				
				staffsDto.addAll(staffSourceService.getStaffs(enteDto.getTipologiaEnte().getCodice(), categoriaDto.getCodice(), funzioneDto.getDataInserimento()));
				
				if (Objects.nonNull(attribute.getStaffSource()) && StringUtils.isNotEmpty(attribute.getStaffSource().getCodice()))
					funzioniDto.addAll(funzioneSourceService.getFunzioni(keyPianoOrganizzativo, categoriaDto.getCodice(), enteDto.getTipologiaEnte().getCodice(), attribute.getStaffSource().getCodice(), funzioneDto.getDataInserimento()));
				
				azioniDto.addAll(azioneService.getAzioni(enteDto.getTipologiaEnte().getKey(), categoriaDto.getKey(), attribute.getAzione().getKey()));
			} else {
				ConfigDto azioneConfigDto = configService.getConfigByCodice(ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE);

				AzioneDto azioneDto = new AzioneDto();
				azioneDto.setKey(azioneConfigDto.getCodiceRiferimento());
				azioneDto.setConfig(azioneConfigDto);
				attribute.setAzione(azioneDto);
				
				staffsDto.addAll(staffSourceService.getStaffs(enteDto.getTipologiaEnte().getCodice(), categoriaDto.getCodice(), new Timestamp(System.currentTimeMillis())));
				
				if (Objects.nonNull(attribute.getStaffSource()) && StringUtils.isNotEmpty(attribute.getStaffSource().getCodice()))
					funzioniDto.addAll(funzioneSourceService.getFunzioni(keyPianoOrganizzativo, categoriaDto.getCodice(), enteDto.getTipologiaEnte().getCodice(), attribute.getStaffSource().getCodice(), new Timestamp(System.currentTimeMillis())));					

				azioniDto.addAll(azioneService.getAzioni(enteDto.getTipologiaEnte().getKey(), categoriaDto.getKey(), azioneConfigDto.getCodiceRiferimento()));
				
				if (Objects.nonNull(attribute.getFunzioneSource()) && StringUtils.isNotEmpty(attribute.getFunzioneSource().getCodice()))
					attribute.setProgressivo(funzioneService.generateProgressivo(keyPianoOrganizzativo, attribute.getFunzioneSource().getCodice()));
				else attribute.setProgressivo(StringUtils.EMPTY);
				
				attribute.setPianoOrganizzativo(pianoOrganizzativoDto);
			}
			
			if (Objects.nonNull(attribute.getStaffSource()) && StringUtils.isNotEmpty(attribute.getStaffSource().getCodice()))
				unitaOrganizzativeDto.addAll(unitaOrganizzativaService.getUnitaOrganizzativeAfferenti(keyPianoOrganizzativo, attribute.getStaffSource().getCodice()));
			
			model.addAttribute("staffs", staffsDto);
			model.addAttribute("funzioni", funzioniDto);
			model.addAttribute("unitaOrganizzative", unitaOrganizzativeDto);
			model.addAttribute("azioni", azioniDto);
			model.addAttribute("attribute", attribute);
			model.addAttribute("operation", operation);
			if (Objects.nonNull(request.getAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute")))
				model.addAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute", request.getAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute"));
			
			logger.info("FINE EXECUTE " + getClass().getName());
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
			
			return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_FUNZIONI_DIREZIONALI, model); 
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_FUNZIONE_DIREZIONALE, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_MANAGE, method={RequestMethod.POST})
	public ModelAndView manage(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@Valid @ModelAttribute("attribute") FunzioneDto attribute, BindingResult bindingResult, ModelMap model,
			@RequestParam(name="operation", required=false) String operation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
	
			if (!Arrays.asList(GenericConstants.OPERATION_DELETE, GenericConstants.OPERATION_UNDO).contains(operation) && bindingResult.hasErrors()) {
				if (CollectionUtils.isNotEmpty(bindingResult.getGlobalErrors()))
					model.addAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, messageSource.getMessage(bindingResult.getGlobalError().getCode(), bindingResult.getGlobalError().getArguments(), null));
				request.setAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute", bindingResult);
				return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_FUNZIONI_DIREZIONALI_ERROR, model);
			}

			UtenteViewDto utenteViewDto = (UtenteViewDto) authentication.getPrincipal();
			
			if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_INSERT)) {
				String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
				PianoOrganizzativoDto pianoOrganizzativoDto = pianoOrganizzativoService.getPianoOrganizzativoByKey(keyPianoOrganizzativo);
				CategoriaDto categoriaDto = ((MenuDto) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU)).getCategoria();
				
				attribute.setKey(UUID.randomUUID().toString());
				attribute.setPianoOrganizzativo(pianoOrganizzativoDto);
				attribute.setCodice(StringUtils.join(attribute.getFunzioneSource().getCodice(), StringUtils.leftPad(attribute.getProgressivo(), 2, Integer.toString(0))));
				attribute.setDescrizione(StringUtils.upperCase(attribute.getDescrizione()));
				attribute.setCategoria(categoriaDto);
				attribute.setDataInserimento(new Timestamp(System.currentTimeMillis()));
				attribute.setUtenteInserimento(utenteViewDto.getUsername());
				funzioneService.insert(attribute);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_INSERT_MALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_FUNZIONE)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_MODIFY)) {
				String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
				PianoOrganizzativoDto pianoOrganizzativoDto = pianoOrganizzativoService.getPianoOrganizzativoByKey(keyPianoOrganizzativo);
				CategoriaDto categoriaDto = ((MenuDto) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU)).getCategoria();
				
				attribute.setPianoOrganizzativo(pianoOrganizzativoDto);
				attribute.setCodice(StringUtils.join(attribute.getFunzioneSource().getCodice(), StringUtils.leftPad(attribute.getProgressivo(), 2, Integer.toString(0))));
				attribute.setDescrizione(StringUtils.upperCase(attribute.getDescrizione()));
				attribute.setCategoria(categoriaDto);
				attribute.setDataModifica(new Timestamp(System.currentTimeMillis()));
				attribute.setUtenteModifica(utenteViewDto.getUsername());
				funzioneService.modify(attribute);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_MODIFY_FEMALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_FUNZIONE)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_DELETE)) {
				funzioneService.delete(attribute);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_DELETE_FEMALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_FUNZIONE)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_UNDO)) {
				funzioneService.undo(attribute);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_UNDO_FEMALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_FUNZIONE)}, null));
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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_FUNZIONI_DIREZIONALI, model);
	}
}