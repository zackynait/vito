package it.ariaspa.poas.model.dao;

import java.util.Set;

import javax.persistence.Tuple;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;

public interface ITipologiaCoperturaDao {
	public Set<Tuple> getTipologieCopertureValide(String keyCategoria, String dataRilevazione) throws ApplicationException, DaoException;
}