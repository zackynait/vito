package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.TipologiaEnteDto;

public interface ITipologiaEnteService {
	public Set<TipologiaEnteDto> getTipologieEnti() throws ApplicationException, ServiceException, DaoException;
	public TipologiaEnteDto getTipologiaEnteByKey(String key) throws ApplicationException, ServiceException, DaoException;
}