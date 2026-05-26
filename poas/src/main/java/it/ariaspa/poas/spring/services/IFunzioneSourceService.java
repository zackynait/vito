package it.ariaspa.poas.spring.services;

import java.sql.Timestamp;
import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.FunzioneSourceDto;

public interface IFunzioneSourceService {
	public Set<FunzioneSourceDto> getFunzioni(String codiceCategoria, String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException;
	public Set<FunzioneSourceDto> getFunzioni(String keyPianoOrganizzativo, String codiceCategoria, String codiceTipologiaEnte, String codiceStaffSource, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException;
}