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
import it.ariaspa.poas.model.dao.IAvvisoDao;
import it.ariaspa.poas.model.entities.Avviso;
import it.ariaspa.poas.spring.dto.AvvisoDto;
import it.ariaspa.poas.spring.services.IAvvisoService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class AvvisoService implements IAvvisoService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IAvvisoDao avvisoDao;
	
	@Override
	public Set<AvvisoDto> getAvvisi() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<AvvisoDto> avvisiDto = new LinkedHashSet<>();
			
			Set<Avviso> avvisi = avvisoDao.getAvvisi();
			if (Objects.nonNull(avvisi)) {
				Iterator<Avviso> itAvvisi = avvisi.iterator();
				while (itAvvisi.hasNext()) {
					Avviso avviso = itAvvisi.next();
					
					AvvisoDto avvisoDto = mapper.map(avviso, AvvisoDto.class);
					avvisiDto.add(avvisoDto);
				}
			}
			
			return avvisiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public void insert(AvvisoDto avvisoDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Avviso avviso = mapper.map(avvisoDto, Avviso.class);
			avvisoDao.insert(avviso);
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
	public void modify(AvvisoDto avvisoDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Avviso avviso = mapper.map(avvisoDto, Avviso.class);
			avvisoDao.modify(avviso);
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
	public void delete(AvvisoDto avvisoDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Avviso avviso = avvisoDao.getAvvisoByKey(avvisoDto.getKey());
			avvisoDao.delete(avviso);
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