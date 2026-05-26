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
import it.ariaspa.poas.model.dao.IProceduraDao;
import it.ariaspa.poas.model.entities.Procedura;
import it.ariaspa.poas.spring.dto.ProceduraDto;
import it.ariaspa.poas.spring.services.IProceduraService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class ProceduraService implements IProceduraService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IProceduraDao proceduraDao;
	
	@Override
	public ProceduraDto getProceduraByCodiceProcedura(String codiceProcedura) throws ApplicationException, ServiceException, DaoException {
		try {
			Procedura procedura = proceduraDao.getProceduraByCodiceProcedura(codiceProcedura);
			return mapper.map(procedura, ProceduraDto.class);
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}