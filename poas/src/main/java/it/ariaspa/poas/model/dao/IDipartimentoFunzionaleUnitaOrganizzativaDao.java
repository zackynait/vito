package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.DipartimentoFunzionaleUnitaOrganizzativa;

public interface IDipartimentoFunzionaleUnitaOrganizzativaDao {
	public Set<DipartimentoFunzionaleUnitaOrganizzativa> getUnitaOrganizzativeByCriteria(String keyPianoOrganizzativo, String codiceDipartimentoFunzionale) throws ApplicationException, DaoException;
	public DipartimentoFunzionaleUnitaOrganizzativa getDipartimentoFunzionaleUnitaOrganizzativaByNaturalId(String keyDipartimentoFunzionale, String keyUnitaOrganizzativa) throws ApplicationException, DaoException;
}