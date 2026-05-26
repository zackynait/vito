package it.ariaspa.poas.spring.services;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.TipologiaContattoDto;

public interface ITipologiaContattoService {
	public TipologiaContattoDto getTipologiaContattoByKey(String key) throws ApplicationException, ServiceException, DaoException;
}