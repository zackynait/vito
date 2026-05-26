package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.TipologiaCoperturaDto;

public interface ITipologiaCoperturaService {
	public Set<TipologiaCoperturaDto> getTipologieCopertureValide(String keyCategoria, String dataRilevazione) throws ApplicationException, ServiceException, DaoException;
}