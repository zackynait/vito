package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.FormatoDto;

public interface IFormatoService {
	public Set<FormatoDto> getFormati() throws ApplicationException, ServiceException, DaoException;
}