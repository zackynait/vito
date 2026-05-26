package it.ariaspa.poas.spring.services;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.ProceduraDto;

public interface IProceduraService {
	public ProceduraDto getProceduraByCodiceProcedura(String codiceProcedura) throws ApplicationException, ServiceException, DaoException;
}