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
import it.ariaspa.poas.model.dao.IContattoDao;
import it.ariaspa.poas.model.entities.Contatto;
import it.ariaspa.poas.spring.dto.ContattoDto;
import it.ariaspa.poas.spring.services.IContattoService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class ContattoService implements IContattoService {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
	private Mapper mapper;
	@Autowired
	private IContattoDao contattoDao;
	
	@Override
	public Long getContattiPresentiCount(String keyEnte, String codiceTipologiaContattoTrascodificato) throws ApplicationException, ServiceException, DaoException {
		try {
			return contattoDao.getContattiPresentiCount(keyEnte, codiceTipologiaContattoTrascodificato);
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
	public Long getContattiByFiltriCount(String keyEnteFilter, String nomeFilter, String cognomeFilter) throws ApplicationException, ServiceException, DaoException {
		try {
			return contattoDao.getContattiByFiltriCount(keyEnteFilter, nomeFilter, cognomeFilter);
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
	public Long getContattiByFiltriCount(String keyEnteFilter, String nomeFilter, String cognomeFilter, String keyTipologiaContatto) throws ApplicationException, ServiceException, DaoException {
		try {
			return contattoDao.getContattiByFiltriCount(keyEnteFilter, nomeFilter, cognomeFilter, keyTipologiaContatto);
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
	public Set<ContattoDto> getContattiByFiltri(String keyEnteFilter, String nomeFilter, String cognomeFilter, Long currentPage) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<ContattoDto> contattiDto = new LinkedHashSet<>();
			
			Set<Contatto> contatti = contattoDao.getContattiByFiltri(keyEnteFilter, nomeFilter, cognomeFilter, currentPage);
			if (Objects.nonNull(contatti)) {
				Iterator<Contatto> itContatti = contatti.iterator();
				while (itContatti.hasNext()) {
					Contatto contatto = itContatti.next();
					
					ContattoDto contattoDto = mapper.map(contatto, ContattoDto.class);
					contattiDto.add(contattoDto);
				}
			}
			
			return contattiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<ContattoDto> getContattiByFiltri(String keyEnteFilter, String nomeFilter, String cognomeFilter, String keyTipologiaContatto, Long currentPage) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<ContattoDto> contattiDto = new LinkedHashSet<>();
			
			Set<Contatto> contatti = contattoDao.getContattiByFiltri(keyEnteFilter, nomeFilter, cognomeFilter, keyTipologiaContatto, currentPage);
			if (Objects.nonNull(contatti)) {
				Iterator<Contatto> itContatti = contatti.iterator();
				while (itContatti.hasNext()) {
					Contatto contatto = itContatti.next();
					
					ContattoDto contattoDto = mapper.map(contatto, ContattoDto.class);
					contattiDto.add(contattoDto);
				}
			}
			
			return contattiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public ContattoDto getContattoByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			Contatto contatto = contattoDao.getContattoByKey(key);
			return mapper.map(contatto, ContattoDto.class);
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public void insert(ContattoDto contattoDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Contatto contatto = mapper.map(contattoDto, Contatto.class);
			contattoDao.insert(contatto);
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
	public void modify(ContattoDto contattoDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Contatto contatto = mapper.map(contattoDto, Contatto.class);
			contattoDao.modify(contatto);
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
	public void delete(ContattoDto contattoDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Contatto contatto = contattoDao.getContattoByKey(contattoDto.getKey());
			contattoDao.delete(contatto);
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