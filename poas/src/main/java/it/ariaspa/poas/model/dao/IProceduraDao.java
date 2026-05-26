package it.ariaspa.poas.model.dao;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Procedura;

public interface IProceduraDao {
	public Procedura getProceduraByCodiceProcedura(String codiceProcedura) throws ApplicationException, DaoException;
}