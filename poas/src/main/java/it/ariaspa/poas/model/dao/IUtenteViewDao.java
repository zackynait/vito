package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.UtenteView;

public interface IUtenteViewDao {
	public Set<UtenteView> getUtenti() throws ApplicationException, DaoException;
	public UtenteView getUtenteByCriteria(String codiceFiscale) throws ApplicationException, DaoException;
	public UtenteView getUtenteByCriteria(String codiceFiscale, String username) throws ApplicationException, DaoException;
}