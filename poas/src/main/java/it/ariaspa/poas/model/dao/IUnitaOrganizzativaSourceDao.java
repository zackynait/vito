package it.ariaspa.poas.model.dao;

import java.sql.Timestamp;
import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.UnitaOrganizzativaSource;

public interface IUnitaOrganizzativaSourceDao {
	public Set<UnitaOrganizzativaSource> getUnitaOrganizzative(String codiceTipologiaEnte, String codiceCategoria, Timestamp dataInserimento) throws ApplicationException, DaoException;
	public UnitaOrganizzativaSource getUnitaOrganizzativaByNaturalId(String codiceUnitaOrganizzativa, String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, DaoException;
}