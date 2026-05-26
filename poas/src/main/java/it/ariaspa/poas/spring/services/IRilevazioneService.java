package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.RilevazioneDto;

public interface IRilevazioneService {
	public Long getRilevazioniByFilterCount() throws ApplicationException, ServiceException, DaoException;
	public Set<RilevazioneDto> getRilevazioniByFilter(Long currentPage) throws ApplicationException, ServiceException, DaoException;
	public Set<RilevazioneDto> getRilevazioni() throws ApplicationException, ServiceException, DaoException;
	public Set<RilevazioneDto> getRilevazioniByKeyTempo(String keyTempo) throws ApplicationException, ServiceException, DaoException;
	public RilevazioneDto getRilevazioneByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public RilevazioneDto getRilevazioneByDataRilevazione(String dataRilevazione) throws ApplicationException, ServiceException, DaoException;
	public Long create(RilevazioneDto rilevazioneDto) throws ApplicationException, ServiceException, DaoException;
	public void modify(RilevazioneDto rilevazioneDto) throws ApplicationException, ServiceException, DaoException;
	public void delete(RilevazioneDto rilevazioneDto) throws ApplicationException, ServiceException, DaoException;
}