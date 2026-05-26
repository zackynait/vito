package it.ariaspa.poas.model.dao;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Notifica;

public interface INotificaDao {
	public Notifica getNotificaByCodiceTrascodificato(String codiceTrascodificato) throws ApplicationException, DaoException;
}