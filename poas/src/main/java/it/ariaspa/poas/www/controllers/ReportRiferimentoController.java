package it.ariaspa.poas.www.controllers;

import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;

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
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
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
import it.ariaspa.poas.spring.dto.ContattoDto;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.MenuDto;
import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IContattoService;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.www.attributes.ReportRiferimentoAttribute;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_REPORTISTICA_RIFERIMENTI})
public class ReportRiferimentoController {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private IEnteService enteService;
	@Autowired
	private IContattoService contattoService;
	@Autowired
	private JasperReportProcess jasperReportProcess;
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_PAGING_LOAD, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@ModelAttribute("attribute") ReportRiferimentoAttribute attribute, ModelMap model,
			@RequestParam(name="currentPage", required=false, defaultValue="1") Long currentPage) throws Exception {
		try {
			String nomeFilter = attribute.getNomeFilter();
			String cognomeFilter = attribute.getCognomeFilter();
			
			Optional<UtenteRuoloViewDto> utenteRuoloViewAttivoDto = ((UtenteViewDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUtenteRuoli().stream().filter(utenteRuoloViewDto -> utenteRuoloViewDto.getFlagAttivo().compareTo(Boolean.TRUE) == 0).findAny();
			
			Set<EnteDto> entiDto = new LinkedHashSet<>();
			Set<ContattoDto> contattiDto = new LinkedHashSet<>();
			Long totalRecords = Long.valueOf(0);
			
			String codiceTipologiaRuoloTrascodificato = (String) request.getAttribute(AttributeConstants.ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC);
			if (StringUtils.isNotEmpty(codiceTipologiaRuoloTrascodificato) && ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI.contains(codiceTipologiaRuoloTrascodificato)) {
				entiDto.addAll(enteService.getEnti());
				
				String keyEnteFilter = attribute.getKeyEnteFilter();
				contattiDto.addAll(contattoService.getContattiByFiltri(keyEnteFilter, nomeFilter, cognomeFilter, currentPage));
				totalRecords = contattoService.getContattiByFiltriCount(keyEnteFilter, nomeFilter, cognomeFilter);
			} else if (StringUtils.isNotEmpty(codiceTipologiaRuoloTrascodificato) && ConfigConstants.CONFIG_RUOLI_UTENTI.contains(codiceTipologiaRuoloTrascodificato)) {
				String keyEnteFilter = utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo().getKey();
				contattiDto.addAll(contattoService.getContattiByFiltri(keyEnteFilter , nomeFilter, cognomeFilter, currentPage));
				totalRecords = contattoService.getContattiByFiltriCount(keyEnteFilter, nomeFilter, cognomeFilter);
			}
			
			model.addAttribute("enti", entiDto);
			model.addAttribute("contatti", contattiDto);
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

		return new ModelAndView(SpringConstants.MODEL_VIEW_REPORT_EXPORT_RIFERIMENTI, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_EXPORT, method={RequestMethod.POST})
	public ModelAndView export(
			@CurrentSecurityContext(expression="authentication") Authentication authentication, 
			@ModelAttribute("attribute") ReportRiferimentoAttribute attribute, ModelMap model) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String nomeFilter = attribute.getNomeFilter();
			String cognomeFilter = attribute.getCognomeFilter();
			
			Optional<UtenteRuoloViewDto> utenteRuoloViewAttivoDto = ((UtenteViewDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUtenteRuoli().stream().filter(utenteRuoloViewDto -> utenteRuoloViewDto.getFlagAttivo().compareTo(Boolean.TRUE) == 0).findAny();
			
			MenuDto menuDto = (MenuDto) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU);
			String include = menuDto.getMenuReport().getReport().getReportProcedura().getProcedura().getInclude();
			String nome = menuDto.getMenuReport().getReport().getNome();
			String estensione = menuDto.getMenuReport().getReport().getFormato().getEstensione();
			
	        Map<String, Object> jasperReportParameters = new HashMap<>();
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_DATA_ELABORAZIONE, DateFormatUtils.format(System.currentTimeMillis(), GenericConstants.FORMAT_TIMESTAMP_DEFAULT));
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_COGNOME_FILTER, cognomeFilter);
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_NOME_FILTER, nomeFilter);
	        
	        String codiceTipologiaRuoloTrascodificato = (String) request.getAttribute(AttributeConstants.ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC);
			if (StringUtils.isNotEmpty(codiceTipologiaRuoloTrascodificato) && ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI.contains(codiceTipologiaRuoloTrascodificato)) {
				String keyEnteFilter = attribute.getKeyEnteFilter();
				jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_ENTE_KEY, keyEnteFilter);
			} else if (StringUtils.isNotEmpty(codiceTipologiaRuoloTrascodificato) && ConfigConstants.CONFIG_RUOLI_UTENTI.contains(codiceTipologiaRuoloTrascodificato)) {
				String keyEnteFilter = utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo().getKey();
				jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_ENTE_KEY, keyEnteFilter);
			}
			
	        String uuidProcesso = UUID.randomUUID().toString();
			FileUtils.forceMkdir(new File(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_WORK), uuidProcesso));
			
			String filename = StringUtils.join(nome, estensione);
			File fileOutput = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_WORK), uuidProcesso, GenericConstants.FLAG_SLASH, filename));
			
	        Map<String, Object> globalParameters = new HashMap<>();
	        globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_PATH, GenericConstants.PATH_JRXML_TEMPLATE_REPORTS);
	        globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_SOURCES, include);
	        globalParameters.put(GlobalConstants.PARAMETER_EXPORTER_TYPE, estensione);
			globalParameters.put(GlobalConstants.PARAMETER_OUTPUTSTREAM, fileOutput);
	        
	        Integer result = jasperReportProcess.execute(globalParameters, jasperReportParameters);
			if (result.compareTo(Integer.valueOf(0)) < 0) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_EXPORT));

			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_EXPORT, new String[] {StringUtils.join(request.getContextPath(), "/download/work/", uuidProcesso), environment.getProperty(PropertyConstants.PROPERTY_LABEL_DOCUMENTO)}, null));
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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_REPORT_EXPORT_RIFERIMENTI, model);
	}
}