package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.DirezioneDto;

public interface IDirezioneService {
	public Set<DirezioneDto> getDirezioni(String keyTipologiaEnte) throws ApplicationException, ServiceException, DaoException;
}