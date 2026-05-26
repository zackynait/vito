package it.ariaspa.poas.app.configs;

import java.util.List;
import java.util.Objects;

import org.springframework.security.core.session.SessionInformation;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.web.authentication.session.ConcurrentSessionControlAuthenticationStrategy;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;

public class ApplicationSessionAuthenticationStrategy extends ConcurrentSessionControlAuthenticationStrategy {
	private boolean exceptionIfMaximumExceeded;

	public ApplicationSessionAuthenticationStrategy(SessionRegistry sessionRegistry) {
		super(sessionRegistry);
	}

	@Override
	protected void allowableSessionsExceeded(List<SessionInformation> sessions, int allowableSessions, SessionRegistry registry) throws SessionAuthenticationException {
		if (exceptionIfMaximumExceeded || sessions == null) 
			throw new SessionAuthenticationException(messages.getMessage("ConcurrentSessionControlAuthenticationStrategy.exceededAllowed", new Object[] { Integer.valueOf(allowableSessions) }, "Maximum sessions of {0} for this principal exceeded"));
		
		SessionInformation sessionInformation = null;
		for (SessionInformation session : sessions) {
			if (sessionInformation == null || session.getLastRequest().before(sessionInformation.getLastRequest())) {
				sessionInformation = session;
			}
		}
		
		if (Objects.nonNull(sessionInformation)) {
			ApplicationSessionRegistry applicationSessionRegistry = (ApplicationSessionRegistry) registry;
			applicationSessionRegistry.removeSessionInformation(sessionInformation.getSessionId());
		}
	}
}