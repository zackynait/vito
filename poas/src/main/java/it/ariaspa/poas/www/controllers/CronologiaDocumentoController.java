package it.ariaspa.poas.www.controllers;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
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
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.MonitoraggioProtocolloViewDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDto;
import it.ariaspa.poas.spring.dto.ReportControlloDto;
import it.ariaspa.poas.spring.dto.StatoControlloDto;
import it.ariaspa.poas.spring.dto.StatoDto;
import it.ariaspa.poas.spring.dto.TempoDto;
import it.ariaspa.poas.spring.dto.TipologiaEnteDto;
import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.dto.VersioneDto;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.IMonitoraggioProtocolloViewService;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoService;
import it.ariaspa.poas.spring.services.IReportControlloService;
import it.ariaspa.poas.spring.services.IStatoControlloService;
import it.ariaspa.poas.spring.services.IStatoService;
import it.ariaspa.poas.spring.services.ITempoService;
import it.ariaspa.poas.spring.services.ITipologiaEnteService;
import it.ariaspa.poas.spring.services.IVersioneService;
import it.ariaspa.poas.www.attributes.CronologiaDocumentoAttribute;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_CRONOLOGIA_DOCUMENTI})
public class CronologiaDocumentoController {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
	private Environment environment;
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
	private IPianoOrganizzativoService pianoOrganizzativoService;
	@Autowired
	private IReportControlloService reportControlloService;
	@Autowired
	private IMonitoraggioProtocolloViewService monitoraggioProtocolloViewService;
	@Autowired
	private JasperReportProcess jasperReportProcess;
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_PAGING_LOAD, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@ModelAttribute("attribute") CronologiaDocumentoAttribute attribute, ModelMap model,
			@RequestParam(name="currentPage", required=false, defaultValue="1") Long currentPage) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String keyTempoFilter = attribute.getKeyTempoFilter();
			String keyVersioneFilter = attribute.getKeyVersioneFilter();
			String keyTipologiaEnteFilter = attribute.getKeyTipologiaEnteFilter();
			String keyEnteFilter = attribute.getKeyEnteFilter();
			String keyStatoFilter = attribute.getKeyStatoFilter();
			String keyStatoControlloFilter = attribute.getKeyStatoControlloFilter();
			
			Set<TempoDto> tempiDto = tempoService.getTempi();
			Set<VersioneDto> versioniDto = versioneService.getVersioni();
			Set<TipologiaEnteDto> tipologieEntiDto = new LinkedHashSet<>();
			Set<EnteDto> entiDto = new LinkedHashSet<>();
			Set<StatoDto> statiDto = new LinkedHashSet<>();
			Set<StatoControlloDto> statiControlliDto = new LinkedHashSet<>();
			Set<MonitoraggioProtocolloViewDto> monitoraggioProtocolliDto = new LinkedHashSet<>();
			Long totalRecords = Long.valueOf(0);
			
			Optional<UtenteRuoloViewDto> utenteRuoloViewAttivoDto = ((UtenteViewDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUtenteRuoli().stream().filter(utenteRuoloViewDto -> utenteRuoloViewDto.getFlagAttivo().compareTo(Boolean.TRUE) == 0).findAny();

			String codiceTipologiaRuoloTrascodificato = utenteRuoloViewAttivoDto.get().getRuolo().getTipologiaRuolo().getConfig().getCodice();
			if (StringUtils.isNotEmpty(codiceTipologiaRuoloTrascodificato) && ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI.contains(codiceTipologiaRuoloTrascodificato)) {
				tipologieEntiDto.addAll(tipologiaEnteService.getTipologieEnti());
				entiDto.addAll(enteService.getEnti());
			} else if (StringUtils.isNotEmpty(codiceTipologiaRuoloTrascodificato) && ConfigConstants.CONFIG_RUOLI_UTENTI.contains(codiceTipologiaRuoloTrascodificato)) {
				TipologiaEnteDto tipologiaEnteDto = new TipologiaEnteDto();
				tipologiaEnteDto.setKey(utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo().getTipologiaEnte().getKey());
				tipologiaEnteDto.setDescrizione(utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo().getTipologiaEnte().getDescrizione());
			
				EnteDto enteDto = new EnteDto();
				enteDto.setKey(utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo().getKey());
				enteDto.setDescrizioneEstesa(StringUtils.join(utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo().getCodice(), GenericConstants.FLAG_CONCATENE_MINUS, utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo().getDescrizione()));

				tipologieEntiDto.addAll(Collections.singleton(tipologiaEnteDto));
				entiDto.addAll(Collections.singleton(enteDto));
				
				attribute.setKeyTipologiaEnteFilter(utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo().getTipologiaEnte().getKey());
				attribute.setKeyEnteFilter(utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo().getKey());

				keyTipologiaEnteFilter = utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo().getTipologiaEnte().getKey();
				keyEnteFilter = utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo().getKey();
			}
			
			statiDto.addAll(statoService.getStati());
			statiControlliDto.addAll(statoControlloService.getStati());

			monitoraggioProtocolliDto.addAll(monitoraggioProtocolloViewService.getMonitoraggioProtocolliByFiltri(keyTempoFilter, keyVersioneFilter, keyTipologiaEnteFilter, keyEnteFilter, keyStatoFilter, keyStatoControlloFilter, currentPage));
			totalRecords = monitoraggioProtocolloViewService.getMonitoraggioProtocolliByFiltriCount(keyTempoFilter, keyVersioneFilter, keyTipologiaEnteFilter, keyEnteFilter, keyStatoFilter, keyStatoControlloFilter);
			
			model.addAttribute("tempi", tempiDto);
			model.addAttribute("versioni", versioniDto);
			model.addAttribute("tipologieEnti", tipologieEntiDto);
			model.addAttribute("enti", entiDto);
			model.addAttribute("stati", statiDto);
			model.addAttribute("statiControlli", statiControlliDto);
			model.addAttribute("monitoraggioProtocolli", monitoraggioProtocolliDto);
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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_CRONOLOGIA_DOCUMENTI, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_EXPORT + SpringConstants.PATH_VARIABLE_FORMATO + SpringConstants.PATH_VARIABLE_UUID_PIANO_ORGANIZZATIVO + SpringConstants.PATH_VARIABLE_UUID_CONTROLLO, method={RequestMethod.GET})
	public ResponseEntity<InputStreamResource> export(@PathVariable("formato") String formato, @PathVariable("uuid-piano-organizzativo") String uuidPianoOrganizzativo, @PathVariable("uuid-controllo") String uuidControllo) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			PianoOrganizzativoDto pianoOrganizzativoDto = pianoOrganizzativoService.getPianoOrganizzativoByKey(uuidPianoOrganizzativo);
			
			String codiceEnte = pianoOrganizzativoDto.getEnte().getCodice();
			String fileName = StringUtils.join(GenericConstants.FILE_CONTROLLI, GenericConstants.FLAG_UNDERSCORE, codiceEnte, GenericConstants.FLAG_UNDERSCORE, DateFormatUtils.format(System.currentTimeMillis(), GenericConstants.FORMAT_TIMESTAMP_FILENAME), GenericConstants.FLAG_POINT, StringUtils.lowerCase(formato));
			
	        Set<ReportControlloDto> controlli = new LinkedHashSet<>();
			controlli.addAll(reportControlloService.getReportControlliByFilter(pianoOrganizzativoDto.getKey(), uuidControllo, StringUtils.EMPTY, StringUtils.EMPTY));
			
	        Map<String, Object> jasperReportParameters = new HashMap<>();
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_DATA_ELABORAZIONE, DateFormatUtils.format(System.currentTimeMillis(), GenericConstants.FORMAT_TIMESTAMP_DEFAULT));
	        
	        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
			
	        Map<String, Object> globalParameters = new HashMap<>();
	        globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_PATH, GenericConstants.PATH_JRXML_TEMPLATE_APP);
	        globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_SOURCES, GenericConstants.PATH_JRXML_CONTROLLI_EXCEL);
	        globalParameters.put(GlobalConstants.PARAMETER_EXPORTER_TYPE, formato);
	        globalParameters.put(GlobalConstants.PARAMETER_DATASOURCE, controlli);
	        globalParameters.put(GlobalConstants.PARAMETER_OUTPUTSTREAM, byteArrayOutputStream);
	        
	        if (StringUtils.isNotEmpty(formato) && !Arrays.asList(new String[] {GenericConstants.FORMATO_XLSX}).contains(formato.toLowerCase()))
	        	throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_FORMATO_UNFOUND), new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_CRONOLOGIA_DOCUMENTI));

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