package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.ParametroDto;

public interface IParametroService {
	public Long getParametriCount() throws ApplicationException, ServiceException, DaoException;
	public Set<ParametroDto> getParametri(Long currentPage) throws ApplicationException, ServiceException, DaoException;
	public ParametroDto getParametroByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public void modify(ParametroDto parametroDto) throws ApplicationException, ServiceException, DaoException;
}