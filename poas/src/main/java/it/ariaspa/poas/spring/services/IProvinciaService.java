package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.ProvinciaDto;

public interface IProvinciaService {
	public Set<ProvinciaDto> getProvince() throws ApplicationException, ServiceException, DaoException;
}