package it.ariaspa.poas.www.controllers;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.sql.Timestamp;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import it.ariaspa.poas.app.components.executors.DocumentExecutor;
import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.spring.dto.ConfigDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDocumentoDto;
import it.ariaspa.poas.spring.dto.StatoDocumentoDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IConfigService;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoDocumentoService;
import it.ariaspa.poas.www.attributes.ModuloAttribute;
import it.ariaspa.poas.www.validators.ModuloValidator;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_MODULI})
public class ModuloController {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private ModuloValidator validator;
	@Autowired
	private IConfigService configService;
	@Autowired
	private IPianoOrganizzativoDocumentoService pianoOrganizzativoDocumentoService;
	@Autowired
	private DocumentExecutor documentExecutor;
	
	@InitBinder
	protected void initBinder(WebDataBinder binder) {
		binder.setValidator(validator);
	}
	
	@RequestMapping(
		value={
			SpringConstants.PATH_VARIABLE_TYPE + SpringConstants.REQUEST_MAPPING_PAGING_LOAD, 
			SpringConstants.PATH_VARIABLE_TYPE + SpringConstants.REQUEST_MAPPING_PAGING_LOAD
		},
		method={RequestMethod.GET, RequestMethod.POST}
	)
	public ModelAndView load(@ModelAttribute("attribute") ModuloAttribute attribute, ModelMap model, @PathVariable("type") String type, @RequestParam(name="currentPage", required=false, defaultValue="1") Long currentPage) throws Exception {
		try {
			String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);

			Set<PianoOrganizzativoDocumentoDto> pianoOrganizzativoDocumentiDto = new LinkedHashSet<>();
			if (StringUtils.isNotEmpty(keyPianoOrganizzativo)) {
				if (StringUtils.equals(type, GenericConstants.TYPE_MODULO_DA_PROTOCOLLARE)) {
					ConfigDto configTipologiaDocumento = configService.getConfigByCodice(ConfigConstants.CONFIG_CODICE_TIPO_DOCUMENTO_MOD_PROTOCOLLAZIONE);
					pianoOrganizzativoDocumentiDto.addAll(pianoOrganizzativoDocumentoService.getPianoOrganizzativoDocumenti(keyPianoOrganizzativo, configTipologiaDocumento.getCodiceRiferimento()));
				} else if (StringUtils.equals(type, GenericConstants.TYPE_MODULO_DI_QUALITA)) {
					ConfigDto configTipologiaDocumento = configService.getConfigByCodice(ConfigConstants.CONFIG_CODICE_TIPO_DOCUMENTO_MOD_QUALITA);
					pianoOrganizzativoDocumentiDto.addAll(pianoOrganizzativoDocumentoService.getPianoOrganizzativoDocumenti(keyPianoOrganizzativo, configTipologiaDocumento.getCodiceRiferimento()));
				} else if (StringUtils.equals(type, GenericConstants.TYPE_MODULO_PER_ACCREDITAMENTO)) {
					ConfigDto configTipologiaDocumento = configService.getConfigByCodice(ConfigConstants.CONFIG_CODICE_TIPO_DOCUMENTO_MOD_ACCR);
					pianoOrganizzativoDocumentiDto.addAll(pianoOrganizzativoDocumentoService.getPianoOrganizzativoDocumenti(keyPianoOrganizzativo, configTipologiaDocumento.getCodiceRiferimento()));
				}
 			}
			
			model.addAttribute("pianoOrganizzativoDocumenti", pianoOrganizzativoDocumentiDto);
			model.addAttribute(AttributeConstants.ATTRIBUTE_CURRENT_TYPE, type);
			model.addAttribute(AttributeConstants.ATTRIBUTE_CURRENT_TOTAL_RECORDS, 0L);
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
		
		if (StringUtils.equals(type, GenericConstants.TYPE_MODULO_DA_PROTOCOLLARE)) return new ModelAndView(SpringConstants.MODEL_VIEW_MODULI_DA_PROTOCOLLARE, model);
		else if (StringUtils.equals(type, GenericConstants.TYPE_MODULO_DI_QUALITA)) return new ModelAndView(SpringConstants.MODEL_VIEW_MODULI_DI_QUALITA, model);
		else if (StringUtils.equals(type, GenericConstants.TYPE_MODULO_PER_ACCREDITAMENTO)) return new ModelAndView(SpringConstants.MODEL_VIEW_MODULI_PER_ACCREDITAMENTO, model);
		else return new ModelAndView(SpringConstants.MODEL_VIEW_ERROR);
	}
	
	@RequestMapping(value=SpringConstants.PATH_VARIABLE_TYPE + SpringConstants.REQUEST_MAPPING_MANAGE, method={RequestMethod.POST})
	public ModelAndView manage(@ModelAttribute("attribute") ModuloAttribute attribute, ModelMap model, @PathVariable("type") String type) throws Exception {
		try {
			String key = attribute.getKey();
			
			PianoOrganizzativoDocumentoDto pianoOrganizzativoDocumentoDto = pianoOrganizzativoDocumentoService.getPianoOrganizzativoDocumentoByKey(key);
			if (Objects.nonNull(pianoOrganizzativoDocumentoDto)) {
				String uuidProcesso = pianoOrganizzativoDocumentoDto.getUuidProcesso();
				
				if (StringUtils.equals(type, GenericConstants.TYPE_MODULO_DA_PROTOCOLLARE) || StringUtils.equals(type, GenericConstants.TYPE_MODULO_DI_QUALITA)) {
					if (StringUtils.isNotEmpty(uuidProcesso) && new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_DA_PROTOCOLLARE), uuidProcesso)).exists())
						FileUtils.deleteDirectory(new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_DA_PROTOCOLLARE), uuidProcesso)));
				} else if (StringUtils.equals(type, GenericConstants.TYPE_MODULO_PER_ACCREDITAMENTO)) {
					if (StringUtils.isNotEmpty(uuidProcesso) && new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_PER_ACCREDITAMENTO), uuidProcesso)).exists())
						FileUtils.deleteDirectory(new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_PER_ACCREDITAMENTO), uuidProcesso)));
				}
				
				StatoDocumentoDto statoDocumentoFinaleDto = new StatoDocumentoDto();
				statoDocumentoFinaleDto.setKey(configService.getConfigByCodice(ConfigConstants.CONFIG_CODICE_STATO_DOCUMENTO_NON_ESEGUITO).getCodiceRiferimento());
				
				pianoOrganizzativoDocumentoDto.setStatoDocumento(statoDocumentoFinaleDto);
				pianoOrganizzativoDocumentoDto.setUuidProcesso(null);
				pianoOrganizzativoDocumentoDto.setDataProcesso(null);
				pianoOrganizzativoDocumentoDto.setUtenteProcesso(null);
				pianoOrganizzativoDocumentoService.modify(pianoOrganizzativoDocumentoDto);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_DOCUMENTO_DELETE, null, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			}
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}

		return new ModelAndView(StringUtils.replace(SpringConstants.MODEL_VIEW_FORWARD_MODULI, "{type}", type), model);
	}
	
	@RequestMapping(value=SpringConstants.PATH_VARIABLE_TYPE + SpringConstants.REQUEST_MAPPING_UPLOAD, method={RequestMethod.POST})
	public ModelAndView upload(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@Valid @ModelAttribute("attribute") ModuloAttribute attribute, BindingResult bindingResult, ModelMap model, @PathVariable("type") String type) throws Exception {
		try {
			if (bindingResult.hasErrors()) {
				model.addAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, messageSource.getMessage(bindingResult.getGlobalError().getCode(), bindingResult.getGlobalError().getArguments(), null));
				return new ModelAndView(StringUtils.replace(SpringConstants.MODEL_VIEW_FORWARD_MODULI, "{type}", type), model);
			}
			
			String uuid = UUID.randomUUID().toString();
			String key = attribute.getKey();
			MultipartFile file = attribute.getFile();
			
			PianoOrganizzativoDocumentoDto pianoOrganizzativoDocumentoDto = pianoOrganizzativoDocumentoService.getPianoOrganizzativoDocumentoByKey(key);
			String codiceEnte = pianoOrganizzativoDocumentoDto.getPianoOrganizzativo().getEnte().getCodice();
			String periodo = pianoOrganizzativoDocumentoDto.getPianoOrganizzativo().getTempo().getDescrizione();
			String versione = pianoOrganizzativoDocumentoDto.getPianoOrganizzativo().getVersione().getValore();
			String nomeDocumento = pianoOrganizzativoDocumentoDto.getDocumento().getNome();
			String estensioneDocumento = pianoOrganizzativoDocumentoDto.getDocumento().getFormato().getEstensione();
			
			UtenteViewDto utenteViewDto = (UtenteViewDto) authentication.getPrincipal();
			
			if (StringUtils.equals(type, GenericConstants.TYPE_MODULO_DA_PROTOCOLLARE) || StringUtils.equals(type, GenericConstants.TYPE_MODULO_DI_QUALITA)) {
				FileUtils.forceMkdir(new File(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_DA_PROTOCOLLARE), uuid));
				FileUtils.copyInputStreamToFile(file.getInputStream(), new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_DA_PROTOCOLLARE), uuid, File.separator, codiceEnte, GenericConstants.FLAG_UNDERSCORE, periodo, GenericConstants.FLAG_UNDERSCORE, versione, GenericConstants.FLAG_UNDERSCORE, nomeDocumento, estensioneDocumento)));
			} else if (StringUtils.equals(type, GenericConstants.TYPE_MODULO_PER_ACCREDITAMENTO)) {
				FileUtils.forceMkdir(new File(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_PER_ACCREDITAMENTO), uuid));
				FileUtils.copyInputStreamToFile(file.getInputStream(), new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_PER_ACCREDITAMENTO), uuid, File.separator, nomeDocumento, GenericConstants.FLAG_UNDERSCORE, codiceEnte, estensioneDocumento)));
			}
			
			StatoDocumentoDto statoDocumentoFinaleDto = new StatoDocumentoDto();
			statoDocumentoFinaleDto.setKey(configService.getConfigByCodice(ConfigConstants.CONFIG_CODICE_STATO_DOCUMENTO_ESEGUITO).getCodiceRiferimento());
			
			pianoOrganizzativoDocumentoDto.setStatoDocumento(statoDocumentoFinaleDto);
			pianoOrganizzativoDocumentoDto.setUuidProcesso(uuid);
			pianoOrganizzativoDocumentoDto.setDataProcesso(new Timestamp(System.currentTimeMillis()));
			pianoOrganizzativoDocumentoDto.setUtenteProcesso(utenteViewDto.getUsername());
			pianoOrganizzativoDocumentoService.modify(pianoOrganizzativoDocumentoDto);
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_DOCUMENTO_UPLOAD, null, null));
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}

		return new ModelAndView(StringUtils.replace(SpringConstants.MODEL_VIEW_FORWARD_MODULI, "{type}", type), model);
	}
	
	@RequestMapping(value=SpringConstants.PATH_VARIABLE_TYPE + SpringConstants.REQUEST_MAPPING_GENERATE, method={RequestMethod.POST})
	public ModelAndView generate(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@ModelAttribute("attribute") ModuloAttribute attribute, ModelMap model, @PathVariable("type") String type) throws Exception {
		try {
			String key = attribute.getKey();
			
			PianoOrganizzativoDocumentoDto pianoOrganizzativoDocumentoDto = pianoOrganizzativoDocumentoService.getPianoOrganizzativoDocumentoByKey(key);
			UtenteViewDto utenteViewDto = (UtenteViewDto) authentication.getPrincipal();

			StatoDocumentoDto statoDocumentoInizialeDto = new StatoDocumentoDto();
			statoDocumentoInizialeDto.setKey(configService.getConfigByCodice(ConfigConstants.CONFIG_CODICE_STATO_DOCUMENTO_IN_ESECUZIONE).getCodiceRiferimento());
			
			pianoOrganizzativoDocumentoDto.setStatoDocumento(statoDocumentoInizialeDto);
			pianoOrganizzativoDocumentoDto.setUuidProcesso(null);
			pianoOrganizzativoDocumentoDto.setDataProcesso(new Timestamp(System.currentTimeMillis()));
			pianoOrganizzativoDocumentoDto.setUtenteProcesso(utenteViewDto.getUsername());
			pianoOrganizzativoDocumentoDto.setUtenteModifica(utenteViewDto.getUsername());
			pianoOrganizzativoDocumentoService.modify(pianoOrganizzativoDocumentoDto);
			
			documentExecutor.generate(key, utenteViewDto.getUsername());
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_DOCUMENTO_EXECUTION, null, null));
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}

		return new ModelAndView(StringUtils.replace(SpringConstants.MODEL_VIEW_FORWARD_MODULI, "{type}", type), model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_DOWNLOAD + SpringConstants.PATH_VARIABLE_TYPE + SpringConstants.PATH_VARIABLE_UUID, method=RequestMethod.POST)
	public ResponseEntity<InputStreamResource> download(@ModelAttribute("attribute") ModuloAttribute attribute, @PathVariable("type") String type, @PathVariable("uuid") String uuid) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
			
			File fileDirectory = null;
			if (StringUtils.equals(type, GenericConstants.TYPE_MODULO_DA_PROTOCOLLARE) || StringUtils.equals(type, GenericConstants.TYPE_MODULO_DI_QUALITA)) {
				fileDirectory = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_DA_PROTOCOLLARE), uuid, File.separator));
			} else if (StringUtils.equals(type, GenericConstants.TYPE_MODULO_PER_ACCREDITAMENTO)) {
				fileDirectory = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_PER_ACCREDITAMENTO), uuid, File.separator));
			}
			
			if (fileDirectory == null || !fileDirectory.exists() || !fileDirectory.isDirectory()) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTO_UNFOUND), new ModelAndView(StringUtils.replace(SpringConstants.MODEL_VIEW_FORWARD_MODULI, "{type}", type)));
			
			File[] files = fileDirectory.listFiles();
			if (files.length != 1) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTO_UNFOUND), new ModelAndView(StringUtils.replace(SpringConstants.MODEL_VIEW_FORWARD_MODULI, "{type}", type)));
			
		    logger.info("FINE EXECUTE " + getClass().getName());
			
		    headers.setContentDispositionFormData("filename", files[0].getName());
			return new ResponseEntity<>(new InputStreamResource(new ByteArrayInputStream(FileUtils.readFileToByteArray(files[0]))), headers, HttpStatus.OK);
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
	}
}