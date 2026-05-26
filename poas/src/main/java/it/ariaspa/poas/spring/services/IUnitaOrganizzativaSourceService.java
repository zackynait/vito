package it.ariaspa.poas.spring.services;

import java.sql.Timestamp;
import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.UnitaOrganizzativaSourceDto;

public interface IUnitaOrganizzativaSourceService {
	public Set<UnitaOrganizzativaSourceDto> getUnitaOrganizzative(String codiceTipologiaEnte, String codiceCategoria, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException;
	public UnitaOrganizzativaSourceDto getUnitaOrganizzativaByNaturalId(String codiceUnitaOrganizzativa, String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException;
}