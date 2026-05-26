package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.StatoControlloDto;

public interface IStatoControlloService {
	public Set<StatoControlloDto> getStati() throws ApplicationException, ServiceException, DaoException;
	public StatoControlloDto getStatoByKey(String key) throws ApplicationException, ServiceException, DaoException;
}