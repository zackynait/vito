package it.ariaspa.poas.spring.services;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.ConfigDto;

public interface IConfigService {
	public ConfigDto getConfigByCodiceRiferimento(String codiceRiferimento) throws ApplicationException, ServiceException, DaoException;
	public ConfigDto getConfigByCodice(String codice) throws ApplicationException, ServiceException, DaoException;
}