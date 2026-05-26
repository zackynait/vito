package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.StatoDto;

public interface IStatoService {
	public Set<StatoDto> getStati() throws ApplicationException, ServiceException, DaoException;
	public Set<StatoDto> getStatiIniziali() throws ApplicationException, ServiceException, DaoException;
	public Set<StatoDto> getStatiFinaliByCriteria(String keyStatoIniziale, String keyTipologiaEnte) throws ApplicationException, ServiceException, DaoException;
	public StatoDto getStatoByKey(String key) throws ApplicationException, ServiceException, DaoException;
}