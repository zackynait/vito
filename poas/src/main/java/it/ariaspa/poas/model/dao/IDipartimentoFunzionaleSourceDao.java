package it.ariaspa.poas.model.dao;

import java.sql.Timestamp;
import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.DipartimentoFunzionaleSource;

public interface IDipartimentoFunzionaleSourceDao {
	public Set<DipartimentoFunzionaleSource> getDipartimentiByCriteria(String codiceCategoria, String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, DaoException;
	public DipartimentoFunzionaleSource getDipartimentoByNaturalId(String codiceDipartimentoFunzionale, String codiceCategoria, Timestamp dataInserimento) throws ApplicationException, DaoException;
}