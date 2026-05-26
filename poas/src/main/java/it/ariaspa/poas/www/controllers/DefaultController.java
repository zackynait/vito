package it.ariaspa.poas.www.controllers;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.spring.dto.ConfigDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDocumentoDto;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoDocumentoService;
import it.ariaspa.poas.spring.services.impl.ConfigService;

@Controller
public class DefaultController {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
	private ConfigService configService;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private IPianoOrganizzativoDocumentoService pianoOrganizzativoDocumentoService;
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_WELCOME, method=RequestMethod.GET)
	public ModelAndView welcome() throws Exception {
		return new ModelAndView(SpringConstants.MODEL_VIEW_REDIRECT_AVVISI);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_UNAUTHORIZED, method=RequestMethod.GET)
	public ModelAndView unauthorized() throws Exception {
		request.getSession().removeAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU);
		
		ModelAndView modelAndView = new ModelAndView(SpringConstants.MODEL_VIEW_GLOBAL_ERROR);
		modelAndView.addObject(AttributeConstants.ATTRIBUTE_MESSAGE, environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_UNAUTHORIZED));
		
		return modelAndView;
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_UNFOUND, method=RequestMethod.GET)
	public ModelAndView unfound() throws Exception {
		request.getSession().removeAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU);
		
		ModelAndView modelAndView = new ModelAndView(SpringConstants.MODEL_VIEW_GLOBAL_ERROR);
		modelAndView.addObject(AttributeConstants.ATTRIBUTE_MESSAGE, environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_UNFOUND));
		
		return modelAndView;
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_LOGOUT, method=RequestMethod.GET)
	public ModelAndView logout() throws Exception {
		request.getSession().removeAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU);
		return new ModelAndView(SpringConstants.MODEL_VIEW_LOGOUT);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_DOWNLOAD + SpringConstants.PATH_VARIABLE_TYPE + SpringConstants.PATH_VARIABLE_UUID, method=RequestMethod.GET)
	public ResponseEntity<InputStreamResource> download(@PathVariable("type") String type, @PathVariable("uuid") String uuid) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			File file = null;
		    if (StringUtils.isNotEmpty(type) && StringUtils.equals(type, GenericConstants.FLAG_TYPE_MANUALI)) {
				file = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MANUALI), uuid));
				
				if (file.isDirectory()) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTO_UNFOUND));
				else if (!file.exists() && !file.isFile()) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTO_UNFOUND));
			} else if (StringUtils.isNotEmpty(type) && GenericConstants.FLAG_TYPES.contains(type)) {
				File fileDirectory = null;
				if (StringUtils.isNotEmpty(type) && StringUtils.equals(type, GenericConstants.FLAG_TYPE_WORK))
					fileDirectory = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_WORK), uuid, File.separator));
				else if (StringUtils.isNotEmpty(type) && StringUtils.equals(type, GenericConstants.FLAG_TYPE_DELIBERA))
					fileDirectory = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_DOCUMENTI_DELIBERATI), uuid, File.separator));
				else if (StringUtils.isNotEmpty(type) && StringUtils.equals(type, GenericConstants.FLAG_TYPE_MODULI_PROTOCOLLATI))
					fileDirectory = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_DOCUMENTI_PROTOCOLLATI), uuid, File.separator));
				else if (StringUtils.isNotEmpty(type) && StringUtils.equals(type, GenericConstants.FLAG_TYPE_RICEVUTA_PROTOCOLLAZIONE))
					fileDirectory = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_RICEVUTE_DI_PROTOCOLLAZIONE), uuid, File.separator));
				
				if (!fileDirectory.exists() || !fileDirectory.isDirectory()) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTO_UNFOUND));
				
				File[] files = fileDirectory.listFiles();
				if (files.length != 1) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTO_UNFOUND));
				
				file = files[0];
			} else if (StringUtils.isNotEmpty(type) && (StringUtils.equals(type, GenericConstants.FLAG_TYPE_MODULI_DI_QUALITA) || StringUtils.equals(type, GenericConstants.FLAG_TYPE_MODULI_DA_PROTOCOLLARE))) {
				List<File> directorySources = new ArrayList<>();
				
				ConfigDto configTipologiaDocumento = null;
				if (StringUtils.equals(type, GenericConstants.FLAG_TYPE_MODULI_DI_QUALITA)) 
					configTipologiaDocumento = configService.getConfigByCodice(ConfigConstants.CONFIG_CODICE_TIPO_DOCUMENTO_MOD_QUALITA);
				else if (StringUtils.equals(type, GenericConstants.FLAG_TYPE_MODULI_DA_PROTOCOLLARE)) 
					configTipologiaDocumento = configService.getConfigByCodice(ConfigConstants.CONFIG_CODICE_TIPO_DOCUMENTO_MOD_PROTOCOLLAZIONE);
				
				Set<PianoOrganizzativoDocumentoDto> pianoOrganizzativoDocumentiDto = pianoOrganizzativoDocumentoService.getPianoOrganizzativoDocumenti(uuid, configTipologiaDocumento.getCodiceRiferimento());
				if (CollectionUtils.isNotEmpty(pianoOrganizzativoDocumentiDto)) {
					Iterator<PianoOrganizzativoDocumentoDto> itPianoOrganizzativoDocumentiDto = pianoOrganizzativoDocumentiDto.iterator();
					while (itPianoOrganizzativoDocumentiDto.hasNext()) {
						PianoOrganizzativoDocumentoDto pianoOrganizzativoDocumentoDto = itPianoOrganizzativoDocumentiDto.next();
						String uuidDocumento = pianoOrganizzativoDocumentoDto.getUuidProcesso();
						
						File directorySource = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_DA_PROTOCOLLARE), uuidDocumento));
						directorySources.add(directorySource);
					}
				}
				
				if (CollectionUtils.isNotEmpty(directorySources)) {
					String uuidProcesso = UUID.randomUUID().toString();
					
					File directoryDestination = new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_WORK), uuidProcesso));
					it.ariaspa.poas.app.generals.utils.FileUtils.createFileZip(directorySources, directoryDestination, StringUtils.join(uuidProcesso, GenericConstants.FILE_EXTENSION_ZIP));
					if (!directoryDestination.exists() || !directoryDestination.isDirectory()) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTO_UNFOUND));

					File[] files = directoryDestination.listFiles();
					if (files.length != 1) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTO_UNFOUND));
					
					file = files[0];
				}
			}

		    if (Objects.isNull(file)) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTO_UNFOUND));
		    
		    HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
		    headers.setContentDispositionFormData("filename", file.getName());
		    
		    logger.info("FINE EXECUTE " + getClass().getName());
			
			return new ResponseEntity<>(new InputStreamResource(new ByteArrayInputStream(FileUtils.readFileToByteArray(file))), headers, HttpStatus.OK);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			return new ResponseEntity<>(null, null, HttpStatus.NO_CONTENT);
		}
	}
}