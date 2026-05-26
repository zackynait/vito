package it.ariaspa.poas.app.configs;

import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections4.IterableUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import it.ariaspa.poas.app.generals.collections.closures.MenuLinkClosure;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.spring.dto.MenuDto;
import it.ariaspa.poas.spring.dto.TicketViewDto;
import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.ITicketViewService;
import it.ariaspa.poas.spring.services.IUtenteRuoloViewService;
import it.ariaspa.poas.spring.services.IUtenteViewService;

public class ApplicationAuthenticationFilter extends AbstractAuthenticationProcessingFilter {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
	private ITicketViewService ticketViewService;
	@Autowired
	private IEnteService enteService;
	@Autowired
	private IUtenteViewService utenteViewService;
	@Autowired
	private IUtenteRuoloViewService utenteRuoloViewService;
	
	public ApplicationAuthenticationFilter(String defaultUrl, String httpMethod) {
        super(new AntPathRequestMatcher(defaultUrl, httpMethod));
    }
	
	@Override
	public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException, IOException, ServletException {
		try {
			logger.info("INIZIO AUTHENTICATION FILTER " + getClass().getName());
			
			String tipoTicket = request.getParameter(AttributeConstants.PARAMETER_SSO_TIPOTICKET);
			String numeroTicket = request.getParameter(AttributeConstants.PARAMETER_SSO_TICKETNUM);
			
			if (StringUtils.isEmpty(tipoTicket)) {
				throw new InsufficientAuthenticationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_INFO_TICKET_UNFOUND));
			}
			
			if (StringUtils.isEmpty(numeroTicket)) {
				throw new InsufficientAuthenticationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_INFO_TICKET_UNFOUND));
			}
			
			if (StringUtils.isNotEmpty(tipoTicket) && !StringUtils.equalsIgnoreCase(tipoTicket, GenericConstants.FLAG_DB)) {
				throw new InsufficientAuthenticationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_INFO_TICKET_UNFOUND));
			}
			
			Set<TicketViewDto> tickets = ticketViewService.getTicketByCodiceIdentificativo(numeroTicket);
			Map<String, TicketViewDto> mapTicket = tickets.stream().collect(Collectors.toMap(TicketViewDto::getAttributo, ticket -> ticket));
			
			String codiceFiscale = mapTicket.get(AttributeConstants.ATTRIBUTE_CODICEFISCALE) != null ? mapTicket.get(AttributeConstants.ATTRIBUTE_CODICEFISCALE).getValore() : StringUtils.EMPTY;
			String username = mapTicket.get(AttributeConstants.ATTRIBUTE_USERIDSELECTED) != null ? mapTicket.get(AttributeConstants.ATTRIBUTE_USERIDSELECTED).getValore() : StringUtils.EMPTY;
			
			if (StringUtils.isEmpty(codiceFiscale)) {
				throw new InsufficientAuthenticationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_INFO_CODICE_FISCALE_UNFOUND));
			}
			
			if (StringUtils.isEmpty(username)) {
				throw new InsufficientAuthenticationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_INFO_USERNAME_UNFOUND));
			}
			
			UtenteViewDto utenteViewDto = utenteViewService.getUtenteByCriteria(codiceFiscale, username);
			if (Objects.isNull(utenteViewDto)) utenteViewDto = utenteViewService.getUtenteByCriteria(codiceFiscale);
			
			if (Objects.isNull(utenteViewDto))
				throw new InsufficientAuthenticationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_INFO_USER_UNFOUND));
			
			Set<UtenteRuoloViewDto> utenteRuoliViewDto = utenteRuoloViewService.getUtentiRuoliByCodiceFiscale(codiceFiscale);
			if (CollectionUtils.isEmpty(utenteRuoliViewDto))
				throw new InsufficientAuthenticationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_INFO_RUOLO_UNFOUND));
			
			utenteRuoliViewDto.stream().findFirst().get().setFlagAttivo(Boolean.TRUE);
			if (StringUtils.equals(utenteRuoliViewDto.stream().findFirst().get().getRuolo().getTipologiaRuolo().getFlagAmministrativo(), GenericConstants.FLAG_E)) {
				utenteRuoliViewDto.stream().findFirst().get().getRuolo().setEnteAttivo(enteService.getEnteValidoByCodice(utenteRuoliViewDto.stream().findFirst().get().getCodiceEnte()));
			}
			
			Set<MenuDto> menus = utenteRuoliViewDto.stream().findFirst().get().getRuolo().getMenus();
			IterableUtils.forEach(menus, new MenuLinkClosure(utenteRuoliViewDto));
			
			utenteViewDto.setUsername(username);
			utenteViewDto.setUtenteRuoli(utenteRuoliViewDto);
			
			Authentication authentication = new PreAuthenticatedAuthenticationToken(utenteViewDto, numeroTicket);
			authentication.setAuthenticated(true);

			logger.info("FINE AUTHENTICATION FILTER " + getClass().getName());
			
			return authentication;
		} catch (AuthenticationException exception) {
			logger.warn(exception.getMessage(), exception.getCause());
			throw new AuthenticationServiceException(exception.getMessage(), exception.getCause());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new AuthenticationServiceException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_AUTHENTICATION));
		}
	}
}