package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Documento;

public interface IDocumentoDao {
	public Long getDocumentiByFiltriCount(String descrizioneFilter, String keyFormatoFilter) throws ApplicationException, DaoException;
	public Set<Documento> getDocumentiByFiltri(String descrizioneFilter, String keyFormatoFilter, Long currentPage) throws ApplicationException, DaoException;
	public Set<Documento> getDocumenti() throws ApplicationException, DaoException;
	public Set<Documento> getDocumentiValidi() throws ApplicationException, DaoException;
	public Documento getDocumentoByKey(String key) throws ApplicationException, DaoException;
	public void insert(Documento documento) throws ApplicationException, DaoException;
	public void modify(Documento documento) throws ApplicationException, DaoException;
	public void delete(Documento documento) throws ApplicationException, DaoException;
}