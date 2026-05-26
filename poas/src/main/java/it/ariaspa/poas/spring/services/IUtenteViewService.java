package it.ariaspa.poas.spring.services;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.UtenteViewDto;

public interface IUtenteViewService {
	public UtenteViewDto getUtenteByCriteria(String codiceFiscale) throws ApplicationException, ServiceException, DaoException;
	public UtenteViewDto getUtenteByCriteria(String codiceFiscale, String username) throws ApplicationException, ServiceException, DaoException;
}