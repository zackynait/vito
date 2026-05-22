package it.ariaspa.poas.www.controllers;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.core.env.Environment;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import it.ariaspa.poas.app.components.extras.jasper.JasperReportProcess;
import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.GlobalConstants;
import it.ariaspa.poas.app.generals.constants.JasperReportParameterConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.spring.dto.DocumentoDto;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoViewDto;
import it.ariaspa.poas.spring.dto.StatoControlloDto;
import it.ariaspa.poas.spring.dto.StatoDto;
import it.ariaspa.poas.spring.dto.TempoDto;
import it.ariaspa.poas.spring.dto.TipologiaEnteDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.dto.VersioneDto;
import it.ariaspa.poas.spring.services.IDocumentoService;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoService;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoViewService;
import it.ariaspa.poas.spring.services.IStatoControlloService;
import it.ariaspa.poas.spring.services.IStatoService;
import it.ariaspa.poas.spring.services.ITempoService;
import it.ariaspa.poas.spring.services.ITipologiaEnteService;
import it.ariaspa.poas.spring.services.IVersioneService;
import it.ariaspa.poas.www.attributes.PianoOrganizzativoAttribute;
import it.ariaspa.poas.www.validators.PianoOrganizzativoValidator;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI})
public class PianoOrganizzativoController {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private PianoOrganizzativoValidator validator;
	@Autowired
	private ITempoService tempoService;
	@Autowired
	private IVersioneService versioneService;
	@Autowired
	private ITipologiaEnteService tipologiaEnteService;
	@Autowired
	private IEnteService enteService;
	@Autowired
	private IStatoService statoService;
	@Autowired
	private IStatoControlloService statoControlloService;
	@Autowired
	private IPianoOrganizzativoViewService pianoOrganizzativoViewService;
	@Autowired
	private IPianoOrganizzativoService pianoOrganizzativoService;
	@Autowired
	private IDocumentoService documentoService;
	@Autowired
	private JasperReportProcess jasperReportProcess;

	@InitBinder
	protected void initBinder(WebDataBinder binder) {
		String operation = request.getParameter(AttributeConstants.PARAMETER_OPERATION);
		if (!StringUtils.equals(operation, GenericConstants.OPERATION_DELETE)) binder.setValidator(validator);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_PAGING_LOAD, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@ModelAttribute("attribute") PianoOrganizzativoAttribute attribute, ModelMap model,
			@RequestParam(name="currentPage", required=false, defaultValue="1") Long currentPage) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String keyTempoFilter = attribute.getKeyTempoFilter();
			String keyVersioneFilter = attribute.getKeyVersioneFilter();
			String keyTipologiaEnteFilter = attribute.getKeyTipologiaEnteFilter();
			String keyEnteFilter = attribute.getKeyEnteFilter();
			String keyStatoFilter = attribute.getKeyStatoFilter();
			String keyStatoControlloFilter = attribute.getKeyStatoControlloFilter();
			
			Set<TempoDto> tempiDto = new LinkedHashSet<>(tempoService.getTempi());
			Set<VersioneDto> versioniDto = new LinkedHashSet<>(versioneService.getVersioni());
			Set<TipologiaEnteDto> tipologieEntiDto = new LinkedHashSet<>(tipologiaEnteService.getTipologieEnti());
			Set<EnteDto> entiDto = new LinkedHashSet<>(enteService.getEnti());
			Set<StatoDto> statiDto = new LinkedHashSet<>(statoService.getStati());
			Set<StatoControlloDto> statiControlliDto = new LinkedHashSet<>(statoControlloService.getStati());
			Long totalRecords = Long.valueOf(0);
			
			Set<PianoOrganizzativoViewDto> pianiOrganizzativiViewDto = pianoOrganizzativoViewService.getPianiOrganizzativiByFiltri(keyTempoFilter, keyVersioneFilter, keyTipologiaEnteFilter, keyEnteFilter, keyStatoFilter, keyStatoControlloFilter, currentPage);
			totalRecords = pianoOrganizzativoViewService.getPianiOrganizzativiByFiltriCount(keyTempoFilter, keyVersioneFilter, keyTipologiaEnteFilter, keyEnteFilter, keyStatoFilter, keyStatoControlloFilter);
			
			model.addAttribute("tempi", tempiDto);
			model.addAttribute("versioni", versioniDto);
			model.addAttribute("tipologieEnti", tipologieEntiDto);
			model.addAttribute("enti", entiDto);
			model.addAttribute("stati", statiDto);
			model.addAttribute("statiControlli", statiControlliDto);
			model.addAttribute("pianiOrganizzativi", pianiOrganizzativiViewDto);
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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_PIANI_ORGANIZZATIVI, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_LOAD, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@ModelAttribute("attribute") PianoOrganizzativoAttribute attribute, BindingResult bindingResult, ModelMap model,
			@RequestParam(name="operation", required=false) String operation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			Set<DocumentoDto> documentiDto = new LinkedHashSet<>(documentoService.getDocumentiValidi());
			
			if (StringUtils.isNotEmpty(operation) && !StringUtils.equals(operation, GenericConstants.OPERATION_INSERT)) {
				PianoOrganizzativoDto pianoOrganizzativoDto = pianoOrganizzativoService.getPianoOrganizzativoByKey(attribute.getKey());
				logger.info("DEBUG - Versione loaded: key=" + pianoOrganizzativoDto.getVersione().getKey() + ", valore=" + pianoOrganizzativoDto.getVersione().getValore() + ", descrizione=" + pianoOrganizzativoDto.getVersione().getDescrizione());
				if (!bindingResult.hasErrors()) BeanUtils.copyProperties(pianoOrganizzativoDto, attribute);
				else BeanUtils.copyProperties(pianoOrganizzativoDto, attribute, "dataInizioValidita", "dataFineValidita", "dataInizioProtocollazione", "dataFineProtocollazione");
			}
			
			model.addAttribute("documenti", documentiDto);
			model.addAttribute("attribute", attribute);
			model.addAttribute("operation", operation);
			
			logger.info("FINE EXECUTE " + getClass().getName());
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
			
			return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_PIANI_ORGANIZZATIVI, model); 
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_PIANO_ORGANIZZATIVO, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_MANAGE, method={RequestMethod.POST})
	public ModelAndView manage(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@Valid @ModelAttribute("attribute") PianoOrganizzativoAttribute attribute, BindingResult bindingResult, ModelMap model,
			@RequestParam(name="operation", required=false) String operation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			if (!StringUtils.equals(operation, GenericConstants.OPERATION_DELETE) && bindingResult.hasErrors()) {
				if (CollectionUtils.isNotEmpty(bindingResult.getGlobalErrors()))
					model.addAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, messageSource.getMessage(bindingResult.getGlobalError().getCode(), bindingResult.getGlobalError().getArguments(), null));
				return load(attribute, bindingResult, model, operation);
			}
	
			UtenteViewDto utenteViewDto = (UtenteViewDto) authentication.getPrincipal();
			
			PianoOrganizzativoDto pianoOrganizzativoDto = new PianoOrganizzativoDto();
			BeanUtils.copyProperties(attribute, pianoOrganizzativoDto);
			
			if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_MODIFY)) {
				Calendar calendarFineProtocollazione = Calendar.getInstance();
				calendarFineProtocollazione.setTime(pianoOrganizzativoDto.getDataFineProtocollazione());
				calendarFineProtocollazione.add(Calendar.HOUR_OF_DAY, 23);
				calendarFineProtocollazione.add(Calendar.MINUTE, 59);
				calendarFineProtocollazione.add(Calendar.SECOND, 59);
			    
				pianoOrganizzativoDto.setDataFineProtocollazione(calendarFineProtocollazione.getTime());
				pianoOrganizzativoDto.setDataModifica(new Timestamp(System.currentTimeMillis()));
				pianoOrganizzativoDto.setUtenteModifica(utenteViewDto.getUsername());
				pianoOrganizzativoService.modify(pianoOrganizzativoDto);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_MODIFY_MALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_PIANO_ORGANIZZATIVO)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_DELETE)) {
				pianoOrganizzativoDto.setUtenteModifica(utenteViewDto.getUsername());
				pianoOrganizzativoService.delete(pianoOrganizzativoDto);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_DELETE_MALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_PIANO_ORGANIZZATIVO)}, null));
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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_PIANI_ORGANIZZATIVI, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_EXPORT + SpringConstants.PATH_VARIABLE_FORMATO, method=RequestMethod.POST)
	public ResponseEntity<InputStreamResource> export(@ModelAttribute("attribute") PianoOrganizzativoAttribute attribute, @PathVariable("formato") String formato) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String fileName = GenericConstants.FILE_PIANI_ORGANIZZATIVI + GenericConstants.FILE_EXTENSION_XLSX;
			String keyTempoFilter = attribute.getKeyTempoFilter();
			String keyVersioneFilter = attribute.getKeyVersioneFilter();
			String keyTipologiaEnteFilter = attribute.getKeyTipologiaEnteFilter();
			String keyEnteFilter = attribute.getKeyEnteFilter();
			String keyStatoFilter = attribute.getKeyStatoFilter();
			String keyStatoControlloFilter = attribute.getKeyStatoControlloFilter();
			
	        Map<String, Object> jasperReportParameters = new HashMap<>();
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_DATA_ELABORAZIONE, DateFormatUtils.format(System.currentTimeMillis(), GenericConstants.FORMAT_TIMESTAMP_DEFAULT));
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_TEMPO_KEY, keyTempoFilter);
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_VERSIONE_KEY, keyVersioneFilter);
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_TIPOLOGIA_ENTE_KEY, keyTipologiaEnteFilter);
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_ENTE_KEY, keyEnteFilter);
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_STATO_KEY, keyStatoFilter);
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_STATO_CONTROLLO_KEY, keyStatoControlloFilter);
	        
	        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

	        Map<String, Object> globalParameters = new HashMap<>();
	        globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_PATH, GenericConstants.PATH_JRXML_TEMPLATE_APP);
	        globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_SOURCES, GenericConstants.PATH_JRXML_PIANI_ORGANIZZATIVI);
	        globalParameters.put(GlobalConstants.PARAMETER_EXPORTER_TYPE, formato);
	        globalParameters.put(GlobalConstants.PARAMETER_OUTPUTSTREAM, byteArrayOutputStream);
	        
	        if (StringUtils.isNotEmpty(formato) && !Arrays.asList(new String[] {GenericConstants.FORMATO_XLSX, GenericConstants.FORMATO_XLS}).contains(formato.toLowerCase()))
	        	throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_FORMATO_UNFOUND), new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_PIANI_ORGANIZZATIVI));

	        Integer result = jasperReportProcess.execute(globalParameters, jasperReportParameters);
			if (result.compareTo(Integer.valueOf(0)) < 0) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTO_GENERATE));

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
			headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName + ";");
			headers.setContentLength(byteArrayOutputStream.size());
			
			logger.info("FINE EXECUTE " + getClass().getName());
			
			return new ResponseEntity<>(new InputStreamResource(new ByteArrayInputStream(byteArrayOutputStream.toByteArray())), headers, HttpStatus.OK);
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
	}
}
