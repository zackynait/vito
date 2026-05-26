package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Rilevazione;

public interface IRilevazioneDao {
	public String getLastRilevazione() throws ApplicationException, DaoException;
	public Long getRilevazioniByFilterCount() throws ApplicationException, DaoException;
	public Set<Rilevazione> getRilevazioniByFilter(Long currentPage) throws ApplicationException, DaoException;
	public Set<Rilevazione> getRilevazioni() throws ApplicationException, DaoException;
	public Set<Rilevazione> getRilevazioniByKeyTempo(String keyTempo) throws ApplicationException, DaoException;
	public Rilevazione getRilevazioneByKey(String key) throws ApplicationException, DaoException;
	public Rilevazione getRilevazioneByDataRilevazione(String dataRilevazione) throws ApplicationException, DaoException;
	public Long create(Rilevazione rilevazione) throws ApplicationException, DaoException;
	public void modify(Rilevazione rilevazione) throws ApplicationException, DaoException;
	public void delete(Rilevazione rilevazione) throws ApplicationException, DaoException;
}