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
import it.ariaspa.poas.model.dao.IUtenteRuoloViewDao;
import it.ariaspa.poas.model.entities.UtenteRuoloView;
import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;
import it.ariaspa.poas.spring.services.IUtenteRuoloViewService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class UtenteRuoloViewService implements IUtenteRuoloViewService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
    private Mapper mapper;
	@Autowired
    private IUtenteRuoloViewDao utenteRuoloViewDao;
	
	@Override
	public UtenteRuoloViewDto getUtenteRuoloByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			UtenteRuoloView utenteRuoloView = utenteRuoloViewDao.getUtenteRuoloByKey(key);
			
			UtenteRuoloViewDto utenteRuoloViewDto = null;
			if (Objects.nonNull(utenteRuoloView)) utenteRuoloViewDto = mapper.map(utenteRuoloView, UtenteRuoloViewDto.class);
			
			return utenteRuoloViewDto;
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
	public Set<UtenteRuoloViewDto> getUtentiRuoliByCodiceFiscale(String codiceFiscale) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<UtenteRuoloViewDto> utentiRuoliViewDto = new LinkedHashSet<>();
			
			Set<UtenteRuoloView> utentiRuoli = utenteRuoloViewDao.getUtentiRuoliByCodiceFiscale(codiceFiscale);
			if (Objects.nonNull(utentiRuoli)) {
				Iterator<UtenteRuoloView> itUtentiRuoli = utentiRuoli.iterator();
				while (itUtentiRuoli.hasNext()) {
					UtenteRuoloView utenteRuoloView = itUtentiRuoli.next();
					
					UtenteRuoloViewDto utenteRuoloViewDto = mapper.map(utenteRuoloView, UtenteRuoloViewDto.class);
					utentiRuoliViewDto.add(utenteRuoloViewDto);
				}
			}
			
			return utentiRuoliViewDto;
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