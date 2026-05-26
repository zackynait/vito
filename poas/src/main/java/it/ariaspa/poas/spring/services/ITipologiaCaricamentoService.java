package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.TipologiaCaricamentoDto;

public interface ITipologiaCaricamentoService {
	public Set<TipologiaCaricamentoDto> getTipologieCaricamenti() throws ApplicationException, ServiceException, DaoException;
}