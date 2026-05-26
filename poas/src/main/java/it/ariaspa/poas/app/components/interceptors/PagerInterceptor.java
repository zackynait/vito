package it.ariaspa.poas.app.components.interceptors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;

@Component
public class PagerInterceptor implements HandlerInterceptor {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
		return true;
	}
	
	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
		try {
			Long numRecordsPage = Long.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE));
			Long numPagesWindow = Long.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_PAGES_WINDOW));
			
			Long numTotalPages = Long.valueOf(1);
			Long numTotalRecords = (Long) modelAndView.getModel().get(AttributeConstants.ATTRIBUTE_CURRENT_TOTAL_RECORDS);
			Long currentPage = (Long) modelAndView.getModel().get(AttributeConstants.ATTRIBUTE_CURRENT_PAGE);
			Long currentLowPage = Long.valueOf(1);
			Long currentHighPage = numTotalPages;
			
			if (numTotalRecords.compareTo(Long.valueOf(0)) > 0 && numRecordsPage.compareTo(Long.valueOf(0)) > 0) {
				numTotalPages = numTotalRecords%numRecordsPage > 0 ? (numTotalRecords/numRecordsPage)+1 : numTotalRecords/numRecordsPage;
			}
			
			if (numTotalPages.compareTo(numPagesWindow) > 0) {
				currentLowPage = currentPage <= numTotalPages-(numPagesWindow-1) ? currentPage : numTotalPages-(numPagesWindow-1);
				currentHighPage = Math.min(currentLowPage+(numPagesWindow-1), numTotalPages);
			} else {
				currentHighPage = Math.min(currentLowPage+(numPagesWindow-1), numTotalPages);
			}
			
			Long currentLowRecord = numTotalRecords>0 ? (currentPage*numRecordsPage)-numRecordsPage+1 : 0;
			Long currentHighRecord = (currentPage*numRecordsPage)>numTotalRecords ? numTotalRecords : (currentPage*numRecordsPage);

			modelAndView.addObject(AttributeConstants.ATTRIBUTE_CURRENT_TOTAL_PAGES, numTotalPages);
			modelAndView.addObject(AttributeConstants.ATTRIBUTE_CURRENT_LOW_PAGE, currentLowPage);
			modelAndView.addObject(AttributeConstants.ATTRIBUTE_CURRENT_HIGH_PAGE, currentHighPage);
			modelAndView.addObject(AttributeConstants.ATTRIBUTE_CURRENT_LOW_RECORD, currentLowRecord);
			modelAndView.addObject(AttributeConstants.ATTRIBUTE_CURRENT_HIGH_RECORD, currentHighRecord);
			modelAndView.addObject(AttributeConstants.ATTRIBUTE_CURRENT_URI_PAGE, request.getRequestURI());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
	}
	
	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception exception) throws Exception {
	}
}