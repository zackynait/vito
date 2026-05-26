package it.ariaspa.poas.app.configs;

import java.util.Objects;
import java.util.Optional;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;

@ControllerAdvice
public class ApplicationExceptionHandler {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	
    @ExceptionHandler({NoHandlerFoundException.class})
    public ModelAndView handleException(NoHandlerFoundException exception) {
    	logger.error(ExceptionUtils.getStackTrace(exception));

    	Optional<UtenteRuoloViewDto> utenteRuoloViewAttivoDto = ((UtenteViewDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUtenteRuoli().stream().filter(utenteRuoloViewDto -> utenteRuoloViewDto.getFlagAttivo().compareTo(Boolean.TRUE) == 0).findAny();
		String codiceTipologiaRuoloTrascodificato = utenteRuoloViewAttivoDto.get().getRuolo().getTipologiaRuolo().getConfig().getCodice();
		
    	ModelAndView modelAndView = new ModelAndView(SpringConstants.MODEL_VIEW_GLOBAL_ERROR);
		modelAndView.addObject(AttributeConstants.ATTRIBUTE_MESSAGE, environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_UNFOUND));
		modelAndView.addObject(AttributeConstants.ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC, codiceTipologiaRuoloTrascodificato);
		
		return modelAndView;
    }
    
    @ExceptionHandler({Exception.class})
    public ModelAndView handleException(Exception exception) {
    	logger.error(ExceptionUtils.getStackTrace(exception));

    	ModelAndView modelAndView = new ModelAndView(SpringConstants.MODEL_VIEW_GLOBAL_ERROR);
		modelAndView.addObject(AttributeConstants.ATTRIBUTE_SUBMESSAGE, environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_SYSTEM));
		
		return modelAndView;
    }
    
    @ExceptionHandler({ApplicationException.class})
    public ModelAndView handleException(ApplicationException exception, RedirectAttributes redirectAttributes) {
    	logger.error(ExceptionUtils.getStackTrace(exception));
		
		if (Objects.nonNull(exception.getModelAndView())) {
			ModelAndView modelAndView = exception.getModelAndView();
			modelAndView.addObject(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, exception.getMessage());
			
			return modelAndView;
		} else if (Objects.nonNull(exception.getUrl())) {
			ModelAndView modelAndView = new ModelAndView("forward:" + exception.getUrl());
			modelAndView.addObject(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, exception.getMessage());
			
			return modelAndView;
		} else {
			redirectAttributes.addFlashAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ERROR, exception.getMessage());
			return new ModelAndView(SpringConstants.MODEL_VIEW_REDIRECT_WELCOME);
		}
    }
}