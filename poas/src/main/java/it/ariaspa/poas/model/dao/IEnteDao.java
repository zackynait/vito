package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Ente;

public interface IEnteDao {
	public Set<Ente> getEnti() throws ApplicationException, DaoException;
	public Set<Ente> getEntiValidiByCriteria(Integer periodoDa, Integer periodoA) throws ApplicationException, DaoException;
	public Set<Ente> getEntiValidiByCriteria(String keyTempo) throws ApplicationException, DaoException;
	public Set<Ente> getEntiAssociatiByCriteria(String keyDirezione, String flagReale) throws ApplicationException, DaoException;
	public Set<Ente> getEntiByCriteria(String keyTipologiaEnte) throws ApplicationException, DaoException;
	public Set<Ente> getEntiByCriteria(String keyStatoIniziale, String keyTipologiaEnte) throws ApplicationException, DaoException;
	public Set<Ente> getRilevazioniEntiByCriteria(String keyTempo, String keyRilevazione, String keyTipologiaEnte) throws ApplicationException, DaoException;
	public Ente getEnteByKey(String key) throws ApplicationException, DaoException;
	public Ente getEnteValidoByCodice(String codiceEnte) throws ApplicationException, DaoException;
}