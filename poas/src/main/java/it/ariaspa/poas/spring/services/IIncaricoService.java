package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.IncaricoDto;

public interface IIncaricoService {
	public Set<IncaricoDto> getIncarichi(String keyAzione) throws ApplicationException, ServiceException, DaoException;
}