package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;

public interface IUtenteRuoloViewService {
	public UtenteRuoloViewDto getUtenteRuoloByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public Set<UtenteRuoloViewDto> getUtentiRuoliByCodiceFiscale(String codiceFiscale) throws ApplicationException, ServiceException, DaoException;
}