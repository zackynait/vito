package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.StatoControllo;

public interface IStatoControlloDao {
	public Set<StatoControllo> getStati() throws ApplicationException, DaoException;
	public StatoControllo getStatoByKey(String key) throws ApplicationException, DaoException;
}