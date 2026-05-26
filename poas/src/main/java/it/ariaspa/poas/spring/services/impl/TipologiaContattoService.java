package it.ariaspa.poas.spring.services.impl;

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
import it.ariaspa.poas.model.dao.ITipologiaContattoDao;
import it.ariaspa.poas.model.entities.TipologiaContatto;
import it.ariaspa.poas.spring.dto.TipologiaContattoDto;
import it.ariaspa.poas.spring.services.ITipologiaContattoService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class TipologiaContattoService implements ITipologiaContattoService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private ITipologiaContattoDao tipologiaContattoDao;
	
	@Override
	public TipologiaContattoDto getTipologiaContattoByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			TipologiaContatto tipologiaContatto = tipologiaContattoDao.getTipologiaContattoByKey(key);
			return mapper.map(tipologiaContatto, TipologiaContattoDto.class);
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}