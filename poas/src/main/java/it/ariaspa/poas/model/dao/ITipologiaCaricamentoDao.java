package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.TipologiaCaricamento;

public interface ITipologiaCaricamentoDao {
	public Set<TipologiaCaricamento> getTipologieCaricamenti() throws ApplicationException, DaoException;
}