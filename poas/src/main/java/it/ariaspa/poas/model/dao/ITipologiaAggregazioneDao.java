package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.TipologiaAggregazione;

public interface ITipologiaAggregazioneDao {
	public Set<TipologiaAggregazione> getTipologieAggregazioneByCriteria(String keyRuolo) throws ApplicationException, DaoException;
	public TipologiaAggregazione getTipologiaAggregazioneByKey(String key) throws ApplicationException, DaoException;
}