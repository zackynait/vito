package it.ariaspa.poas.model.dao;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.DipartimentoFunzionaleFunzione;

public interface IDipartimentoFunzionaleFunzioneDao {
	public DipartimentoFunzionaleFunzione getDipartimentoFunzionaleFunzioneByNaturalId(String keyDipartimentoFunzionale, String keyFunzione) throws ApplicationException, DaoException;
}