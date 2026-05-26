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
import it.ariaspa.poas.model.dao.IStatoControlloDao;
import it.ariaspa.poas.model.entities.StatoControllo;
import it.ariaspa.poas.spring.dto.StatoControlloDto;
import it.ariaspa.poas.spring.services.IStatoControlloService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class StatoControlloService implements IStatoControlloService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IStatoControlloDao statoControlloDao;
	
	@Override
	public Set<StatoControlloDto> getStati() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<StatoControlloDto> statiControlliDto = new LinkedHashSet<>();
			
			Set<StatoControllo> statiControlli = statoControlloDao.getStati();
			if (Objects.nonNull(statiControlli)) {
				Iterator<StatoControllo> itStatiControlli = statiControlli.iterator();
				while (itStatiControlli.hasNext()) {
					StatoControllo statoControllo = itStatiControlli.next();
					
					StatoControlloDto statoControlloDto = mapper.map(statoControllo, StatoControlloDto.class);
					statiControlliDto.add(statoControlloDto);
				}
			}
			
			return statiControlliDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public StatoControlloDto getStatoByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			StatoControllo statoControllo = statoControlloDao.getStatoByKey(key);
			
			StatoControlloDto statoControlloDto = null;
			if (Objects.nonNull(statoControllo)) statoControlloDto = mapper.map(statoControllo, StatoControlloDto.class);
			
			return statoControlloDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}