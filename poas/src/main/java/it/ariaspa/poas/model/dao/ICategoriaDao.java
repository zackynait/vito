package it.ariaspa.poas.model.dao;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Categoria;

public interface ICategoriaDao {
	public Categoria getCategoriaByKey(String key) throws ApplicationException, DaoException;
}