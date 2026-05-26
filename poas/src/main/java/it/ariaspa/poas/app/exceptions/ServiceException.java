package it.ariaspa.poas.app.exceptions;

public class ServiceException extends Exception {
	private static final long serialVersionUID = -317251012401159530L;

	public ServiceException() {}
	
	public ServiceException(String message) {
		super(message);
	}
	
	public ServiceException(String message, Throwable throwable) {
		super(message, throwable);
	}
}