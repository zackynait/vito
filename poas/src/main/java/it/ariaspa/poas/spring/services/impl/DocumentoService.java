package it.ariaspa.poas.spring.services.impl;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.dozer.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.IDocumentoDao;
import it.ariaspa.poas.model.entities.Documento;
import it.ariaspa.poas.spring.dto.DocumentoDto;
import it.ariaspa.poas.spring.services.IDocumentoService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class DocumentoService implements IDocumentoService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IDocumentoDao documentoDao;
	
	@Override
	public Long getDocumentiByFiltriCount(String descrizioneFilter, String keyFormatoFilter) throws ApplicationException, ServiceException, DaoException {
		try {
			return documentoDao.getDocumentiByFiltriCount(descrizioneFilter, keyFormatoFilter);
		} catch (ApplicationException exception) {
			throw exception;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<DocumentoDto> getDocumentiByFiltri(String descrizioneFilter, String keyFormatoFilter, Long currentPage) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<DocumentoDto> documentiDto = new LinkedHashSet<>();
			
			Set<Documento> documenti = documentoDao.getDocumentiByFiltri(descrizioneFilter, keyFormatoFilter, currentPage);
			if (Objects.nonNull(documenti)) {
				Iterator<Documento> itDocumenti = documenti.iterator();
				while (itDocumenti.hasNext()) {
					Documento documento = itDocumenti.next();
					
					DocumentoDto documentoDto = mapper.map(documento, DocumentoDto.class);
					documentiDto.add(documentoDto);
				}
			}
			
			return documentiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<DocumentoDto> getDocumenti() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<DocumentoDto> documentiDto = new LinkedHashSet<>();
			
			Set<Documento> documenti = documentoDao.getDocumenti();
			if (Objects.nonNull(documenti)) {
				Iterator<Documento> itDocumenti = documenti.iterator();
				while (itDocumenti.hasNext()) {
					Documento documento = itDocumenti.next();
					
					DocumentoDto documentoDto = mapper.map(documento, DocumentoDto.class);
					documentiDto.add(documentoDto);
				}
			}
			
			return documentiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<DocumentoDto> getDocumentiValidi() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<DocumentoDto> documentiDto = new LinkedHashSet<>();
			
			Set<Documento> documenti = documentoDao.getDocumentiValidi();
			if (Objects.nonNull(documenti)) {
				Iterator<Documento> itDocumenti = documenti.iterator();
				while (itDocumenti.hasNext()) {
					Documento documento = itDocumenti.next();
					
					DocumentoDto documentoDto = mapper.map(documento, DocumentoDto.class);
					documentiDto.add(documentoDto);
				}
			}
			
			return documentiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public DocumentoDto getDocumentoByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			Documento documento = documentoDao.getDocumentoByKey(key);
			return mapper.map(documento, DocumentoDto.class);
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public void insert(DocumentoDto documentoDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Documento documento = mapper.map(documentoDto, Documento.class);
			documentoDao.insert(documento);
		} catch (ApplicationException exception) {
			throw exception;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public void modify(DocumentoDto documentoDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Documento documento = mapper.map(documentoDto, Documento.class);
			documentoDao.modify(documento);
		} catch (ApplicationException exception) {
			throw exception;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public void delete(DocumentoDto documentoDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Documento documento = mapper.map(documentoDto, Documento.class);
			documentoDao.delete(documento);
		} catch (ApplicationException exception) {
			throw exception;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}