package it.ariaspa.poas.model.dao;

import java.sql.Timestamp;
import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.FunzioneSource;

public interface IFunzioneSourceDao {
	public Set<FunzioneSource> getFunzioni(String codiceCategoria, String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, DaoException;
	public Set<FunzioneSource> getFunzioni(String keyPianoOrganizzativo, String codiceCategoria, String codiceTipologiaEnte, String codiceStaffSource, Timestamp dataInserimento) throws ApplicationException, DaoException;
	public FunzioneSource getFunzioneByNaturalId(String codiceFunzioneSource, Timestamp dataInserimento) throws ApplicationException, DaoException;
}