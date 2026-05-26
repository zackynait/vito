package it.ariaspa.poas.www.controllers;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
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
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.databind.ObjectMapper;

import it.ariaspa.poas.app.components.extras.jasper.JasperReportProcess;
import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.GlobalConstants;
import it.ariaspa.poas.app.generals.constants.JasperReportParameterConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDto;
import it.ariaspa.poas.spring.dto.ReportControlloDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoService;
import it.ariaspa.poas.spring.services.IReportControlloService;
import it.ariaspa.poas.www.attributes.GiustificazioneAttribute;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_GIUSTIFICAZIONI})
public class GiustificazioneController {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
	private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private IPianoOrganizzativoService pianoOrganizzativoService;
	@Autowired
	private ObjectMapper objectMapper;
	@Autowired
	private IReportControlloService reportControlloService;
	@Autowired
	private JasperReportProcess jasperReportProcess;

	@RequestMapping(value={SpringConstants.REQUEST_MAPPING_PAGING_LOAD + SpringConstants.PATH_VARIABLE_UUID}, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@ModelAttribute("attribute") GiustificazioneAttribute attribute, ModelMap model, 
			@PathVariable("uuid") String uuid, @RequestParam(name="currentPage", required=false, defaultValue="1") Long currentPage) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String codiceFilter = attribute.getCodiceControlloFilter();
			String descrizioneFilter = attribute.getDescrizioneControlloFilter();
			String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
			
			Set<ReportControlloDto> reportControlliDto = new LinkedHashSet<>();
			Long totalRecords = Long.valueOf(0);
			
			if (StringUtils.isNotEmpty(keyPianoOrganizzativo)) {
				attribute.setUuidControllo(uuid);
				
				reportControlliDto.addAll(reportControlloService.getReportControlliDaGiustificareByFilter(keyPianoOrganizzativo, uuid, codiceFilter, descrizioneFilter, currentPage));
				totalRecords = reportControlloService.getReportControlliDaGiustificareByFilterCount(keyPianoOrganizzativo, uuid, codiceFilter, descrizioneFilter);
 			}
			
			model.addAttribute("giustificazioni", reportControlliDto);
			model.addAttribute("attribute", attribute);
			model.addAttribute(AttributeConstants.ATTRIBUTE_CURRENT_TOTAL_RECORDS, totalRecords);
			model.addAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PAGE, currentPage);
			
			logger.info("FINE EXECUTE " + getClass().getName());
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
			
			return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_CONTROLLI, model); 
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_GIUSTIFICAZIONI, model);
	}
	
	@ResponseBody
	@RequestMapping(value={SpringConstants.REQUEST_MAPPING_LOAD + SpringConstants.PATH_VARIABLE_UUID}, produces=MimeTypeUtils.APPLICATION_JSON_VALUE, method=RequestMethod.GET)
	public String load(@PathVariable("uuid") String uuid) throws Exception {
		String result = StringUtils.EMPTY;
		
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			ReportControlloDto reportControlloDto = reportControlloService.getReportControlloByKey(uuid);
			if (Objects.nonNull(reportControlloDto)) {
				GiustificazioneAttribute attribute = new GiustificazioneAttribute();
				attribute.setCodiceControllo(reportControlloDto.getControllo().getCodice());
				attribute.setDescrizioneControllo(reportControlloDto.getControllo().getDescrizione());
				attribute.setUuidControllo(reportControlloDto.getCodiceProcesso());
				attribute.setTestoErrore(reportControlloDto.getMessaggio());
				attribute.setTestoGiustificazione(reportControlloDto.getDescrizioneGiustificazione());
				attribute.setUltimoControllo(reportControlloDto.getPianoOrganizzativo().getUltimoMonitoraggioControllo());
				
				result = objectMapper.writeValueAsString(attribute);
			}
			  
			logger.info("FINE EXECUTE " + getClass().getName());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			result = Integer.toString(-1);
		}
		
		return result;
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_MANAGE + SpringConstants.PATH_VARIABLE_UUID, method={RequestMethod.POST})
	public ModelAndView manage(
			@CurrentSecurityContext(expression="authentication") Authentication authentication, 
			@ModelAttribute("attribute") GiustificazioneAttribute attribute, ModelMap model, 
			@PathVariable("uuid") String uuid, @RequestParam(name="operation", required=false) String operation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			UtenteViewDto utenteViewDto = (UtenteViewDto) authentication.getPrincipal();
			
			if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_CONFIRM)) {
				String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
				
				Long result = reportControlloService.getReportControlliNonGiustificatiCount(keyPianoOrganizzativo, uuid);
				if (result.compareTo(Long.valueOf(0)) > 0) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_MANDATORY_JUSTIFICATIONS));
				
				reportControlloService.updateStatoByFilter(keyPianoOrganizzativo, uuid, utenteViewDto.getUsername());
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_MODIFY_PLURAL_FEMALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_GIUSTIFICAZIONI)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_MODIFY)) {
				ReportControlloDto reportControlloDto = reportControlloService.getReportControlloByKey(attribute.getKey());
				reportControlloDto.setDescrizioneGiustificazione(attribute.getTestoGiustificazione());
				reportControlloDto.setUtenteEsecutore(utenteViewDto.getUsername());
				
				reportControlloService.updateGiustificazione(reportControlloDto);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_MODIFY_FEMALE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_GIUSTIFICAZIONE)}, null));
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
		
		if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_CONFIRM))
			return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_CONTROLLI, model);
		else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_MODIFY))
			return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_GIUSTIFICAZIONI + GenericConstants.FLAG_SLASH + uuid, model);
		else
			return new ModelAndView(SpringConstants.MODEL_VIEW_ERROR);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_EXPORT + SpringConstants.PATH_VARIABLE_FORMATO + SpringConstants.PATH_VARIABLE_UUID, method=RequestMethod.POST)
	public ResponseEntity<InputStreamResource> export(
			@ModelAttribute("attribute") GiustificazioneAttribute attribute,
			@PathVariable("formato") String formato, @PathVariable("uuid") String uuid) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
			PianoOrganizzativoDto pianoOrganizzativoDto = pianoOrganizzativoService.getPianoOrganizzativoByKey(keyPianoOrganizzativo);
			
			String codiceEnte = pianoOrganizzativoDto.getEnte().getCodice();
			String fileName = StringUtils.join(GenericConstants.FILE_GIUSTIFICAZIONI, GenericConstants.FLAG_UNDERSCORE, codiceEnte, GenericConstants.FLAG_UNDERSCORE, DateFormatUtils.format(System.currentTimeMillis(), GenericConstants.FORMAT_TIMESTAMP_FILENAME), GenericConstants.FLAG_POINT, StringUtils.lowerCase(formato));
			
			String codiceControlloFilter = attribute.getCodiceControlloFilter();
	    	String descrizioneControlloFilter = attribute.getDescrizioneControlloFilter();
	    	
	        Set<ReportControlloDto> giustificazioni = new LinkedHashSet<>();
	        giustificazioni.addAll(reportControlloService.getReportControlliByFilter(keyPianoOrganizzativo, uuid, codiceControlloFilter, descrizioneControlloFilter));
	        
			Map<String, Object> jasperReportParameters = new HashMap<>();
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_DATA_ELABORAZIONE, DateFormatUtils.format(System.currentTimeMillis(), GenericConstants.FORMAT_TIMESTAMP_DEFAULT));
	        
	        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

	        Map<String, Object> globalParameters = new HashMap<>();
	        globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_PATH, GenericConstants.PATH_JRXML_TEMPLATE_APP);
	        if (StringUtils.isNotEmpty(formato) && StringUtils.equalsIgnoreCase(formato, GenericConstants.FORMATO_PDF))
	        	globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_SOURCES, GenericConstants.PATH_JRXML_GIUSTIFICAZIONI_PDF);
	        else if (StringUtils.isNotEmpty(formato) && StringUtils.equalsIgnoreCase(formato, GenericConstants.FORMATO_XLSX))
	        	globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_SOURCES, GenericConstants.PATH_JRXML_GIUSTIFICAZIONI_EXCEL);
	        globalParameters.put(GlobalConstants.PARAMETER_EXPORTER_TYPE, formato);
	        globalParameters.put(GlobalConstants.PARAMETER_DATASOURCE, giustificazioni);
	        globalParameters.put(GlobalConstants.PARAMETER_OUTPUTSTREAM, byteArrayOutputStream);
	        
	        if (StringUtils.isNotEmpty(formato) && !Arrays.asList(new String[] {GenericConstants.FORMATO_PDF, GenericConstants.FORMATO_XLSX, GenericConstants.FORMATO_XLS}).contains(formato.toLowerCase()))
	        	throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_FORMATO_UNFOUND), new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_GIUSTIFICAZIONI + GenericConstants.FLAG_SLASH + uuid));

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