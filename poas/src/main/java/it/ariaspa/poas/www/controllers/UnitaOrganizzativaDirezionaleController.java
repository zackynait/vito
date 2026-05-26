package it.ariaspa.poas.www.controllers;

import java.sql.Timestamp;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Optional;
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
import org.springframework.security.core.context.SecurityContextHolder;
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
import it.ariaspa.poas.spring.dto.AreaDto;
import it.ariaspa.poas.spring.dto.AzioneDto;
import it.ariaspa.poas.spring.dto.CategoriaDto;
import it.ariaspa.poas.spring.dto.ComuneDto;
import it.ariaspa.poas.spring.dto.ConfigDto;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.FunzioneSourceDto;
import it.ariaspa.poas.spring.dto.IncaricoDto;
import it.ariaspa.poas.spring.dto.MenuDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDto;
import it.ariaspa.poas.spring.dto.PresidioSourceDto;
import it.ariaspa.poas.spring.dto.ProvinciaDto;
import it.ariaspa.poas.spring.dto.StaffSourceDto;
import it.ariaspa.poas.spring.dto.TipologiaStrutturaDto;
import it.ariaspa.poas.spring.dto.UnitaOrganizzativaDto;
import it.ariaspa.poas.spring.dto.UnitaOrganizzativaSourceDto;
import it.ariaspa.poas.spring.dto.UnitaOrganizzativaViewDto;
import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IAzioneService;
import it.ariaspa.poas.spring.services.IComuneService;
import it.ariaspa.poas.spring.services.IConfigService;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.IFunzioneSourceService;
import it.ariaspa.poas.spring.services.IIncaricoService;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoService;
import it.ariaspa.poas.spring.services.IPresidioSourceService;
import it.ariaspa.poas.spring.services.IProvinciaService;
import it.ariaspa.poas.spring.services.IStaffSourceService;
import it.ariaspa.poas.spring.services.ITipologiaStrutturaService;
import it.ariaspa.poas.spring.services.IUnitaOrganizzativaService;
import it.ariaspa.poas.spring.services.IUnitaOrganizzativaSourceService;
import it.ariaspa.poas.spring.services.IUnitaOrganizzativaViewService;
import it.ariaspa.poas.www.validators.UnitaOrganizzativaDirezionaleValidator;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_STRUTTURE_DIREZIONALI})
public class UnitaOrganizzativaDirezionaleController {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private UnitaOrganizzativaDirezionaleValidator validator;
	@Autowired
    private IConfigService configService;
	@Autowired
	private IEnteService enteService;
	@Autowired
	private IPianoOrganizzativoService pianoOrganizzativoService;
	@Autowired
    private ITipologiaStrutturaService tipologiaStrutturaService;
	@Autowired
    private IAzioneService azioneService;
	@Autowired
    private IUnitaOrganizzativaViewService unitaOrganizzativaViewService;
	@Autowired
    private IStaffSourceService staffSourceService;
	@Autowired
    private IPresidioSourceService presidioSourceService;
	@Autowired
    private IUnitaOrganizzativaSourceService unitaOrganizzativaSourceService;
	@Autowired
    private IProvinciaService provinciaService;
	@Autowired
    private IComuneService comuneService;
	@Autowired
    private IIncaricoService incaricoService;
	@Autowired
    private IFunzioneSourceService funzioneSourceService;
	@Autowired
    private IUnitaOrganizzativaService unitaOrganizzativaService;
	
	@InitBinder
	protected void initBinder(WebDataBinder binder) {
		String operation = request.getParameter(AttributeConstants.PARAMETER_OPERATION);
		if (!Arrays.asList(GenericConstants.OPERATION_DELETE, GenericConstants.OPERATION_UNDO, GenericConstants.OPERATION_COPY).contains(operation)) 
			binder.setValidator(validator);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_PAGING_LOAD, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@ModelAttribute("attribute") UnitaOrganizzativaDto attribute, ModelMap model,
			@RequestParam(name="currentPage", required=false, defaultValue="1") Long currentPage) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
		
			String codiceDipartimentoGestionaleFilter = attribute.getCodiceDipartimentoGestionaleFilter();
			String codiceFilter = attribute.getCodiceFilter();
			String descrizioneFilter = attribute.getDescrizioneFilter();
			String keyTipologiaStrutturaFilter = attribute.getKeyTipologiaStrutturaFilter();
			String keyAzioneFilter = attribute.getKeyAzioneFilter();
			String dataModificaDaFilter = attribute.getDataModificaDaFilter();
			String dataModificaAFilter = attribute.getDataModificaAFilter();

			String keyEnte = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY);
			String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
			
			String codiceTipologiaRuoloTrascodificato = (String) request.getAttribute(AttributeConstants.ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC);
			
			Set<TipologiaStrutturaDto> tipologieStruttureDto = new LinkedHashSet<>();
			Set<AzioneDto> azioniDto = new LinkedHashSet<>();
			Set<UnitaOrganizzativaViewDto> unitaOrganizzativeViewDto = new LinkedHashSet<>();
			Long totalRecords = Long.valueOf(0);
			
			if (StringUtils.isNotEmpty(keyEnte) && StringUtils.isNotEmpty(keyPianoOrganizzativo)) {
				CategoriaDto categoriaDto = ((MenuDto) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU)).getCategoria();
				EnteDto enteDto = enteService.getEnteByKey(keyEnte);
				
 				tipologieStruttureDto.addAll(tipologiaStrutturaService.getTipologieStrutture());
				PianoOrganizzativoDto pianoOrganizzativoDto = pianoOrganizzativoService.getPianoOrganizzativoByKey(keyPianoOrganizzativo);
				// Per POAS semplificati, rimuovi le strutture SC e ART
				if (pianoOrganizzativoDto != null && "Y".equals(pianoOrganizzativoDto.getIsSimplified())) {
					tipologieStruttureDto.removeIf(t -> t.getCodice() != null && (t.getCodice().startsWith("SC") || t.getCodice().startsWith("ART")));
				}
				
 				azioniDto.addAll(azioneService.getAzioni(enteDto.getTipologiaEnte().getKey(), categoriaDto.getKey()));
 				unitaOrganizzativeViewDto.addAll(unitaOrganizzativaViewService.getUnitaOrganizzativeByFiltri(codiceDipartimentoGestionaleFilter, codiceFilter, descrizioneFilter, keyTipologiaStrutturaFilter, keyAzioneFilter, dataModificaDaFilter, dataModificaAFilter, categoriaDto.getKey(), keyPianoOrganizzativo, currentPage));

 				totalRecords = unitaOrganizzativaViewService.getUnitaOrganizzativeCountByFiltri(codiceDipartimentoGestionaleFilter, codiceFilter, descrizioneFilter, keyTipologiaStrutturaFilter, keyAzioneFilter, dataModificaDaFilter, dataModificaAFilter, categoriaDto.getKey(), keyPianoOrganizzativo);
 			}

			model.addAttribute("tipologieStrutture", tipologieStruttureDto);
			model.addAttribute("azioni", azioniDto);
			model.addAttribute("unitaOrganizzative", unitaOrganizzativeViewDto);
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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_STRUTTURE_DIREZIONALI, model);
	}
	
	@RequestMapping(value={SpringConstants.REQUEST_MAPPING_LOAD, SpringConstants.REQUEST_MAPPING_LOAD_ERROR}, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@ModelAttribute("attribute") UnitaOrganizzativaDto attribute, ModelMap model, 
			@RequestParam(name="operation", required=false) String operation, @RequestParam(name="suboperation", required=false) String suboperation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String keyEnte = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY);
			String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
			
			EnteDto enteDto = enteService.getEnteByKey(keyEnte);
			PianoOrganizzativoDto pianoOrganizzativoDto = pianoOrganizzativoService.getPianoOrganizzativoByKey(keyPianoOrganizzativo);
			
			String codiceTipologiaRuoloTrascodificato = (String) request.getAttribute(AttributeConstants.ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC);
			CategoriaDto categoriaDto = ((MenuDto) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU)).getCategoria();
			
			Set<StaffSourceDto> staffsDto = new LinkedHashSet<>();
			Set<PresidioSourceDto> presidiDto = new LinkedHashSet<>();
			Set<UnitaOrganizzativaSourceDto> struttureDto = new LinkedHashSet<>();
			Set<TipologiaStrutturaDto> tipologieStruttureDto = new LinkedHashSet<>();
			Set<AreaDto> areeDto = new LinkedHashSet<>();
			Set<IncaricoDto> incarichiDto = new LinkedHashSet<>();
			Set<FunzioneSourceDto> funzioniDto = new LinkedHashSet<>();
			Set<AzioneDto> azioniDto = new LinkedHashSet<>();
			Set<UnitaOrganizzativaDto> unitaOrganizzativeAfferentiDto = new LinkedHashSet<>();
			Set<ProvinciaDto> provinceDto = new LinkedHashSet<>(provinciaService.getProvince());
			Set<ComuneDto> comuniDto = new LinkedHashSet<>();
			
			if (StringUtils.isNotEmpty(codiceTipologiaRuoloTrascodificato) && ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI.contains(codiceTipologiaRuoloTrascodificato))
				areeDto.addAll(pianoOrganizzativoDto.getEnte().getTipologiaEnte().getAree());
			else if (StringUtils.isNotEmpty(codiceTipologiaRuoloTrascodificato) && ConfigConstants.CONFIG_RUOLI_UTENTI.contains(codiceTipologiaRuoloTrascodificato)) {
				Optional<UtenteRuoloViewDto> utenteRuoloViewAttivoDto = ((UtenteViewDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUtenteRuoli().stream().filter(utenteRuoloViewDto -> utenteRuoloViewDto.getFlagAttivo().compareTo(Boolean.TRUE) == 0).findAny();
				areeDto.addAll(utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo().getTipologiaEnte().getAree());
			}
			
			if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_MODIFY)) {
				UnitaOrganizzativaDto unitaOrganizzativaDto = unitaOrganizzativaService.getUnitaOrganizzativaByKey(attribute.getKey());
				if (!StringUtils.equals(suboperation, GenericConstants.OPERATION_RELOAD) && !StringUtils.contains(request.getRequestURI(), SpringConstants.REQUEST_MAPPING_LOAD_ERROR)) 
					BeanUtils.copyProperties(unitaOrganizzativaDto, attribute, "codiceDipartimentoGestionaleFilter", "codiceFilter", "descrizioneFilter", "keyTipologiaStrutturaFilter", "keyAzioneFilter", "dataModificaDaFilter", "dataModificaAFilter");

				staffsDto.addAll(staffSourceService.getStaffs(enteDto.getTipologiaEnte().getCodice(), categoriaDto.getCodice(), unitaOrganizzativaDto.getDataInserimento()));
				presidiDto.addAll(presidioSourceService.getPresidi(enteDto.getCodice(), unitaOrganizzativaDto.getDataInserimento()));
				struttureDto.addAll(unitaOrganizzativaSourceService.getUnitaOrganizzative(enteDto.getTipologiaEnte().getCodice(), categoriaDto.getCodice(), unitaOrganizzativaDto.getDataInserimento()));
				
				if (Objects.nonNull(attribute.getUnitaOrganizzativaSource()) && StringUtils.isNotEmpty(attribute.getUnitaOrganizzativaSource().getCodice())) {
					UnitaOrganizzativaSourceDto unitaOrganizzativaSourceDto = unitaOrganizzativaSourceService.getUnitaOrganizzativaByNaturalId(attribute.getUnitaOrganizzativaSource().getCodice(), enteDto.getTipologiaEnte().getCodice(), unitaOrganizzativaDto.getDataInserimento());
					attribute.setUnitaOrganizzativaSource(unitaOrganizzativaSourceDto);
					
					tipologieStruttureDto.addAll(tipologiaStrutturaService.getTipologieStruttureByCriteria(categoriaDto.getKey(), enteDto.getTipologiaEnte().getKey(), unitaOrganizzativaSourceDto.getFlagDistrettoAfferenza()));
				}
				
				incarichiDto.addAll(incaricoService.getIncarichi(attribute.getAzione().getKey()));
				funzioniDto.addAll(funzioneSourceService.getFunzioni(categoriaDto.getCodice(), enteDto.getTipologiaEnte().getCodice(), unitaOrganizzativaDto.getDataInserimento()));
				azioniDto.addAll(azioneService.getAzioni(enteDto.getTipologiaEnte().getKey(), categoriaDto.getKey(), attribute.getAzione().getKey()));
				
				if (Objects.nonNull(attribute.getDipartimentoGestionale()) && StringUtils.isNotEmpty(attribute.getDipartimentoGestionale().getCodice()) && Objects.nonNull(attribute.getPresidioSource()) && StringUtils.isNotEmpty(attribute.getPresidioSource().getCodice()) && StringUtils.isNotEmpty(attribute.getTipologiaStruttura().getKey())) {
					ConfigDto configTipologiaStrutturaDto = configService.getConfigByCodiceRiferimento(attribute.getTipologiaStruttura().getKey());
					unitaOrganizzativeAfferentiDto.addAll(unitaOrganizzativaService.getUnitaOrganizzativeAfferenti(keyPianoOrganizzativo, attribute.getDipartimentoGestionale().getCodice(), configTipologiaStrutturaDto.getCodice(), unitaOrganizzativaDto.getDataInserimento()));
				}
			} else {
				staffsDto.addAll(staffSourceService.getStaffs(enteDto.getTipologiaEnte().getCodice(), categoriaDto.getCodice(), new Timestamp(System.currentTimeMillis())));
				presidiDto.addAll(presidioSourceService.getPresidi(enteDto.getCodice(), new Timestamp(System.currentTimeMillis())));
				struttureDto.addAll(unitaOrganizzativaSourceService.getUnitaOrganizzative(enteDto.getTipologiaEnte().getCodice(), categoriaDto.getCodice(), new Timestamp(System.currentTimeMillis())));
				
				if (Objects.nonNull(attribute.getUnitaOrganizzativaSource()) && StringUtils.isNotEmpty(attribute.getUnitaOrganizzativaSource().getCodice())) {
					UnitaOrganizzativaSourceDto unitaOrganizzativaSourceDto = unitaOrganizzativaSourceService.getUnitaOrganizzativaByNaturalId(attribute.getUnitaOrganizzativaSource().getCodice(), enteDto.getTipologiaEnte().getCodice(), new Timestamp(System.currentTimeMillis()));
					attribute.setUnitaOrganizzativaSource(unitaOrganizzativaSourceDto);
					
					String flagDistrettoAfferenza = unitaOrganizzativaSourceService.getUnitaOrganizzativaByNaturalId(attribute.getUnitaOrganizzativaSource().getCodice(), enteDto.getTipologiaEnte().getCodice(), new Timestamp(System.currentTimeMillis())).getFlagDistrettoAfferenza();
					tipologieStruttureDto.addAll(tipologiaStrutturaService.getTipologieStruttureByCriteria(categoriaDto.getKey(), enteDto.getTipologiaEnte().getKey(), flagDistrettoAfferenza));
				}
				
				ConfigDto azioneConfigDto = configService.getConfigByCodice(ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE);

				AzioneDto azioneDto = new AzioneDto();
				azioneDto.setKey(azioneConfigDto.getCodiceRiferimento());
				azioneDto.setConfig(azioneConfigDto);
				attribute.setAzione(azioneDto);
				
				incarichiDto.addAll(incaricoService.getIncarichi(azioneConfigDto.getCodiceRiferimento()));
				funzioniDto.addAll(funzioneSourceService.getFunzioni(categoriaDto.getCodice(), enteDto.getTipologiaEnte().getCodice(), new Timestamp(System.currentTimeMillis())));
				azioniDto.addAll(azioneService.getAzioni(enteDto.getTipologiaEnte().getKey(), categoriaDto.getKey(), azioneConfigDto.getCodiceRiferimento()));
				
				if (Objects.nonNull(attribute.getDipartimentoGestionale()) && StringUtils.isNotEmpty(attribute.getDipartimentoGestionale().getCodice()) && Objects.nonNull(attribute.getPresidioSource()) && StringUtils.isNotEmpty(attribute.getPresidioSource().getCodice()) && StringUtils.isNotEmpty(attribute.getTipologiaStruttura().getKey())) {
					ConfigDto configTipologiaStrutturaDto = configService.getConfigByCodiceRiferimento(attribute.getTipologiaStruttura().getKey());
					unitaOrganizzativeAfferentiDto.addAll(unitaOrganizzativaService.getUnitaOrganizzativeAfferenti(keyPianoOrganizzativo, attribute.getDipartimentoGestionale().getCodice(), configTipologiaStrutturaDto.getCodice(), new Timestamp(System.currentTimeMillis())));
				}
				
				if (Objects.nonNull(attribute.getPresidioSource()) && StringUtils.isNotEmpty(attribute.getPresidioSource().getCodice()) && Objects.nonNull(attribute.getUnitaOrganizzativaSource()) && StringUtils.isNotEmpty(attribute.getUnitaOrganizzativaSource().getCodice()))
					attribute.setProgressivo(unitaOrganizzativaService.generateProgressivo(keyPianoOrganizzativo, attribute.getPresidioSource().getCodice(), attribute.getUnitaOrganizzativaSource().getCodice()));
				else attribute.setProgressivo(StringUtils.EMPTY);
				
				attribute.setPianoOrganizzativo(pianoOrganizzativoDto);
			}
			
			if (Objects.nonNull(attribute.getProvincia()) && StringUtils.isNotEmpty(attribute.getProvincia().getKey()))
				comuniDto.addAll(comuneService.getComuni(attribute.getProvincia().getKey()));
			
			model.addAttribute("staffs", staffsDto);
			model.addAttribute("presidi", presidiDto);
			model.addAttribute("strutture", struttureDto);
			model.addAttribute("tipologieStrutture", tipologieStruttureDto);
			model.addAttribute("aree", areeDto);
			model.addAttribute("incarichi", incarichiDto);
			model.addAttribute("funzioni", funzioniDto);
			model.addAttribute("azioni", azioniDto);
			model.addAttribute("unitaOrganizzativeAfferenti", unitaOrganizzativeAfferentiDto);
			model.addAttribute("comuni", comuniDto);
			model.addAttribute("province", provinceDto);
			model.addAttribute("attribute", attribute);
			model.addAttribute("operation", operation);
			if (Objects.nonNull(request.getAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute")))
				model.addAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute", request.getAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute"));
			
			logger.info("FINE EXECUTE " + getClass().getName());
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
			
			return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_STRUTTURE_DIREZIONALI, model); 
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_STRUTTURA_DIREZIONALE, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_MANAGE, method={RequestMethod.POST})
	public ModelAndView manage(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@Valid @ModelAttribute("attribute") UnitaOrganizzativaDto attribute, BindingResult bindingResult, ModelMap model,
			@RequestParam(name="operation", required=false) String operation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
	
			if (!Arrays.asList(GenericConstants.OPERATION_DELETE, GenericConstants.OPERATION_UNDO, GenericConstants.OPERATION_COPY).contains(operation) && bindingResult.hasErrors()) {
				if (CollectionUtils.isNotEmpty(bindingResult.getGlobalErrors()))
					model.addAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, messageSource.getMessage(bindingResult.getGlobalError().getCode(), bindingResult.getGlobalError().getArguments(), null));
				request.setAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute", bindingResult);
				return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_STRUTTURE_DIREZIONALI_ERROR, model);
			}
			
			UtenteViewDto utenteViewDto = (UtenteViewDto) authentication.getPrincipal();
			if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_INSERT)) {
				String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
				PianoOrganizzativoDto pianoOrganizzativoDto = pianoOrganizzativoService.getPianoOrganizzativoByKey(keyPianoOrganizzativo);
				CategoriaDto categoriaDto = ((MenuDto) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU)).getCategoria();

				attribute.setKey(UUID.randomUUID().toString());
				attribute.setPianoOrganizzativo(pianoOrganizzativoDto);
				attribute.setCodice(StringUtils.join(attribute.getUnitaOrganizzativaSource().getCodice(), StringUtils.leftPad(attribute.getProgressivo(), 2, Integer.toString(0))));
				attribute.setDescrizione(StringUtils.upperCase(attribute.getDescrizione()));
				attribute.setCategoria(categoriaDto);
				attribute.setDataInserimento(new Timestamp(System.currentTimeMillis()));
				attribute.setUtenteInserimento(utenteViewDto.getUsername());
				unitaOrganizzativaService.insert(attribute);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_INSERT_FEMALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_STRUTTURA)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_MODIFY)) {
				String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
				PianoOrganizzativoDto pianoOrganizzativoDto = pianoOrganizzativoService.getPianoOrganizzativoByKey(keyPianoOrganizzativo);
				CategoriaDto categoriaDto = ((MenuDto) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU)).getCategoria();

				attribute.setPianoOrganizzativo(pianoOrganizzativoDto);
				attribute.setCodice(StringUtils.join(attribute.getUnitaOrganizzativaSource().getCodice(), StringUtils.leftPad(attribute.getProgressivo(), 2, Integer.toString(0))));
				attribute.setDescrizione(StringUtils.upperCase(attribute.getDescrizione()));
				attribute.setCategoria(categoriaDto);
				attribute.setDataModifica(new Timestamp(System.currentTimeMillis()));
				attribute.setUtenteModifica(utenteViewDto.getUsername());
				unitaOrganizzativaService.modify(attribute);

				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_MODIFY_FEMALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_STRUTTURA)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_DELETE)) {
				unitaOrganizzativaService.delete(attribute);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_DELETE_FEMALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_STRUTTURA)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_COPY)) {
				attribute.setDataInserimento(new Timestamp(System.currentTimeMillis()));
				attribute.setUtenteInserimento(utenteViewDto.getUsername());
				unitaOrganizzativaService.copy(attribute);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_COPY_FEMALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_STRUTTURA)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_UNDO)) {
				unitaOrganizzativaService.undo(attribute);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_UNDO_FEMALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_STRUTTURA)}, null));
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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_STRUTTURE_DIREZIONALI, model);
	}
}
