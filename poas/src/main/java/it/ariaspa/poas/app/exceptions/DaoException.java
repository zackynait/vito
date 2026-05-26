package it.ariaspa.poas.app.exceptions;

public class DaoException extends RuntimeException {
	private static final long serialVersionUID = -2674107113378361268L;

	public DaoException() {}
	
	public DaoException(String message) {
		super(message);
	}
	
	public DaoException(String message, Throwable throwable) {
		super(message, throwable);
	}
}