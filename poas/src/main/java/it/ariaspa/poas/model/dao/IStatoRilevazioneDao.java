package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.StatoRilevazione;

public interface IStatoRilevazioneDao {
	public Set<StatoRilevazione> getStati() throws ApplicationException, DaoException;
	public StatoRilevazione getStatoByKey(String key) throws ApplicationException, DaoException;
}