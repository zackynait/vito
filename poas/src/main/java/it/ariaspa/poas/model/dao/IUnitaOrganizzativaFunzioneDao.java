package it.ariaspa.poas.model.dao;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.UnitaOrganizzativaFunzione;

public interface IUnitaOrganizzativaFunzioneDao {
	public UnitaOrganizzativaFunzione getUnitaOrganizzativaFunzioneByNaturalId(String keyUnitaOrganizzativa, String codiceFunzioneSource) throws ApplicationException, DaoException;
}