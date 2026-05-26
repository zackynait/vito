package it.ariaspa.poas.www.controllers;

import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.time.DateUtils;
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
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import it.ariaspa.poas.app.components.executors.EmailExecutor;
import it.ariaspa.poas.app.components.extras.edma.EdmaClient;
import it.ariaspa.poas.app.components.extras.edma.MittenteProtocollo;
import it.ariaspa.poas.app.components.extras.jasper.JasperReportProcess;
import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.GlobalConstants;
import it.ariaspa.poas.app.generals.constants.JasperReportParameterConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.spring.dto.ConfigDto;
import it.ariaspa.poas.spring.dto.MonitoraggioControlloViewDto;
import it.ariaspa.poas.spring.dto.NotificaDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDocumentoDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoProtocolloDto;
import it.ariaspa.poas.spring.dto.ReportControlloDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IMonitoraggioControlloViewService;
import it.ariaspa.poas.spring.services.INotificaService;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoDocumentoService;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoProtocolloService;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoService;
import it.ariaspa.poas.spring.services.IReportControlloService;
import it.ariaspa.poas.www.attributes.ControlloAttribute;
import it.lispa.edma.documenti.po.DocumentoFile;
import it.ariaspa.poas.model.dao.IPianoOrganizzativoDao;
import it.ariaspa.poas.spring.services.IConfigService;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_CONTROLLI})
public class ControlloController {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
	private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private IMonitoraggioControlloViewService monitoraggioControlloViewService;
	@Autowired
	private IPianoOrganizzativoService pianoOrganizzativoService;
	@Autowired
	private IPianoOrganizzativoDocumentoService pianoOrganizzativoDocumentoService;
	@Autowired
	private IReportControlloService reportControlloService;
	@Autowired
	private IPianoOrganizzativoProtocolloService pianoOrganizzativoProtocolloService;
	@Autowired
	private INotificaService notificaService;
	@Autowired
	private EmailExecutor emailExecutor;
	@Autowired
	private JasperReportProcess jasperReportProcess;
	@Autowired
	private IPianoOrganizzativoDao pianoOrganizzativoDao;
	@Autowired
	private IConfigService configService;

	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_PAGING_LOAD, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@ModelAttribute("attribute") ControlloAttribute attribute, ModelMap model, 
			@RequestParam(name="currentPage", required=false, defaultValue="1") Long currentPage) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);

			Set<MonitoraggioControlloViewDto> controlliDto = new LinkedHashSet<>();
			Long totalRecords = Long.valueOf(0);
			
			if (StringUtils.isNotEmpty(keyPianoOrganizzativo)) {
				controlliDto.addAll(monitoraggioControlloViewService.getMonitoraggioControlli(keyPianoOrganizzativo, currentPage));
				totalRecords = monitoraggioControlloViewService.getMonitoraggioControlliCount(keyPianoOrganizzativo);
 			}
			
			model.addAttribute("controlli", controlliDto);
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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_CONTROLLI, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_MANAGE, method={RequestMethod.POST})
	public ModelAndView manage(@CurrentSecurityContext(expression="authentication") Authentication authentication, @ModelAttribute("attribute") ControlloAttribute attribute, ModelMap model) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());

			String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
			UtenteViewDto utenteViewDto = (UtenteViewDto) authentication.getPrincipal();
			
			String codiceProcesso = UUID.randomUUID().toString();
			logger.info("[LOG CONFERMA PIANO ORGANIZZATIVO] Inizio controllo - Key Piano: " + keyPianoOrganizzativo + ", Codice Processo: " + codiceProcesso + ", Utente: " + utenteViewDto.getUsername());
			
			Long result = pianoOrganizzativoService.controlPianoOrganizzativo(keyPianoOrganizzativo, codiceProcesso, utenteViewDto.getUsername());
			
			logger.info("[LOG CONFERMA PIANO ORGANIZZATIVO] Risultato controllo: " + result + " per Key Piano: " + keyPianoOrganizzativo + ", Codice Processo: " + codiceProcesso);

			if (result.compareTo(Long.valueOf(0)) >= 0) {
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_VERIFY_PIANO_ORGANIZZATIVO, null, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else {
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_ERROR_VERIFY_PIANO_ORGANIZZATIVO, null, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_CONTROLLI, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_PROTOCOL, method={RequestMethod.POST})
	public ModelAndView protocol(@CurrentSecurityContext(expression="authentication") Authentication authentication, ModelMap model) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
			PianoOrganizzativoDto pianoOrganizzativoDto = pianoOrganizzativoService.getPianoOrganizzativoByKey(keyPianoOrganizzativo);

			Long result_NumeroProtocollazioniEseguite = pianoOrganizzativoProtocolloService.getProtocolliByKeyPianoOrgnanizzativoCount(keyPianoOrganizzativo);
			if (result_NumeroProtocollazioniEseguite.compareTo(Long.valueOf(0)) > 0) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTI_PROTOCOLLATI_COUNT));
			
			Long result_NumeroDocumentiDaGenerareAssenti = pianoOrganizzativoDocumentoService.getPianoOrganizzativoDocumentiAssentiCount(keyPianoOrganizzativo);
			if (result_NumeroDocumentiDaGenerareAssenti.compareTo(Long.valueOf(0)) > 0) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTI_ASSENTI_COUNT));

			HashMap<String, Timestamp> result_CoerenzaDateDocumentiGenerati = pianoOrganizzativoDocumentoService.getCoerenzaDocumentiGenerati(keyPianoOrganizzativo);
			if (Objects.nonNull(result_CoerenzaDateDocumentiGenerati.get("dataMinimaGenerazioneDocumento")) && (DateUtils.isSameInstant(result_CoerenzaDateDocumentiGenerati.get("dataMinimaGenerazioneDocumento"), result_CoerenzaDateDocumentiGenerati.get("dataUltimaModifica")) || result_CoerenzaDateDocumentiGenerati.get("dataMinimaGenerazioneDocumento").before(result_CoerenzaDateDocumentiGenerati.get("dataUltimaModifica"))))
				throw new ApplicationException(messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTI_INCONSISTENT, new String[] {DateFormatUtils.format(result_CoerenzaDateDocumentiGenerati.get("dataUltimaModifica"), GenericConstants.FORMAT_TIMESTAMP_DEFAULT)  }, null));
			
			String periodo = pianoOrganizzativoDto.getTempo().getDescrizione();
			String versione = pianoOrganizzativoDto.getVersione().getValore();
			String codiceEnte = pianoOrganizzativoDto.getEnte().getCodice();
			String descrizioneEnte = pianoOrganizzativoDto.getEnte().getDescrizione();
			
			Set<PianoOrganizzativoDocumentoDto> pianoOrganizzativoDocumentiDto = pianoOrganizzativoDocumentoService.getPianoOrganizzativoDocumentiDaProtocollare(keyPianoOrganizzativo);
			if (CollectionUtils.isNotEmpty(pianoOrganizzativoDocumentiDto)) {
				UtenteViewDto utenteViewDto = (UtenteViewDto) authentication.getPrincipal();
				String uuidProcesso = UUID.randomUUID().toString();
				List<File> directorySources = new ArrayList<>();
				
				Iterator<PianoOrganizzativoDocumentoDto> itPianoOrganizzativoDocumentiDto = pianoOrganizzativoDocumentiDto.iterator();
				while (itPianoOrganizzativoDocumentiDto.hasNext()) {
					PianoOrganizzativoDocumentoDto pianoOrganizzativoDocumentoDto = itPianoOrganizzativoDocumentiDto.next();
					String uuidDocumentoDaProtocollare = pianoOrganizzativoDocumentoDto.getUuidProcesso();
					
					File directorySource = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_DA_PROTOCOLLARE), uuidDocumentoDaProtocollare));
					directorySources.add(directorySource);
				}
				
				File directoryDestination = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_DOCUMENTI_PROTOCOLLATI), uuidProcesso));
				it.ariaspa.poas.app.generals.utils.FileUtils.createFileZip(directorySources, directoryDestination, StringUtils.join(uuidProcesso, GenericConstants.FILE_EXTENSION_ZIP));
				
				String edmaEnabled = environment.getProperty(PropertyConstants.PROPERTY_EDMA_ENABLED);
				if (Boolean.valueOf(edmaEnabled).compareTo(Boolean.TRUE) == 0) {
					logger.info("Fase di protocollazione (" + periodo + ", " + versione + ", " + codiceEnte + ") avviata...");
					
					EdmaClient edmaClient = null;
					try {
						String edmaHost = environment.getProperty(PropertyConstants.PROPERTY_EDMA_HOST);
						String edmaPort = environment.getProperty(PropertyConstants.PROPERTY_EDMA_PORT);
						String edmaPath = environment.getProperty(PropertyConstants.PROPERTY_EDMA_PATH);
						String edmaUsername = environment.getProperty(PropertyConstants.PROPERTY_EDMA_USERNAME);
						String edmaPassword = environment.getProperty(PropertyConstants.PROPERTY_EDMA_PASSWORD);
						String edmaCodiceMetaDocumento = environment.getProperty(PropertyConstants.PROPERTY_EDMA_CODICE_METADOCUMENTO);
						
						edmaClient = new EdmaClient(edmaHost, Integer.parseInt(edmaPort), edmaPath, edmaUsername, edmaPassword, edmaCodiceMetaDocumento);
					} catch (Throwable exception) {
						logger.error(ExceptionUtils.getStackTrace(exception));
						throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_EDMA_CONNESSIONE));
					}
					
					DocumentoFile documentoProtocollato = null;
					try {
						String mittente = messageSource.getMessage(PropertyConstants.PROPERTY_LABEL_EDMA_MITTENTE, new String[] {StringUtils.join(codiceEnte, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneEnte)}, null);
						String oggetto = messageSource.getMessage(PropertyConstants.PROPERTY_LABEL_EDMA_OGGETTO, new String[] {periodo, versione, codiceEnte}, null);
						String[] destinatari = StringUtils.split(environment.getProperty(PropertyConstants.PROPERTY_EDMA_DESTINATARI), GenericConstants.FLAG_COMMA);
						
						File file = new File(StringUtils.join(directoryDestination, File.separator, uuidProcesso, GenericConstants.FILE_EXTENSION_ZIP));
						Integer idDocumentoEdma = edmaClient.creaDocumentoFile(oggetto, file);
						
						Vector<Object[]> destinatariEdma = new Vector<Object[]>();
						for (int countDestinatario=0; countDestinatario<destinatari.length; countDestinatario++) {
							destinatariEdma.add(new Object[] {destinatari[countDestinatario], Boolean.TRUE});
						}
						
						documentoProtocollato = edmaClient.protocollaDocumentoFile(Integer.valueOf(idDocumentoEdma), new MittenteProtocollo(mittente), oggetto, destinatariEdma, Boolean.TRUE);
						
						PianoOrganizzativoProtocolloDto pianoOrganizzativoProtocolloDto = new PianoOrganizzativoProtocolloDto();
						pianoOrganizzativoProtocolloDto.setKey(UUID.randomUUID().toString());
						pianoOrganizzativoProtocolloDto.setPianoOrganizzativo(pianoOrganizzativoDto);
						pianoOrganizzativoProtocolloDto.setCodiceProcesso(uuidProcesso);
						pianoOrganizzativoProtocolloDto.setNumeroProtocollo(documentoProtocollato.getStringSegnatura());
						pianoOrganizzativoProtocolloDto.setDataEsecuzione(new Timestamp(documentoProtocollato.getDataProtocollazione().getTime()));
						pianoOrganizzativoProtocolloDto.setUtenteEsecutore(utenteViewDto.getUsername());
						
						pianoOrganizzativoProtocolloService.insert(pianoOrganizzativoProtocolloDto);
					} catch (Exception exception) {
						logger.error(ExceptionUtils.getStackTrace(exception));
						throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_EDMA_PROTOCOLLAZIONE));
					}
					
					Document document = new Document();
					try {
						FileUtils.forceMkdir(new File(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_RICEVUTE_DI_PROTOCOLLAZIONE), uuidProcesso));
						PdfWriter.getInstance(document, new FileOutputStream(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_RICEVUTE_DI_PROTOCOLLAZIONE), uuidProcesso, File.separator, codiceEnte, GenericConstants.FLAG_UNDERSCORE, periodo, GenericConstants.FLAG_UNDERSCORE, versione, GenericConstants.FLAG_UNDERSCORE, GenericConstants.FILE_RICEVUTA_PROTOCOLLAZIONE, GenericConstants.FILE_EXTENSION_PDF)));
						
						document.open();
						
						Font fontTitle = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, Color.BLACK);
						Font fontHeaderTable = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Color.BLACK);
						Font fontBodyTable = FontFactory.getFont(FontFactory.HELVETICA, 12, Color.BLACK);
						
						Paragraph paragraphTitle = new Paragraph(AttributeConstants.RICEVUTA_PROTOCOLLAZIONE_TITLE, fontTitle);
						paragraphTitle.setAlignment(Element.ALIGN_CENTER);
						
						PdfPTable table = new PdfPTable(2);
						table.getDefaultCell().setBorder(0);
						table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_LEFT);
						table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
						
						table.addCell(new Phrase(AttributeConstants.RICEVUTA_PROTOCOLLAZIONE_UTENTE, fontHeaderTable));
						table.addCell(new Phrase(utenteViewDto.getUsername(), fontBodyTable));
						
						table.addCell(new Phrase(AttributeConstants.RICEVUTA_PROTOCOLLAZIONE_PERIODO, fontHeaderTable));
						table.addCell(new Phrase(periodo, fontBodyTable));
						
						table.addCell(new Phrase(AttributeConstants.RICEVUTA_PROTOCOLLAZIONE_VERSIONE, fontHeaderTable));
						table.addCell(new Phrase(versione, fontBodyTable));
						
						table.addCell(new Phrase(AttributeConstants.RICEVUTA_PROTOCOLLAZIONE_ENTE, fontHeaderTable));
						table.addCell(new Phrase(StringUtils.join(codiceEnte, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneEnte), fontBodyTable));
						
						table.addCell(new Phrase(AttributeConstants.RICEVUTA_PROTOCOLLAZIONE_NUMERO_PROTOCOLLO, fontHeaderTable));
						table.addCell(new Phrase(documentoProtocollato.getStringSegnatura(), fontBodyTable));
						
						table.addCell(new Phrase(AttributeConstants.RICEVUTA_PROTOCOLLAZIONE_DATA_PROTOCOLLO, fontHeaderTable));
						table.addCell(new Phrase(DateFormatUtils.format(documentoProtocollato.getDataProtocollazione(), GenericConstants.FORMAT_TIMESTAMP_DEFAULT), fontBodyTable));
						
						Paragraph paragraphBody = new Paragraph();
						paragraphBody.setSpacingBefore(5);
						paragraphBody.setAlignment(Element.ALIGN_LEFT);
						paragraphBody.add(table);
						
						document.add(paragraphTitle);
						document.add(paragraphBody);
					} catch (Exception exception) {
						logger.error(ExceptionUtils.getStackTrace(exception));
						throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_EDMA_RICEVUTA_PROTOCOLLAZIONE));
					} finally {
						document.close();
					}
					
					NotificaDto notificaDto = notificaService.getNotificaByCodiceTrascodificato(ConfigConstants.CONFIG_CODICE_NOTIFICA_PROTOCOLLAZIONE);
					if (Objects.nonNull(notificaDto) && StringUtils.equals(notificaDto.getFlagAttivo(), GenericConstants.FLAG_Y)) {
						String mittente = notificaDto.getMittente();
						String[] destinatari = StringUtils.split(notificaDto.getDestinatari(), GenericConstants.FLAG_SEMICOLON);
						String[] destinatariCC = StringUtils.split(notificaDto.getDestinatariCC(), GenericConstants.FLAG_SEMICOLON);
						String[] destinatariCCN = StringUtils.split(notificaDto.getDestinatariCCN(), GenericConstants.FLAG_SEMICOLON);
						String oggetto = StringUtils.replaceEach(notificaDto.getOggetto(), new String[] {"<ENTE>"}, new String[] {StringUtils.join(codiceEnte, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneEnte)});
						String testo = StringUtils.replaceEach(notificaDto.getTesto(), new String[] {"<ENTE>", "<PERIODO>", "<VERSIONE>", "<NUMERO_PROTOCOLLO>", "<DATA_PROTOCOLLAZIONE>"}, new String[] {StringUtils.join(codiceEnte, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneEnte), periodo, versione, documentoProtocollato.getStringSegnatura(), DateFormatUtils.format(documentoProtocollato.getDataProtocollazione(), GenericConstants.FORMAT_TIMESTAMP_DEFAULT)});
						
						emailExecutor.send(mittente, destinatari, destinatariCC, destinatariCCN, oggetto, testo);
					}

					model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_PROTOCOLLA_PIANO_ORGANIZZATIVO, null, null));
					model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
					
					logger.info("Fase di protocollazione (" + periodo + ", " + versione + ", " + codiceEnte + ") terminata con successo.");
				} else {
					model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_PROTOCOLLA_PIANO_ORGANIZZATIVO_DISABLED, null, null));
					model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_WARNING);
					
					logger.info("Fase di protocollazione disabilitata, verificare le configurazioni necessarie.");
				}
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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_CONTROLLI, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_EXPORT + SpringConstants.PATH_VARIABLE_FORMATO + SpringConstants.PATH_VARIABLE_UUID, method=RequestMethod.GET)
	public ResponseEntity<InputStreamResource> export(@PathVariable("formato") String formato, @PathVariable("uuid") String uuid) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
			PianoOrganizzativoDto pianoOrganizzativoDto = pianoOrganizzativoService.getPianoOrganizzativoByKey(keyPianoOrganizzativo);

			String codiceEnte = pianoOrganizzativoDto.getEnte().getCodice();
			String fileName = StringUtils.join(GenericConstants.FILE_CONTROLLI, GenericConstants.FLAG_UNDERSCORE, codiceEnte, GenericConstants.FLAG_UNDERSCORE, DateFormatUtils.format(System.currentTimeMillis(), GenericConstants.FORMAT_TIMESTAMP_FILENAME), GenericConstants.FLAG_POINT, StringUtils.lowerCase(formato));
			
	        Set<ReportControlloDto> controlli = new LinkedHashSet<>();
			controlli.addAll(reportControlloService.getReportControlliByFilter(keyPianoOrganizzativo, uuid, StringUtils.EMPTY, StringUtils.EMPTY));
			
			Map<String, Object> jasperReportParameters = new HashMap<>();
	        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_DATA_ELABORAZIONE, DateFormatUtils.format(System.currentTimeMillis(), GenericConstants.FORMAT_TIMESTAMP_DEFAULT));
	        
	        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

	        Map<String, Object> globalParameters = new HashMap<>();
	        globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_PATH, GenericConstants.PATH_JRXML_TEMPLATE_APP);
	        if (StringUtils.isNotEmpty(formato) && StringUtils.equalsIgnoreCase(formato, GenericConstants.FORMATO_PDF))
	        	globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_SOURCES, GenericConstants.PATH_JRXML_CONTROLLI_PDF);
	        else if (StringUtils.isNotEmpty(formato) && StringUtils.equalsIgnoreCase(formato, GenericConstants.FORMATO_XLSX))
	        	globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_SOURCES, GenericConstants.PATH_JRXML_CONTROLLI_EXCEL);
	        globalParameters.put(GlobalConstants.PARAMETER_EXPORTER_TYPE, formato);
	        globalParameters.put(GlobalConstants.PARAMETER_DATASOURCE, controlli);
	        globalParameters.put(GlobalConstants.PARAMETER_OUTPUTSTREAM, byteArrayOutputStream);
	        
	        if (StringUtils.isNotEmpty(formato) && !Arrays.asList(new String[] {GenericConstants.FORMATO_PDF, GenericConstants.FORMATO_XLSX, GenericConstants.FORMATO_XLS}).contains(formato.toLowerCase()))
	        	throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_FORMATO_UNFOUND), new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_CONTROLLI));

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