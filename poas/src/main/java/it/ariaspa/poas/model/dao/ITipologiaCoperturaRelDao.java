package it.ariaspa.poas.model.dao;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.TipologiaCoperturaRel;

public interface ITipologiaCoperturaRelDao {
	public TipologiaCoperturaRel getTipologiaCoperturaByNaturalId(String keyTipologiaCopertura, String keyCategoria, String dataRilevazione) throws ApplicationException, DaoException;
}