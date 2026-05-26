package it.ariaspa.poas.model.dao;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.DocumentoRuolo;

public interface IDocumentoRuoloDao {
	public DocumentoRuolo getDocumentoRuoloByNaturalId(String keyDocumento, String keyRuolo) throws ApplicationException, DaoException;
}