package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Incarico;

public interface IIncaricoDao {
	public Set<Incarico> getIncarichi(String keyAzione) throws ApplicationException, DaoException;
}