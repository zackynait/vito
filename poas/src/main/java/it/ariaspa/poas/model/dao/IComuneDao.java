package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Comune;

public interface IComuneDao {
	public Set<Comune> getComuni(String keyProvincia) throws ApplicationException, DaoException;
}