package it.ariaspa.poas.app.configs;

import java.util.Optional;
import java.util.function.Supplier;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.authorization.AuthorizationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;

import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;

public class ApplicationAuthorizationManager implements AuthorizationManager<RequestAuthorizationContext> {
	private RequestMatcher[] globalRequestMatchers;
	
	public ApplicationAuthorizationManager(RequestMatcher[] globalRequestMatchers) {
		this.globalRequestMatchers = globalRequestMatchers;
	}
	
	@Override
	public AuthorizationDecision check(Supplier<Authentication> authentication, RequestAuthorizationContext object) {
		if (!(SecurityContextHolder.getContext().getAuthentication() instanceof AnonymousAuthenticationToken)) {
			for (int i=0; i<globalRequestMatchers.length; i++) {
				if (globalRequestMatchers[i].matches(object.getRequest())) {
					return new AuthorizationDecision(true);
				}
			}
			
			Optional<UtenteRuoloViewDto> utenteRuoloViewAttivoDto = ((UtenteViewDto) authentication.get().getPrincipal()).getUtenteRuoli().stream().filter(utenteRuoloViewDto -> utenteRuoloViewDto.getFlagAttivo().compareTo(Boolean.TRUE) == 0).findAny();
			for (int i=0; i<utenteRuoloViewAttivoDto.get().getEndpointsAttivi().size(); i++) {
				if (new AntPathRequestMatcher(utenteRuoloViewAttivoDto.get().getEndpointsAttivi().get(i)).matches(object.getRequest())) {
					return new AuthorizationDecision(true);
				}
			}
		}
				
		return new AuthorizationDecision(false);
	}
}