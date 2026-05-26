package it.ariaspa.poas.model.dao;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.CoperturaDipartimentoFunzionale;

public interface ICoperturaDipartimentoFunzionaleDao {
	public CoperturaDipartimentoFunzionale getCoperturaByKey(String key) throws ApplicationException, DaoException;
	public void modify(CoperturaDipartimentoFunzionale coperturaDipartimentoFunzionale) throws ApplicationException, DaoException;
	public void deleteByKeyRilevazionePianoOrganizzativo(String key) throws ApplicationException, DaoException;
}