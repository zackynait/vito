package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Versione;

public interface IVersioneDao {
	public Set<Versione> getVersioni() throws ApplicationException, DaoException;
	public Set<Versione> getVersioniByCriteria(String keyEnte, String keyTempo) throws ApplicationException, DaoException;
	public Versione getVersioneByKey(String key) throws ApplicationException, DaoException;
}