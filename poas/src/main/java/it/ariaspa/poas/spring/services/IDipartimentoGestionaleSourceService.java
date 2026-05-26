package it.ariaspa.poas.spring.services;

import java.sql.Timestamp;
import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.DipartimentoGestionaleSourceDto;

public interface IDipartimentoGestionaleSourceService {
	public Set<DipartimentoGestionaleSourceDto> getDipartimentiByCodiceTipologiaEnte(String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException;
}