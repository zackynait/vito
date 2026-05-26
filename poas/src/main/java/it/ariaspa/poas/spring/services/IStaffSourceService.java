package it.ariaspa.poas.spring.services;

import java.sql.Timestamp;
import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.StaffSourceDto;

public interface IStaffSourceService {
	public Set<StaffSourceDto> getStaffs(String codiceTipologiaEnte, String codiceCategoria, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException;
}