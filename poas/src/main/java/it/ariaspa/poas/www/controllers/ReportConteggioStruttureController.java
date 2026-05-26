package it.ariaspa.poas.www.controllers;

import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashSet;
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
import it.ariaspa.poas.spring.dto.TipologiaAggregazioneDto;
import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.dto.VersioneDto;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.ITempoService;
import it.ariaspa.poas.spring.services.ITipologiaAggregazioneService;
import it.ariaspa.poas.spring.services.IVersioneService;
import it.ariaspa.poas.www.attributes.ReportConteggioStruttureAttribute;
import it.ariaspa.poas.www.validators.ReportConteggioStruttureValidator;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_REPORTISTICA_CONTEGGIO_STRUTTURE})
public class ReportConteggioStruttureController {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private ReportConteggioStruttureValidator validator;
	@Autowired
	private ITipologiaAggregazioneService tipologiaAggregazioneService;
	@Autowired
	private ITempoService tempoService;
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
			@ModelAttribute("attribute") ReportConteggioStruttureAttribute attribute, ModelMap model) throws Exception {
		try {
			String keyTipologiaAggregazioneFilter = attribute.getKeyTipologiaAggregazioneFilter();
			String keyTempoFilter = attribute.getKeyTempoFilter();
			String keyEnteFilter = attribute.getKeyEnteFilter();
			
			Optional<UtenteRuoloViewDto> utenteRuoloViewAttivoDto = ((UtenteViewDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUtenteRuoli().stream().filter(utenteRuoloViewDto -> utenteRuoloViewDto.getFlagAttivo().compareTo(Boolean.TRUE) == 0).findAny();
			Set<TipologiaAggregazioneDto> tipologieAggregazioneDto = tipologiaAggregazioneService.getTipologieAggregazioneByCriteria(utenteRuoloViewAttivoDto.get().getRuolo().getKey());
			
			TempoDto tempoUltimoPianoOrganizzativoValidoDto = new TempoDto();
			tempoUltimoPianoOrganizzativoValidoDto.setKey(environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_VALUE_VALID_LAST_POAS));
			tempoUltimoPianoOrganizzativoValidoDto.setDescrizione(environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_TEXT_VALID_LAST_POAS));
			
			Set<TempoDto> tempiDto = new LinkedHashSet<>();
			tempiDto.add(tempoUltimoPianoOrganizzativoValidoDto);
			tempiDto.addAll(tempoService.getTempiPianiOrganizzativi());
			
			Set<EnteDto> entiDto = new LinkedHashSet<>();
			Set<VersioneDto> versioniDto = new LinkedHashSet<>();
			
			String codiceTipologiaRuoloTrascodificato = (String) request.getAttribute(AttributeConstants.ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC);
			if (StringUtils.isNotEmpty(codiceTipologiaRuoloTrascodificato) && ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI.contains(codiceTipologiaRuoloTrascodificato)) {
				EnteDto enteAllDto = new EnteDto();
				enteAllDto.setKey(environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_VALUE_ALL));
				enteAllDto.setDescrizioneEstesa(environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_TEXT_ALL_ENTI));
				entiDto.add(enteAllDto);
				
				if (StringUtils.isNotEmpty(keyTipologiaAggregazioneFilter)) {
					TipologiaAggregazioneDto tipologiaAggregazioneDto = tipologiaAggregazioneService.getTipologiaAggregazioneByKey(keyTipologiaAggregazioneFilter);
					if (StringUtils.equals(tipologiaAggregazioneDto.getCodice(), ConfigConstants.CONFIG_CODICE_TIPO_AGGREGAZIONE_ENTE)) {
						entiDto.addAll(enteService.getEntiByCriteria(StringUtils.EMPTY));
					}
				}
			} else if (ConfigConstants.CONFIG_RUOLI_UTENTI.contains(codiceTipologiaRuoloTrascodificato)) {
				EnteDto enteDto = utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo();
				enteDto.setKey(enteDto.getKey());
				enteDto.setDescrizioneEstesa(enteDto.getDescrizioneEstesa());
				entiDto.add(enteDto);
				
				attribute.setKeyTipologiaAggregazioneFilter(((Optional<TipologiaAggregazioneDto>) tipologieAggregazioneDto.stream().findFirst()).get().getKey());
				attribute.setKeyEnteFilter(enteDto.getKey());
			}
			
			if (StringUtils.isNotEmpty(keyEnteFilter) && !StringUtils.equals(keyEnteFilter, GenericConstants.FLAG_ALL)) {
				versioniDto.addAll(versioneService.getVersioniByCriteria(keyEnteFilter, keyTempoFilter));
			}
			
			model.addAttribute("tipologieAggregazione", tipologieAggregazioneDto);
			model.addAttribute("tempi", tempiDto);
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

		return new ModelAndView(SpringConstants.MODEL_VIEW_REPORT_EXPORT_CONTEGGIO_STRUTTURE, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_EXPORT, method={RequestMethod.POST})
	public ModelAndView export(
			@CurrentSecurityContext(expression="authentication") Authentication authentication, 
			@Valid @ModelAttribute("attribute") ReportConteggioStruttureAttribute attribute, BindingResult bindingResult, ModelMap model) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			if (bindingResult.hasErrors()) {
				request.setAttribute(BindingResult.MODEL_KEY_PREFIX + "attribute", bindingResult);
				return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_REPORT_EXPORT_CONTEGGIO_STRUTTURE, model);
			}
			
			String keyTipologiaAggregazioneFilter = attribute.getKeyTipologiaAggregazioneFilter();
			String keyTempoFilter = attribute.getKeyTempoFilter();
			String keyEnteFilter = attribute.getKeyEnteFilter();
			String keyVersioneFilter = attribute.getKeyVersioneFilter();
			
			MenuDto menuDto = (MenuDto) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU);
			String include = menuDto.getMenuReport().getReport().getReportProcedura().getProcedura().getInclude();
			String nome = menuDto.getMenuReport().getReport().getNome();
			String estensione = menuDto.getMenuReport().getReport().getFormato().getEstensione();
			
	        Map<String, Object> jasperReportParameters = new HashMap<>();
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_DATA_ELABORAZIONE, DateFormatUtils.format(System.currentTimeMillis(), GenericConstants.FORMAT_TIMESTAMP_DEFAULT));
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_TIPOLOGIA_AGGREGAZIONE_KEY, keyTipologiaAggregazioneFilter);
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_TEMPO_KEY, keyTempoFilter);
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_ENTE_KEY, keyEnteFilter);
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_VERSIONE_KEY, keyVersioneFilter);
			
	        String uuidProcesso = UUID.randomUUID().toString();
			FileUtils.forceMkdir(new File(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_WORK), uuidProcesso));
			
			Map<String, Object> globalParameters = new HashMap<>();
			globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_PATH, GenericConstants.PATH_JRXML_TEMPLATE_REPORTS);
			globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_SOURCES, include);
			globalParameters.put(GlobalConstants.PARAMETER_EXPORTER_TYPE, estensione);

			String periodo = StringUtils.EMPTY;
			if (!StringUtils.equals(keyTempoFilter, environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_VALUE_VALID_LAST_POAS))) {
				TempoDto tempoDto = tempoService.getTempoByKey(keyTempoFilter);
				periodo = tempoDto.getDescrizione();
			} else {
				periodo = "Ultimo_Periodo";
			}
			
			TipologiaAggregazioneDto tipologiaAggregazioneDto = tipologiaAggregazioneService.getTipologiaAggregazioneByKey(keyTipologiaAggregazioneFilter);
			if (StringUtils.equals(tipologiaAggregazioneDto.getCodice(), ConfigConstants.CONFIG_CODICE_TIPO_AGGREGAZIONE_REGIONE)) {
				String filename = StringUtils.join(StringUtils.replaceEach(nome, new String[] {"<PERIODO>", "<AGGREG>"}, new String[] {periodo, "per_Regione"}), estensione);
				File fileOutput = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_WORK), uuidProcesso, GenericConstants.FLAG_SLASH, filename));
				
				globalParameters.put(GlobalConstants.PARAMETER_OUTPUTSTREAM, fileOutput);
			} else if (StringUtils.equals(tipologiaAggregazioneDto.getCodice(), ConfigConstants.CONFIG_CODICE_TIPO_AGGREGAZIONE_TIPO_ENTE)) {
				String filename = StringUtils.join(StringUtils.replaceEach(nome, new String[] {"<PERIODO>", "<AGGREG>"}, new String[] {periodo, "per_TipoEnte"}), estensione);
				File fileOutput = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_WORK), uuidProcesso, GenericConstants.FLAG_SLASH, filename));

				globalParameters.put(GlobalConstants.PARAMETER_OUTPUTSTREAM, fileOutput);
			} else if (StringUtils.equals(tipologiaAggregazioneDto.getCodice(), ConfigConstants.CONFIG_CODICE_TIPO_AGGREGAZIONE_ENTE)) {
				String filename = StringUtils.join(StringUtils.replaceEach(nome, new String[] {"<PERIODO>", "<AGGREG>"}, new String[] {periodo, "per_Ente"}), estensione);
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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_REPORT_EXPORT_CONTEGGIO_STRUTTURE, model);
	}
}