package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.TipologiaAggregazioneDto;

public interface ITipologiaAggregazioneService {
	public Set<TipologiaAggregazioneDto> getTipologieAggregazioneByCriteria(String keyRuolo) throws ApplicationException, ServiceException, DaoException;
	public TipologiaAggregazioneDto getTipologiaAggregazioneByKey(String key) throws ApplicationException, ServiceException, DaoException;
}