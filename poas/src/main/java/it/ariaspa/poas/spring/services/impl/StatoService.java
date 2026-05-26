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
import it.ariaspa.poas.model.dao.IStatoDao;
import it.ariaspa.poas.model.entities.Stato;
import it.ariaspa.poas.spring.dto.StatoDto;
import it.ariaspa.poas.spring.services.IStatoService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class StatoService implements IStatoService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IStatoDao statoDao;
	
	@Override
	public Set<StatoDto> getStati() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<StatoDto> statiDto = new LinkedHashSet<>();
			
			Set<Stato> stati = statoDao.getStati();
			if (Objects.nonNull(stati)) {
				Iterator<Stato> itStati = stati.iterator();
				while (itStati.hasNext()) {
					Stato stato = itStati.next();
					
					StatoDto statoDto = mapper.map(stato, StatoDto.class);
					statiDto.add(statoDto);
				}
			}
			
			return statiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<StatoDto> getStatiIniziali() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<StatoDto> statiDto = new LinkedHashSet<>();
			
			Set<Stato> stati = statoDao.getStatiIniziali();
			if (Objects.nonNull(stati)) {
				Iterator<Stato> itStati = stati.iterator();
				while (itStati.hasNext()) {
					Stato stato = itStati.next();
					
					StatoDto statoDto = mapper.map(stato, StatoDto.class);
					statiDto.add(statoDto);
				}
			}
			
			return statiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<StatoDto> getStatiFinaliByCriteria(String keyStatoIniziale, String keyTipologiaEnte) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<StatoDto> statiDto = new LinkedHashSet<>();
			
			Set<Stato> stati = statoDao.getStatiFinaliByCriteria(keyStatoIniziale, keyTipologiaEnte);
			if (Objects.nonNull(stati)) {
				Iterator<Stato> itStati = stati.iterator();
				while (itStati.hasNext()) {
					Stato stato = itStati.next();
					
					StatoDto statoDto = mapper.map(stato, StatoDto.class);
					statiDto.add(statoDto);
				}
			}
			
			return statiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public StatoDto getStatoByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			Stato stato = statoDao.getStatoByKey(key);
			
			StatoDto statoDto = null;
			if (Objects.nonNull(stato)) statoDto = mapper.map(stato, StatoDto.class);
			
			return statoDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}