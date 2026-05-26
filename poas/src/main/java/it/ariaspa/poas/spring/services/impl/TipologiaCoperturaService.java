package it.ariaspa.poas.spring.services.impl;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

import javax.persistence.Tuple;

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
import it.ariaspa.poas.model.dao.ITipologiaCoperturaDao;
import it.ariaspa.poas.model.entities.TipologiaCopertura;
import it.ariaspa.poas.spring.dto.TipologiaCoperturaDto;
import it.ariaspa.poas.spring.services.ITipologiaCoperturaService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class TipologiaCoperturaService implements ITipologiaCoperturaService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private ITipologiaCoperturaDao tipologiaCoperturaDao;
	
	@Override
	public Set<TipologiaCoperturaDto> getTipologieCopertureValide(String keyCategoria, String dataRilevazione) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<TipologiaCoperturaDto> tipologieCopertureDto = new LinkedHashSet<>();
			
			Set<Tuple> tuples = tipologiaCoperturaDao.getTipologieCopertureValide(keyCategoria, dataRilevazione);
			if (Objects.nonNull(tuples)) {
				Iterator<Tuple> itTuples = tuples.iterator();
				while (itTuples.hasNext()) {
					Tuple tuple = itTuples.next();
					
					TipologiaCopertura tipologiaCopertura = (TipologiaCopertura) tuple.get(0);
					String flagTitolareAttivo = (String) tuple.get(1);
					
					TipologiaCoperturaDto tipologiaCoperturaDto = mapper.map(tipologiaCopertura, TipologiaCoperturaDto.class);
					tipologiaCoperturaDto.setFlagTitolareAttivo(flagTitolareAttivo);
					
					tipologieCopertureDto.add(tipologiaCoperturaDto);
				}
			}
			
			return tipologieCopertureDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}