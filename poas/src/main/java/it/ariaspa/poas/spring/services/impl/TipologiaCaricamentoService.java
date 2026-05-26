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
import it.ariaspa.poas.model.dao.ITipologiaCaricamentoDao;
import it.ariaspa.poas.model.entities.TipologiaCaricamento;
import it.ariaspa.poas.spring.dto.TipologiaCaricamentoDto;
import it.ariaspa.poas.spring.services.ITipologiaCaricamentoService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class TipologiaCaricamentoService implements ITipologiaCaricamentoService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private ITipologiaCaricamentoDao tipologiaCaricamentoDao;
	
	@Override
	public Set<TipologiaCaricamentoDto> getTipologieCaricamenti() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<TipologiaCaricamentoDto> tipologieCaricamentiDto = new LinkedHashSet<>();
			
			Set<TipologiaCaricamento> tipologieCaricamenti = tipologiaCaricamentoDao.getTipologieCaricamenti();
			if (Objects.nonNull(tipologieCaricamenti)) {
				Iterator<TipologiaCaricamento> itTipologieCaricamenti = tipologieCaricamenti.iterator();
				while (itTipologieCaricamenti.hasNext()) {
					TipologiaCaricamento tipologiaCaricamento = itTipologieCaricamenti.next();
					
					TipologiaCaricamentoDto tipologiaCaricamentoDto = mapper.map(tipologiaCaricamento, TipologiaCaricamentoDto.class);
					tipologieCaricamentiDto.add(tipologiaCaricamentoDto);
				}
			}
			
			return tipologieCaricamentiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}