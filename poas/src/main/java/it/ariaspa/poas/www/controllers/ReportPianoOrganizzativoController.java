package it.ariaspa.poas.www.controllers;

import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.time.DateFormatUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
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
import org.springframework.web.servlet.ModelAndView;

import it.ariaspa.poas.app.components.extras.jasper.JasperReportProcess;
import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.GlobalConstants;
import it.ariaspa.poas.app.generals.constants.JasperReportParameterConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.MenuDto;
import it.ariaspa.poas.spring.dto.TempoDto;
import it.ariaspa.poas.spring.dto.TipologiaEnteDto;
import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.dto.VersioneDto;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.ITempoService;
import it.ariaspa.poas.spring.services.ITipologiaEnteService;
import it.ariaspa.poas.spring.services.IVersioneService;
import it.ariaspa.poas.www.attributes.ReportPianoOrganizzativoAttribute;
import it.ariaspa.poas.www.validators.ReportPianoOrganizzativoValidator;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_REPORTISTICA_PIANO_ORGANIZZATIVO})
public class ReportPianoOrganizzativoController {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private ReportPianoOrganizzativoValidator validator;
	@Autowired
	private ITempoService tempoService;
	@Autowired
	private ITipologiaEnteService tipologiaEnteService;
	@Autowired
	private IEnteService enteService;
	@Autowired
	private IVersioneService versioneService;
	@Autowired
	private JasperReportProcess jasperReportProcess;
	
	@InitBinder
	protected void initBinder(WebDataBinder binder) {
		binder.setValidator(validator);
	}
	
	@RequestMapping(value={SpringConstants.REQUEST_MAPPING_LOAD, SpringConstants.REQUEST_MAPPING_LOAD}, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@ModelAttribute("attribute") ReportPianoOrganizzativoAttribute attribute, ModelMap model) throws Exception {
		try {
			TempoDto tempoUltimoPianoOrganizzativoValidoDto = new TempoDto();
			tempoUltimoPianoOrganizzativoValidoDto.setKey(environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_VALUE_VALID_LAST_POAS));
			tempoUltimoPianoOrganizzativoValidoDto.setDescrizione(environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_TEXT_VALID_LAST_POAS));
			
			Optional<UtenteRuoloViewDto> utenteRuoloViewAttivoDto = ((UtenteViewDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUtenteRuoli().stream().filter(utenteRuoloViewDto -> utenteRuoloViewDto.getFlagAttivo().compareTo(Boolean.TRUE) == 0).findAny();
			
			Set<TempoDto> tempiDto = new LinkedHashSet<>();
			tempiDto.add(tempoUltimoPianoOrganizzativoValidoDto);
			tempiDto.addAll(tempoService.getTempiPianiOrganizzativi());
			
			Set<TipologiaEnteDto> tipologiaEntiDto = new LinkedHashSet<>();
			Set<EnteDto> entiDto = new LinkedHashSet<>();
			
			String codiceTipologiaRuoloTrascodificato = (String) request.getAttribute(AttributeConstants.ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC);
			if (StringUtils.isNotEmpty(codiceTipologiaRuoloTrascodificato) && ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI.contains(codiceTipologiaRuoloTrascodificato)) {
				TipologiaEnteDto tipologiaEnteDto = new TipologiaEnteDto();
				tipologiaEnteDto.setKey(environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_VALUE_RL));
				tipologiaEnteDto.setDescrizione(environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_TEXT_RL));
				
				tipologiaEntiDto.add(tipologiaEnteDto);
				tipologiaEntiDto.addAll(tipologiaEnteService.getTipologieEnti());
				
				String keyTipologiaEnteFilter = attribute.getKeyTipologiaEnteFilter();
				if (StringUtils.isNotEmpty(keyTipologiaEnteFilter)) entiDto = enteService.getEntiByCriteria(keyTipologiaEnteFilter);
			} else if (ConfigConstants.CONFIG_RUOLI_UTENTI.contains(codiceTipologiaRuoloTrascodificato)) {
				TipologiaEnteDto tipologiaEnteDto = utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo().getTipologiaEnte();
				tipologiaEntiDto.addAll(Collections.singleton(tipologiaEnteDto));
				
				EnteDto enteDto = utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo();
				enteDto.setDescrizioneEstesa(StringUtils.join(enteDto.getCodice(), GenericConstants.FLAG_CONCATENE_MINUS, enteDto.getDescrizione()));
				entiDto.addAll(Collections.singleton(enteDto));
				
				attribute.setKeyTipologiaEnteFilter(enteDto.getTipologiaEnte().getKey());
				attribute.setKeysEnteFilter(Collections.singletonList(enteDto.getKey()));
			}
			
			Set<VersioneDto> versioniDto = new LinkedHashSet<>();
			versioniDto.addAll(versioneService.getVersioni());
			
			model.addAttribute("tempi", tempiDto);
			model.addAttribute("tipologiaEnti", tipologiaEntiDto);
			model.addAttribute("enti", entiDto);
			model.addAttribute("versioni", versioniDto);
			if (Objects.nonNull(request.getAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute")))
				model.addAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute", request.getAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute"));
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
			
			return new ModelAndView(SpringConstants.MODEL_VIEW_ERROR, model);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}

		return new ModelAndView(SpringConstants.MODEL_VIEW_REPORT_EXPORT_PIANO_ORGANIZZATIVO, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_EXPORT, method={RequestMethod.POST})
	public ModelAndView export(
			@CurrentSecurityContext(expression="authentication") Authentication authentication, 
			@Valid @ModelAttribute("attribute") ReportPianoOrganizzativoAttribute attribute, BindingResult bindingResult, ModelMap model) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			if (bindingResult.hasErrors()) {
				request.setAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute", bindingResult);
				return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_REPORT_EXPORT_PIANO_ORGANIZZATIVO, model);
			}
			
			String keyTempoFilter = attribute.getKeyTempoFilter();
			String keyTipologiaEnteFilter = attribute.getKeyTipologiaEnteFilter();
			List<String> keysEnteFilter = attribute.getKeysEnteFilter();
			String keyVersioneFilter = attribute.getKeyVersioneFilter();
			
			MenuDto menuDto = (MenuDto) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU);
			String include = menuDto.getMenuReport().getReport().getReportProcedura().getProcedura().getInclude();
			String nome = menuDto.getMenuReport().getReport().getNome();
			String estensione = menuDto.getMenuReport().getReport().getFormato().getEstensione();
			
	        Map<String, Object> jasperReportParameters = new HashMap<>();
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_DATA_ELABORAZIONE, DateFormatUtils.format(System.currentTimeMillis(), GenericConstants.FORMAT_TIMESTAMP_DEFAULT));
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_TEMPO_KEY, keyTempoFilter);
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_TIPOLOGIA_ENTE_KEY, keyTipologiaEnteFilter);
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_ENTI_KEY, keysEnteFilter);
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_VERSIONE_KEY, keyVersioneFilter);
			
	        String uuidProcesso = UUID.randomUUID().toString();
			FileUtils.forceMkdir(new File(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_WORK), uuidProcesso));
			
			Map<String, Object> globalParameters = new HashMap<>();
	        globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_PATH, GenericConstants.PATH_JRXML_TEMPLATE_REPORTS);
	        globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_SOURCES, include);
	        globalParameters.put(GlobalConstants.PARAMETER_EXPORTER_TYPE, estensione);
			
	        if (StringUtils.equals(keyTempoFilter, environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_VALUE_VALID_LAST_POAS))) {
				String filename = StringUtils.join(StringUtils.replace(nome, "<PERIODO>", "Ultimo_Periodo"), estensione);
				File fileOutput = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_WORK), uuidProcesso, GenericConstants.FLAG_SLASH, filename));
				
				globalParameters.put(GlobalConstants.PARAMETER_OUTPUTSTREAM, fileOutput);
			} else {
				TempoDto tempoDto = tempoService.getTempoByKey(keyTempoFilter);
				String periodo = tempoDto.getDescrizione();
				
				String filename = StringUtils.join(StringUtils.replace(nome, "<PERIODO>", periodo), estensione);
				File fileOutput = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_WORK), uuidProcesso, GenericConstants.FLAG_SLASH, filename));
				
				globalParameters.put(GlobalConstants.PARAMETER_OUTPUTSTREAM, fileOutput);
			}
	        
	        Integer result = jasperReportProcess.execute(globalParameters, jasperReportParameters);
			if (result.compareTo(Integer.valueOf(0)) < 0) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_EXPORT));

			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_EXPORT, new String[] {StringUtils.join(request.getContextPath(), SpringConstants.REQUEST_MAPPING_DOWNLOAD, SpringConstants.REQUEST_MAPPING_WORK, GenericConstants.FLAG_SLASH, uuidProcesso), environment.getProperty(PropertyConstants.PROPERTY_LABEL_DOCUMENTO)}, null));
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			
			logger.info("FINE EXECUTE " + getClass().getName());
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_REPORT_EXPORT_PIANO_ORGANIZZATIVO, model);
	}
}