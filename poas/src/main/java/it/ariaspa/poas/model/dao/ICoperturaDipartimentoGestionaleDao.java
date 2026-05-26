package it.ariaspa.poas.model.dao;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.CoperturaDipartimentoGestionale;

public interface ICoperturaDipartimentoGestionaleDao {
	public CoperturaDipartimentoGestionale getCoperturaByKey(String key) throws ApplicationException, DaoException;
	public void modify(CoperturaDipartimentoGestionale coperturaDipartimentoGestionale) throws ApplicationException, DaoException;
	public void deleteByKeyRilevazionePianoOrganizzativo(String key) throws ApplicationException, DaoException;
}