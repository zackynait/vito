package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.DocumentoDto;

public interface IDocumentoService {
	public Long getDocumentiByFiltriCount(String descrizioneFilter, String keyFormatoFilter) throws ApplicationException, ServiceException, DaoException;
	public Set<DocumentoDto> getDocumentiByFiltri(String descrizioneFilter, String keyFormatoFilter, Long currentPage) throws ApplicationException, ServiceException, DaoException;
	public Set<DocumentoDto> getDocumenti() throws ApplicationException, ServiceException, DaoException;
	public Set<DocumentoDto> getDocumentiValidi() throws ApplicationException, ServiceException, DaoException;
	public DocumentoDto getDocumentoByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public void insert(DocumentoDto documentoDto) throws ApplicationException, ServiceException, DaoException;
	public void modify(DocumentoDto documentoDto) throws ApplicationException, ServiceException, DaoException;
	public void delete(DocumentoDto documentoDto) throws ApplicationException, ServiceException, DaoException;
}