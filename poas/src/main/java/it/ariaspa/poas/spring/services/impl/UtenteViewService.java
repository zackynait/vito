package it.ariaspa.poas.spring.services.impl;

import java.util.Objects;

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
import it.ariaspa.poas.model.dao.IUtenteViewDao;
import it.ariaspa.poas.model.entities.UtenteView;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IUtenteViewService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class UtenteViewService implements IUtenteViewService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
    private IUtenteViewDao utenteViewDao;
	
	@Override
	public UtenteViewDto getUtenteByCriteria(String codiceFiscale) throws ApplicationException, ServiceException, DaoException {
		try {
			UtenteView utente = utenteViewDao.getUtenteByCriteria(codiceFiscale);
			
			UtenteViewDto utenteViewDto = null;
			if (Objects.nonNull(utente)) utenteViewDto = mapper.map(utente, UtenteViewDto.class);
			
			return utenteViewDto;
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
	public UtenteViewDto getUtenteByCriteria(String codiceFiscale, String username) throws ApplicationException, ServiceException, DaoException {
		try {
			UtenteView utente = utenteViewDao.getUtenteByCriteria(codiceFiscale, username);

			UtenteViewDto utenteViewDto = null;
			if (Objects.nonNull(utente)) utenteViewDto = mapper.map(utente, UtenteViewDto.class);
			
			return utenteViewDto;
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