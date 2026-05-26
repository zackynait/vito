package it.ariaspa.poas.model.dao;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Config;

public interface IConfigDao {
	public Config getConfigByCodiceRiferimento(String codiceRiferimento) throws ApplicationException, DaoException;
	public Config getConfigByCodice(String codice) throws ApplicationException, DaoException;
}