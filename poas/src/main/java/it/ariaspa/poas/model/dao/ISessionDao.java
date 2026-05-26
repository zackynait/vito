package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Session;

public interface ISessionDao {
	public Set<String> getUsernames() throws ApplicationException, DaoException;
	public Set<Session> getSessions() throws ApplicationException, DaoException;
	public Set<Session> getSessionsByUsername(String username) throws ApplicationException, DaoException;
	public Session getSessionByNaturalId(String codice) throws ApplicationException, DaoException;
	public void deleteByNaturalId(String codice) throws ApplicationException, DaoException;
	public void insert(Session session) throws ApplicationException, DaoException;
	public void update(Session session) throws ApplicationException, DaoException;
	public void delete(Session session) throws ApplicationException, DaoException;
}