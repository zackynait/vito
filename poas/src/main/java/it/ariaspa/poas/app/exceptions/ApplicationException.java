package it.ariaspa.poas.app.exceptions;

import org.springframework.web.servlet.ModelAndView;

public class ApplicationException extends Exception {
	private static final long serialVersionUID = -522214912803686290L;

	private String url;
	private ModelAndView modelAndView;
	
	public ApplicationException() {}
	
	public ApplicationException(String message) {
		super(message);
	}
	
	public ApplicationException(String message, String url) {
		super(message);
		this.url = url;
	}
	
	public ApplicationException(String message, ModelAndView modelAndView) {
		super(message);
		this.modelAndView = modelAndView;
	}
	
	public ApplicationException(String message, Throwable throwable) {
		super(message, throwable);
	}
	
	public ApplicationException(String message, String url, Throwable throwable) {
		super(message, throwable);
		this.url = url;
	}
	
	public ApplicationException(String message, Throwable throwable, ModelAndView modelAndView) {
		super(message, throwable);
		this.modelAndView = modelAndView;
	}
	
	public String getUrl() {
		return url;
	}
	
	public ModelAndView getModelAndView() {
		return modelAndView;
	}
}