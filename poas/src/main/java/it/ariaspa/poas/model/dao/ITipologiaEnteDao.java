package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.TipologiaEnte;

public interface ITipologiaEnteDao {
	public Set<TipologiaEnte> getTipologieEnti() throws ApplicationException, DaoException;
	public TipologiaEnte getTipologiaEnteByKey(String key) throws ApplicationException, DaoException;
}