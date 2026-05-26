package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Formato;

public interface IFormatoDao {
	public Set<Formato> getFormati() throws ApplicationException, DaoException;
}