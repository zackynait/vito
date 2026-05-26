package it.ariaspa.poas.model.dao;

import java.sql.Timestamp;
import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.DipartimentoGestionaleSource;

public interface IDipartimentoGestionaleSourceDao {
	public Set<DipartimentoGestionaleSource> getDipartimentiByCodiceTipologiaEnte(String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, DaoException;
	public DipartimentoGestionaleSource getDipartimentoByNaturalId(String codiceDipartimento, String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, DaoException;
}