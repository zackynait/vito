package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Avviso;

public interface IAvvisoDao {
	public Avviso getAvvisoByKey(String key) throws ApplicationException, DaoException;
	public Set<Avviso> getAvvisi() throws ApplicationException, DaoException;
	public void insert(Avviso avviso) throws ApplicationException, DaoException;
	public void modify(Avviso avviso) throws ApplicationException, DaoException;
	public void delete(Avviso avviso) throws ApplicationException, DaoException;
}