package it.ariaspa.poas.www.controllers;

import java.util.Optional;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections4.IterableUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import it.ariaspa.poas.app.generals.collections.closures.MenuLinkClosure;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.spring.dto.MenuDto;
import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.IUtenteRuoloViewService;
import it.ariaspa.poas.www.attributes.RuoloAttribute;

@Controller
@RequestMapping(value={SpringConstants.REQUEST_MAPPING_RUOLI})
public class RuoloController {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
    private MessageSource messageSource;
	@Autowired
    private HttpServletRequest request;
	@Autowired
	private IUtenteRuoloViewService utenteRuoloViewService;
	@Autowired
	private IEnteService enteService;
	
	@RequestMapping(value={SpringConstants.REQUEST_MAPPING_LOAD, SpringConstants.REQUEST_MAPPING_LOAD}, method={RequestMethod.GET, RequestMethod.POST})
	public ModelAndView load(@CurrentSecurityContext(expression="authentication") Authentication authentication, @ModelAttribute("attribute") RuoloAttribute attribute, ModelMap model) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			UtenteViewDto utenteViewDto = ((UtenteViewDto) authentication.getPrincipal());
			
			Set<UtenteRuoloViewDto> utenteRuoliViewDto = utenteRuoloViewService.getUtentiRuoliByCodiceFiscale(utenteViewDto.getCodiceFiscale());
			Optional<UtenteRuoloViewDto> utenteRuoloAttivoDto = utenteViewDto.getUtenteRuoli().stream().filter(utenteRuoloViewDto -> utenteRuoloViewDto.getFlagAttivo().compareTo(Boolean.TRUE) == 0).findAny();
			
			if (StringUtils.equals(utenteRuoloAttivoDto.get().getRuolo().getTipologiaRuolo().getFlagAmministrativo(), GenericConstants.FLAG_E)) {
				attribute.setKey(StringUtils.join(utenteViewDto.getCodiceFiscale(), GenericConstants.FLAG_MINUS, utenteRuoloAttivoDto.get().getRuolo().getEnteAttivo().getCodice(), GenericConstants.FLAG_MINUS, utenteRuoloAttivoDto.get().getRuolo().getCodice()));
			} else {
				attribute.setKey(StringUtils.join(utenteViewDto.getCodiceFiscale(), GenericConstants.FLAG_MINUS, utenteRuoloAttivoDto.get().getCodiceEnte(), GenericConstants.FLAG_MINUS, utenteRuoloAttivoDto.get().getRuolo().getCodice()));
			}
			
			model.addAttribute("attribute", attribute);
			model.addAttribute("utenteRuoli", utenteRuoliViewDto);
			
			logger.info("FINE EXECUTE " + getClass().getName());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_RUOLI, model);
	}
	
	@RequestMapping(value=SpringConstants.REQUEST_MAPPING_MANAGE, method=RequestMethod.POST)
	public ModelAndView manage(@CurrentSecurityContext(expression="authentication") Authentication authentication, @ModelAttribute("attribute") RuoloAttribute attribute, ModelMap model) throws Exception {
		try {
			logger.info("INIZIO EXECUTE " + getClass().getName());
			
			String key = attribute.getKey();
			
			UtenteViewDto utenteViewDto = ((UtenteViewDto) authentication.getPrincipal());
			utenteViewDto.getUtenteRuoli().stream().forEach(utenteRuoloViewDto -> {
				try {
					if (StringUtils.equals(utenteRuoloViewDto.getKey(), key)) {
						utenteRuoloViewDto.setFlagAttivo(Boolean.TRUE);
						
						if (StringUtils.equals(utenteRuoloViewDto.getRuolo().getTipologiaRuolo().getFlagAmministrativo(), GenericConstants.FLAG_E)) {
							String codiceEnte = utenteRuoloViewService.getUtenteRuoloByKey(key).getCodiceEnte();
							utenteRuoloViewDto.getRuolo().setEnteAttivo(enteService.getEnteValidoByCodice(codiceEnte));
						}
						
						Set<MenuDto> menus = utenteRuoloViewDto.getRuolo().getMenus();
						IterableUtils.forEach(menus, new MenuLinkClosure(utenteViewDto.getUtenteRuoli()));
					} else {
						utenteRuoloViewDto.setFlagAttivo(Boolean.FALSE);
					}
				} catch (Exception exception) {
					logger.error(ExceptionUtils.getStackTrace(exception));
				}
			});
			
			Authentication newAuthentication = new PreAuthenticatedAuthenticationToken(utenteViewDto, authentication.getCredentials());
			newAuthentication.setAuthenticated(true);
			
			SecurityContextHolder.getContext().setAuthentication(newAuthentication);

			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE, messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_INFO_RUOLO, null, null));
			model.addAttribute(AttributeConstants.ATTRIBUTE_MESSAGE_TYPE, GenericConstants.FLAG_SUCCESS);

			request.getSession().removeAttribute(AttributeConstants.ATTRIBUTE_CURRENT_URL);
			request.getSession().removeAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE);
			request.getSession().removeAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
			request.getSession().removeAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY);
			
			logger.info("FINE EXECUTE " + getClass().getName());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
		
		return new ModelAndView(SpringConstants.MODEL_VIEW_FORWARD_RUOLI, model);
	}
}