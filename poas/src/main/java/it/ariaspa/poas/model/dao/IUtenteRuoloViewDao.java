package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.UtenteRuoloView;

public interface IUtenteRuoloViewDao {
	public UtenteRuoloView getUtenteRuoloByKey(String key) throws ApplicationException, DaoException;
	public Set<UtenteRuoloView> getUtentiRuoliByCodiceFiscale(String codiceFiscale) throws ApplicationException, DaoException;
}