package it.ariaspa.poas.app.configs;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.savedrequest.HttpSessionRequestCache;
import org.springframework.security.web.savedrequest.RequestCache;

public class ApplicationAccessDeniedHandler implements AccessDeniedHandler {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	private RequestCache requestCache = new HttpSessionRequestCache();
	private String errorPage;

	public void setRequestCache(RequestCache requestCache) {
		this.requestCache = requestCache;
	}

	public void setErrorPage(String errorPage) {
		this.errorPage = errorPage;
	}
	
	@Override
	public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
		try {
			logger.info("INIZIO ACCESS DENIED HANDLER " + getClass().getName());
			
			logger.warn("Accesso negato alla risorsa " + request.getRequestURI() + " causa: " + accessDeniedException.getMessage());
			requestCache.saveRequest(request, response);
			response.sendRedirect(StringUtils.join(request.getContextPath(), errorPage));
			
			logger.info("FINE ACCESS DENIED HANDLER " + getClass().getName());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
	}
}