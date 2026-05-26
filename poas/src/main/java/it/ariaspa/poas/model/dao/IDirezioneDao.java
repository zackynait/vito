package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Direzione;

public interface IDirezioneDao {
	public Set<Direzione> getDirezioni(String keyTipologiaEnte) throws ApplicationException, DaoException;
}