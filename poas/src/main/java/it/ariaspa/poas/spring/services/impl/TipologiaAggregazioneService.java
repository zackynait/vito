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
import it.ariaspa.poas.model.dao.ITipologiaAggregazioneDao;
import it.ariaspa.poas.model.entities.TipologiaAggregazione;
import it.ariaspa.poas.spring.dto.TipologiaAggregazioneDto;
import it.ariaspa.poas.spring.services.ITipologiaAggregazioneService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class TipologiaAggregazioneService implements ITipologiaAggregazioneService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private ITipologiaAggregazioneDao tipologiaAggregazioneDao;
	
	@Override
	public Set<TipologiaAggregazioneDto> getTipologieAggregazioneByCriteria(String keyRuolo) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<TipologiaAggregazioneDto> tipologieAggregazioneDto = new LinkedHashSet<>();
			
			Set<TipologiaAggregazione> tipologieAggregazione = tipologiaAggregazioneDao.getTipologieAggregazioneByCriteria(keyRuolo);
			if (Objects.nonNull(tipologieAggregazione)) {
				Iterator<TipologiaAggregazione> itTipologieAggregazione = tipologieAggregazione.iterator();
				while (itTipologieAggregazione.hasNext()) {
					TipologiaAggregazione tipologiaAggregazione = itTipologieAggregazione.next();
					
					TipologiaAggregazioneDto tipologiaAggregazioneDto = mapper.map(tipologiaAggregazione, TipologiaAggregazioneDto.class);
					tipologieAggregazioneDto.add(tipologiaAggregazioneDto);
				}
			}
			
			return tipologieAggregazioneDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public TipologiaAggregazioneDto getTipologiaAggregazioneByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			TipologiaAggregazione tipologiaAggregazione = tipologiaAggregazioneDao.getTipologiaAggregazioneByKey(key);
			return mapper.map(tipologiaAggregazione, TipologiaAggregazioneDto.class);
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}