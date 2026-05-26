package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.TempoDto;

public interface ITempoService {
	public Set<TempoDto> getTempi() throws ApplicationException, ServiceException, DaoException;
	public Set<TempoDto> getTempiPianiOrganizzativi() throws ApplicationException, ServiceException, DaoException;
	public Set<TempoDto> getTempiByValiditaPianiOrganizzativi() throws ApplicationException, ServiceException, DaoException;
	public TempoDto getTempoByKey(String key) throws ApplicationException, ServiceException, DaoException;
}