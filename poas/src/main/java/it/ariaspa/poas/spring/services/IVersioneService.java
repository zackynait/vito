package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.VersioneDto;

public interface IVersioneService {
	public Set<VersioneDto> getVersioni() throws ApplicationException, ServiceException, DaoException;
	public Set<VersioneDto> getVersioniByCriteria(String keyEnte, String keyTempo) throws ApplicationException, ServiceException, DaoException;
	public VersioneDto getVersioneByKey(String key) throws ApplicationException, ServiceException, DaoException;
}