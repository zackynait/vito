package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.AvvisoDto;

public interface IAvvisoService {
	public Set<AvvisoDto> getAvvisi() throws ApplicationException, ServiceException, DaoException;
	public void insert(AvvisoDto avvisoDto) throws ApplicationException, ServiceException, DaoException;
	public void modify(AvvisoDto avvisoDto) throws ApplicationException, ServiceException, DaoException;
	public void delete(AvvisoDto avvisoDto) throws ApplicationException, ServiceException, DaoException;
}