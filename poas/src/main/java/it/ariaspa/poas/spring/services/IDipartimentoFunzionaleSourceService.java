package it.ariaspa.poas.spring.services;

import java.sql.Timestamp;
import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.DipartimentoFunzionaleSourceDto;

public interface IDipartimentoFunzionaleSourceService {
	public Set<DipartimentoFunzionaleSourceDto> getDipartimentiByCriteria(String codiceCategoria, String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException;
}