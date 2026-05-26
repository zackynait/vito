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
import it.ariaspa.poas.model.dao.ITipologiaEnteDao;
import it.ariaspa.poas.model.entities.TipologiaEnte;
import it.ariaspa.poas.spring.dto.TipologiaEnteDto;
import it.ariaspa.poas.spring.services.ITipologiaEnteService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class TipologiaEnteService implements ITipologiaEnteService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private ITipologiaEnteDao tipologiaEnteDao;
	
	@Override
	public Set<TipologiaEnteDto> getTipologieEnti() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<TipologiaEnteDto> tipologieEntiDto = new LinkedHashSet<>();
			
			Set<TipologiaEnte> tipologieEnti = tipologiaEnteDao.getTipologieEnti();
			if (Objects.nonNull(tipologieEnti)) {
				Iterator<TipologiaEnte> itTipologieEnti = tipologieEnti.iterator();
				while (itTipologieEnti.hasNext()) {
					TipologiaEnte tipologiaEnte = itTipologieEnti.next();
					
					TipologiaEnteDto tipologiaEnteDto = mapper.map(tipologiaEnte, TipologiaEnteDto.class);
					tipologieEntiDto.add(tipologiaEnteDto);
				}
			}
			
			return tipologieEntiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public TipologiaEnteDto getTipologiaEnteByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			TipologiaEnte tipologiaEnte = tipologiaEnteDao.getTipologiaEnteByKey(key);
			
			TipologiaEnteDto tipologiaEnteDto = null;
			if (Objects.nonNull(tipologiaEnte)) tipologiaEnteDto = mapper.map(tipologiaEnte, TipologiaEnteDto.class);
			
			return tipologiaEnteDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}