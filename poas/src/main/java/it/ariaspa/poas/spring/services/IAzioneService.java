package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.AzioneDto;

public interface IAzioneService {
	public Set<AzioneDto> getAzioni(String keyTipologiaEnte, String keyCategoria) throws ApplicationException, ServiceException, DaoException;
	public Set<AzioneDto> getAzioni(String keyTipologiaEnte, String keyCategoria, String keyAzione) throws ApplicationException, ServiceException, DaoException;
}