package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.TipologiaDocumento;

public interface ITipologiaDocumentoDao {
	public Set<TipologiaDocumento> getTipologieDocumenti() throws ApplicationException, DaoException;
}