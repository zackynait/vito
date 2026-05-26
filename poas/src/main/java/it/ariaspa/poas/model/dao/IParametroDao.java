package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Parametro;

public interface IParametroDao {
	public Long getParametriCount() throws ApplicationException, DaoException;
	public Set<Parametro> getParametri(Long currentPage) throws ApplicationException, DaoException;
	public Parametro getParametroByKey(String key) throws ApplicationException, DaoException;
	public Parametro getParametroByNaturalId(String codice) throws ApplicationException, DaoException;
	public void modify(Parametro parametro) throws ApplicationException, DaoException;
}