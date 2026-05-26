package it.ariaspa.poas.www.controllers;

import java.io.File;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import javax.validation.Valid;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.core.env.Environment;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.spring.dto.ConfigDto;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.StatoDto;
import it.ariaspa.poas.spring.dto.TipologiaEnteDto;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.IStatoService;
import it.ariaspa.poas.spring.services.ITipologiaEnteService;
import it.ariaspa.poas.spring.services.impl.ConfigService;
import it.ariaspa.poas.spring.services.impl.PianoOrganizzativoService;
import it.ariaspa.poas.www.attributes.StatoPianoOrganizzativoAttribute;
import it.ariaspa.poas.www.validators.StatoPianoOrganizzativoValidator;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_STATI})
public class StatoPianoOrganizzativoController {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private StatoPianoOrganizzativoValidator validator;
	@Autowired
	private ConfigService configService;
	@Autowired
	private ITipologiaEnteService tipologiaEnteService;
	@Autowired
	private IEnteService enteService;
	@Autowired
	private IStatoService statoService;
	@Autowired
	private PianoOrganizzativoService pianoOrganizzativoService;
	
	@InitBinder
	protected void initBinder(WebDataBinder binder) {
		binder.setValidator(validator);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_LOAD, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(
			@ModelAttribute("attribute") StatoPianoOrganizzativoAttribute attribute, ModelMap model,
			@RequestParam(name="operation", required=false) String operation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());

			String keyStatoIniziale = attribute.getKeyStatoIniziale();
			String keyTipologiaEnte = attribute.getKeyTipologiaEnte();
			
			Set<StatoDto> statiInizialiDto = new LinkedHashSet<>(statoService.getStatiIniziali());
			Set<TipologiaEnteDto> tipologieEntiDto = new LinkedHashSet<>(tipologiaEnteService.getTipologieEnti());
			Set<EnteDto> entiDto = new LinkedHashSet<>();
			Set<StatoDto> statiFinaliDto = new LinkedHashSet<>();
			
			if (StringUtils.isNotEmpty(keyStatoIniziale) && StringUtils.isNotEmpty(keyTipologiaEnte)) {
				entiDto.addAll(enteService.getEntiByCriteria(keyStatoIniziale, keyTipologiaEnte));
				statiFinaliDto.addAll(statoService.getStatiFinaliByCriteria(keyStatoIniziale, keyTipologiaEnte));
			}
			
			model.addAttribute("statiIniziali", statiInizialiDto);
			model.addAttribute("tipologieEnti", tipologieEntiDto);
			model.addAttribute("enti", entiDto);
			model.addAttribute("statiFinali", statiFinaliDto);
			model.addAttribute("attribute", attribute);
			model.addAttribute("operation", operation);
			
			logger.info("FINE EXECUTE " + getClass().getName());
		} catch (ApplicationException exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, exception.getMessage());
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_ERROR);
			
			return new ModelAndView(SpringConstants.MODEL_VIEW_PIANI_ORGANIZZATIVI, model); 
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_PIANO_ORGANIZZATIVO_STATO, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_MANAGE, method={RequestMethod.POST})
	public ModelAndView manage(
			@CurrentSecurityContext(expression="authentication") Authentication authentication,
			@Valid @ModelAttribute("attribute") StatoPianoOrganizzativoAttribute attribute, BindingResult bindingResult, ModelMap model,
			@RequestParam(name="operation", required=false) String operation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			if (bindingResult.hasErrors()) {
				if (CollectionUtils.isNotEmpty(bindingResult.getGlobalErrors()))
					model.addAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, messageSource.getMessage(bindingResult.getGlobalError().getCode(), bindingResult.getGlobalError().getArguments(), null));
				return load(attribute, model, operation);
			}

			String keyStatoIniziale = attribute.getKeyStatoIniziale();
			List<String> keysEnte = attribute.getKeysEnte();
			String keyStatoFinale = attribute.getKeyStatoFinale();
			String dataApprovazione = attribute.getDataApprovazione();
			String numeroDelibera = attribute.getNumeroDelibera();
			MultipartFile documentoDelibera = attribute.getDocumentoDelibera();
			
			ConfigDto statoFinaleConfigDto = configService.getConfigByCodiceRiferimento(keyStatoFinale);
			String flagStatoFinaleApprovato = StringUtils.isNotEmpty(statoFinaleConfigDto.getCodice()) && ConfigConstants.CONFIG_STATI_APPROVATI.contains(statoFinaleConfigDto.getCodice()) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N;

			if (StringUtils.equals(flagStatoFinaleApprovato, GenericConstants.FLAG_Y)) {
				String codiceProcessoDelibera = UUID.randomUUID().toString();
				
				FileUtils.forceMkdir(new File(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_DOCUMENTI_DELIBERATI), codiceProcessoDelibera));
				FileUtils.copyInputStreamToFile(documentoDelibera.getInputStream(), new File(StringUtils.join(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_DOCUMENTI_DELIBERATI), codiceProcessoDelibera, File.separator, documentoDelibera.getOriginalFilename())));
				
				pianoOrganizzativoService.changeStatusPianiOrganizzativi(keyStatoIniziale, keyStatoFinale, keysEnte, dataApprovazione, numeroDelibera, codiceProcessoDelibera);

				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_CAMBIO_STATO_PIANI_ORGANIZZATIVI, null, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else {
				pianoOrganizzativoService.changeStatusPianiOrganizzativi(keyStatoIniziale, keyStatoFinale, keysEnte);

				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_CAMBIO_STATO_PIANI_ORGANIZZATIVI, null, null));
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
}