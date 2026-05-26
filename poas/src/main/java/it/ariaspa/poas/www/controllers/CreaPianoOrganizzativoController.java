package it.ariaspa.poas.www.controllers;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.commons.collections.CollectionUtils;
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
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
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
import it.ariaspa.poas.spring.dto.DocumentoEnteDto;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.ProcessoPianoOrganizzativoDto;
import it.ariaspa.poas.spring.dto.TempoDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IDocumentoService;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoService;
import it.ariaspa.poas.spring.services.IProcessoPianoOrganizzativoService;
import it.ariaspa.poas.spring.services.ITempoService;
import it.ariaspa.poas.www.attributes.CreaPianoOrganizzativoAttribute;
import it.ariaspa.poas.www.validators.CreaPianoOrganizzativoValidator;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_NUOVI})
public class CreaPianoOrganizzativoController {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
    private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private CreaPianoOrganizzativoValidator validator;
	@Autowired
	private ITempoService tempoService;
	@Autowired
	private IDocumentoService documentoService;
	@Autowired
	private IEnteService enteService;
	@Autowired
	private IPianoOrganizzativoService pianoOrganizzativoService;
	@Autowired
	private IProcessoPianoOrganizzativoService processoPianoOrganizzativoService;
	@Autowired
	private JasperReportProcess jasperReportProcess;

	@InitBinder
	protected void initBinder(WebDataBinder binder) {
		binder.setValidator(validator);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_STEP + SpringConstants.PATH_VARIABLE_STEP, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView step(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@Valid @ModelAttribute("attribute") CreaPianoOrganizzativoAttribute attribute, BindingResult bindingResult, ModelMap model,
			@PathVariable(name="step", required=true) Integer step, boolean hasError) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			Integer scelta = attribute.getScelta();
			String periodoDa = attribute.getPeriodoDa();
			String periodoA = attribute.getPeriodoA();
			String keyTempo = attribute.getKeyTempo();
			String dataInizioValidita = attribute.getDataInizioValidita();
			String dataFineValidita = attribute.getDataFineValidita();
			String dataInizioProtocollazione = attribute.getDataInizioProtocollazione();
			String dataFineProtocollazione = attribute.getDataFineProtocollazione();
			DocumentoEnteDto[] documentoEnti = attribute.getDocumentoEnti();
			Boolean flagPoasSemplificato = attribute.getFlagPoasSemplificato();
			
			logger.info("[LOG CREAZIONE PIANO] POAS Semplificato flaggato: " + (flagPoasSemplificato != null ? flagPoasSemplificato : "false") + " - Step: " + step + " - Scelta: " + scelta);
						// Se POAS semplificato è attivo, salta lo step 4 (date di protocollazione)
			if (flagPoasSemplificato != null && flagPoasSemplificato && step.compareTo(Integer.valueOf(4)) == 0 && !hasError) {
				logger.info("[LOG CREAZIONE PIANO] POAS Semplificato attivo: salto step 4 (date di protocollazione)");
				return step(authentication, attribute, bindingResult, model, step + 1, false);
			}
			Set<TempoDto> tempiDto = new LinkedHashSet<>();
			Set<DocumentoDto> documentiDto = new LinkedHashSet<>();
			Set<EnteDto> entiDto = new LinkedHashSet<>();
			
			if (step.compareTo(Integer.valueOf(2)) == 0) {
				if (bindingResult.hasErrors()) {
					model.addAttribute("stepError", true);
					if (CollectionUtils.isNotEmpty(bindingResult.getGlobalErrors()))
						model.addAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, messageSource.getMessage(bindingResult.getGlobalError().getCode(), bindingResult.getGlobalError().getArguments(), null));
					
					if (!hasError) return step(authentication, attribute, bindingResult, model, step-1, true);
				}
				
				if (scelta.compareTo(Integer.valueOf(2)) == 0) {
					tempiDto.addAll(tempoService.getTempi());
				}
			} else if (step.compareTo(Integer.valueOf(3)) == 0) {
				if (bindingResult.hasErrors()) {
					model.addAttribute("stepError", true);
					if (CollectionUtils.isNotEmpty(bindingResult.getGlobalErrors()))
						model.addAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, messageSource.getMessage(bindingResult.getGlobalError().getCode(), bindingResult.getGlobalError().getArguments(), null));
					
					if (!hasError) return step(authentication, attribute, bindingResult, model, step-1, true);
				}
			} else if (step.compareTo(Integer.valueOf(4)) == 0) {
				if (bindingResult.hasErrors()) {
					model.addAttribute("stepError", true);
					if (CollectionUtils.isNotEmpty(bindingResult.getGlobalErrors()))
						model.addAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, messageSource.getMessage(bindingResult.getGlobalError().getCode(), bindingResult.getGlobalError().getArguments(), null));
					
					if (!hasError) return step(authentication, attribute, bindingResult, model, scelta.compareTo(Integer.valueOf(1)) == 0 ? step-1 : step-2, true);
				}
			} else if (step.compareTo(Integer.valueOf(5)) == 0) {
				if (bindingResult.hasErrors()) {
					model.addAttribute("stepError", true);
					if (CollectionUtils.isNotEmpty(bindingResult.getGlobalErrors()))
						model.addAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, messageSource.getMessage(bindingResult.getGlobalError().getCode(), bindingResult.getGlobalError().getArguments(), null));
					
					if (!hasError) return step(authentication, attribute, bindingResult, model, step-1, true);
				}
				
				documentiDto.addAll(documentoService.getDocumentiValidi());
				
				if (scelta.compareTo(Integer.valueOf(1)) == 0) {
					entiDto.addAll(enteService.getEntiValidiByCriteria(Integer.valueOf(periodoDa), Integer.valueOf(periodoA)));
				} else if (scelta.compareTo(Integer.valueOf(2)) == 0) {
					entiDto.addAll(enteService.getEntiValidiByCriteria(keyTempo));
				}
			} else if (step.compareTo(Integer.valueOf(6)) == 0) {
				if (bindingResult.hasErrors()) {
					model.addAttribute("stepError", true);
					if (CollectionUtils.isNotEmpty(bindingResult.getGlobalErrors()))
						model.addAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, messageSource.getMessage(bindingResult.getGlobalError().getCode(), bindingResult.getGlobalError().getArguments(), null));
					
					if (!hasError) return step(authentication, attribute, bindingResult, model, step-1, true);
				}
				
				documentiDto.addAll(documentoService.getDocumentiValidi());
				
				if (scelta.compareTo(Integer.valueOf(1)) == 0) {
					entiDto.addAll(enteService.getEntiValidiByCriteria(Integer.valueOf(periodoDa), Integer.valueOf(periodoA)));
				} else if (scelta.compareTo(Integer.valueOf(2)) == 0) {
					tempiDto.addAll(tempoService.getTempi());
					entiDto.addAll(enteService.getEntiValidiByCriteria(keyTempo));
				}
			} else if (step.compareTo(Integer.valueOf(7)) == 0) {
				UtenteViewDto utenteViewDto = (UtenteViewDto) authentication.getPrincipal();
				String codiceProcesso = UUID.randomUUID().toString();
				
				Long result = pianoOrganizzativoService.insert(scelta, StringUtils.isNotEmpty(periodoDa) ? Integer.valueOf(periodoDa) : null, StringUtils.isNotEmpty(periodoA) ? Integer.valueOf(periodoA) : null, keyTempo, dataInizioValidita, dataFineValidita, dataInizioProtocollazione, dataFineProtocollazione, flagPoasSemplificato ? "Y" : "N", Arrays.asList(documentoEnti), codiceProcesso, utenteViewDto.getUsername());
				if (result.compareTo(Long.valueOf(0))>=0) {
					Set<ProcessoPianoOrganizzativoDto> esecuzioniDto = processoPianoOrganizzativoService.getDati(codiceProcesso);
					
					model.addAttribute("esecuzioni", esecuzioniDto);
					model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_EXPORT, new String[] {StringUtils.join(request.getContextPath(), SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_NUOVI, SpringConstants.REQUEST_MAPPING_EXPORT, GenericConstants.FLAG_SLASH + GenericConstants.FORMATO_XLSX, GenericConstants.FLAG_SLASH + codiceProcesso), environment.getProperty(PropertyConstants.PROPERTY_LABEL_DETTAGLIO)}, null));
					model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
				} else throw new ApplicationException(messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_ERROR_CREATE_PIANO_ORGANIZZATIVO, null, null));
			}
			
			model.addAttribute("tempi", tempiDto);
			model.addAttribute("documenti", documentiDto);
			model.addAttribute("enti", entiDto);
			model.addAttribute("attribute", attribute);
			model.addAttribute("step", step);
			
			logger.info("FINE EXECUTE " + getClass().getName());
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_PIANO_ORGANIZZATIVO_STEP + step, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_EXPORT + "/{formato}/{uuid}", method=RequestMethod.POST)
	public ResponseEntity<InputStreamResource> export(@PathVariable("formato") String formato, @PathVariable("uuid") String uuid) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			File file = new File(StringUtils.join(GenericConstants.FILE_REPORT_CREA_PIANO_ORGANIZZATIVO, GenericConstants.FLAG_UNDERSCORE, DateFormatUtils.format(System.currentTimeMillis(), GenericConstants.FORMAT_TIMESTAMP_FILENAME), GenericConstants.FILE_EXTENSION_XLSX));
			Set<ProcessoPianoOrganizzativoDto> esecuzioni = processoPianoOrganizzativoService.getDati(uuid);
			
			Map<String, Object> jasperReportParameters = new HashMap<>();
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_DATA_ELABORAZIONE, DateFormatUtils.format(System.currentTimeMillis(), GenericConstants.FORMAT_TIMESTAMP_DEFAULT));
	        
	        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

	        Map<String, Object> globalParameters = new HashMap<>();
	        globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_PATH, GenericConstants.PATH_JRXML_TEMPLATE_APP);
	        globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_SOURCES, GenericConstants.PATH_JRXML_NUOVI_PIANI_ORGANIZZATIVI);
	        globalParameters.put(GlobalConstants.PARAMETER_EXPORTER_TYPE, formato);
	        globalParameters.put(GlobalConstants.PARAMETER_DATASOURCE, esecuzioni);
	        globalParameters.put(GlobalConstants.PARAMETER_OUTPUTSTREAM, byteArrayOutputStream);
	        
	        if (StringUtils.isNotEmpty(formato) && !Arrays.asList(new String[] {GenericConstants.FORMATO_XLSX, GenericConstants.FORMATO_XLS}).contains(formato.toLowerCase()))
	        	throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_FORMATO_UNFOUND), new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_PIANI_ORGANIZZATIVI));

	        Integer result = jasperReportProcess.execute(globalParameters, jasperReportParameters);
			if (result.compareTo(Integer.valueOf(0)) < 0) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTO_GENERATE));

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
			headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + file.getName() + ";");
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