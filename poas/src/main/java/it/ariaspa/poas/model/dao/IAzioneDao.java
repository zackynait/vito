package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Azione;

public interface IAzioneDao {
	public Set<Azione> getAzioni(String keyTipologiaEnte, String keyCategoria) throws ApplicationException, DaoException;
	public Set<Azione> getAzioni(String keyTipologiaEnte, String keyCategoria, String keyAzione) throws ApplicationException, DaoException;
}