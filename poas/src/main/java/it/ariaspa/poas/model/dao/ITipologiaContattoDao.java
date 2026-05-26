package it.ariaspa.poas.model.dao;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.TipologiaContatto;

public interface ITipologiaContattoDao {
	public TipologiaContatto getTipologiaContattoByKey(String key) throws ApplicationException, DaoException;
}