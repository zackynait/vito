package it.ariaspa.poas.www.controllers;

import java.sql.Timestamp;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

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
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.spring.dto.AvvisoDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IAvvisoService;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_AVVISI})
public class AvvisoController {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
	private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private IAvvisoService avvisoService;
	
	@RequestMapping(value={SpringConstants.REQUEST_MAPPING_LOAD, SpringConstants.REQUEST_MAPPING_LOAD}, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(@ModelAttribute("attribute") AvvisoDto attribute, ModelMap model) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			Set<AvvisoDto> avvisiDto = new LinkedHashSet<>(avvisoService.getAvvisi());
			model.addAttribute("avvisi", avvisiDto);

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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_AVVISI, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_MANAGE, method={RequestMethod.POST})
	public ModelAndView manage(@CurrentSecurityContext(expression="authentication") Authentication authentication, @ModelAttribute("attribute") AvvisoDto attribute, ModelMap model, @RequestParam(name="operation", required=false) String operation) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());

			UtenteViewDto utenteViewDto = (UtenteViewDto) authentication.getPrincipal();
			if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_INSERT)) {
				attribute.setKey(UUID.randomUUID().toString());
				attribute.setMessaggio(StringUtils.EMPTY);
				attribute.setFlagAttivo(GenericConstants.FLAG_Y);
				attribute.setDataInserimento(new Timestamp(System.currentTimeMillis()));
				attribute.setUtenteInserimento(utenteViewDto.getUsername());
				avvisoService.insert(attribute);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_INSERT_MALE_TRUNCATE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_AVVISO)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_MODIFY)) {
				attribute.setFlagAttivo(GenericConstants.FLAG_Y);
				attribute.setDataModifica(new Timestamp(System.currentTimeMillis()));
				attribute.setUtenteModifica(utenteViewDto.getUsername());
				avvisoService.modify(attribute);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_MODIFY_MALE_TRUNCATE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_AVVISO)}, null));
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);
			} else if (StringUtils.isNotEmpty(operation) && StringUtils.equals(operation, GenericConstants.OPERATION_DELETE)) {
				attribute.setFlagAttivo(GenericConstants.FLAG_N);
				attribute.setDataModifica(new Timestamp(System.currentTimeMillis()));
				attribute.setUtenteModifica(utenteViewDto.getUsername());
				avvisoService.modify(attribute);
				
				model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_DELETE_MALE_TRUNCATE, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_AVVISO)}, null));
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
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_AVVISI, model);
	}
}