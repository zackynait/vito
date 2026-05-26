package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.TipologiaStruttura;

public interface ITipologiaStrutturaDao {
	public Set<TipologiaStruttura> getTipologieStrutture() throws ApplicationException, DaoException;
	public Set<TipologiaStruttura> getTipologieStruttureByCriteria(String keyCategoria, String keyTipologiaEnte) throws ApplicationException, DaoException;
	public Set<TipologiaStruttura> getTipologieStruttureByCriteria(String keyCategoria, String keyTipologiaEnte, String flagDistrettoAfferenza) throws ApplicationException, DaoException;
}