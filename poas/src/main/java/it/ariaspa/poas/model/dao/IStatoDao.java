package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Stato;

public interface IStatoDao {
	public Set<Stato> getStati() throws ApplicationException, DaoException;
	public Set<Stato> getStatiIniziali() throws ApplicationException, DaoException;
	public Set<Stato> getStatiFinaliByCriteria(String keyStatoIniziale, String keyTipologiaEnte) throws ApplicationException, DaoException;
	public Stato getStatoByKey(String key) throws ApplicationException, DaoException;
}