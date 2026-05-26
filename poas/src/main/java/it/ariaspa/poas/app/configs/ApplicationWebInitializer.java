package it.ariaspa.poas.app.configs;

import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.FrameworkServlet;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

import it.ariaspa.poas.app.generals.constants.SpringConstants;

public class ApplicationWebInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {
	@Override
	protected FrameworkServlet createDispatcherServlet(WebApplicationContext servletAppContext) {
		DispatcherServlet dispatcherServlet = (DispatcherServlet) super.createDispatcherServlet(servletAppContext);
		dispatcherServlet.setThrowExceptionIfNoHandlerFound(true);
		
		return dispatcherServlet;
	}
	
	@Override
	protected Class<?>[] getRootConfigClasses() {
		return null;
	}
	
	@Override
	protected Class<?>[] getServletConfigClasses() {
		return new Class[] {ApplicationWebConfig.class, ApplicationSecurityConfig.class};
	}
	
	@Override
	protected String[] getServletMappings() {
		return new String[] {SpringConstants.PATTERN_ROOT};
	}
}
