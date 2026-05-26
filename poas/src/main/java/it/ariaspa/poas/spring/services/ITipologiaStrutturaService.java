package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.TipologiaStrutturaDto;

public interface ITipologiaStrutturaService {
	public Set<TipologiaStrutturaDto> getTipologieStrutture() throws ApplicationException, ServiceException, DaoException;
	public Set<TipologiaStrutturaDto> getTipologieStruttureByCriteria(String keyCategoria, String keyTipologiaEnte) throws ApplicationException, ServiceException, DaoException;
	public Set<TipologiaStrutturaDto> getTipologieStruttureByCriteria(String keyCategoria, String keyTipologiaEnte, String flagDistrettoAfferenza) throws ApplicationException, ServiceException, DaoException;
}