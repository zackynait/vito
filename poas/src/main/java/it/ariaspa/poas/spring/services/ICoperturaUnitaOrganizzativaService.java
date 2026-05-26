package it.ariaspa.poas.spring.services;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.CoperturaUnitaOrganizzativaDto;

public interface ICoperturaUnitaOrganizzativaService {
	public CoperturaUnitaOrganizzativaDto getCoperturaUnitaOrganizzativaByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public void modify(CoperturaUnitaOrganizzativaDto coperturaUnitaOrganizzativaDto) throws ApplicationException, ServiceException, DaoException;
}