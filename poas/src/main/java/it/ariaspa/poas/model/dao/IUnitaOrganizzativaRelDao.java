package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.UnitaOrganizzativaRel;

public interface IUnitaOrganizzativaRelDao {
	public Set<UnitaOrganizzativaRel> getUnitaOrganizzativeLivello2ByUnitaOrganizzativaLivello1(String keyUnitaOrganizzativaLivello1) throws ApplicationException, DaoException;
}