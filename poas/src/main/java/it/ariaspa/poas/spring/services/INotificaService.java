package it.ariaspa.poas.spring.services;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.NotificaDto;

public interface INotificaService {
	public NotificaDto getNotificaByCodiceTrascodificato(String codiceTrascodificato) throws ApplicationException, ServiceException, DaoException;
}