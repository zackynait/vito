package it.ariaspa.poas.model.dao;

import java.sql.Timestamp;
import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.PresidioSource;

public interface IPresidioSourceDao {
	public Set<PresidioSource> getPresidi(String codiceEnte, Timestamp dataInserimento) throws ApplicationException, DaoException;
	public PresidioSource getPresidioByNaturalId(String codicePresidio, String codiceEnte, Timestamp dataInserimento) throws ApplicationException, DaoException;
}