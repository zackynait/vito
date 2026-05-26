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
import it.ariaspa.poas.model.dao.IStatoRilevazioneDao;
import it.ariaspa.poas.model.entities.StatoRilevazione;
import it.ariaspa.poas.spring.dto.StatoRilevazioneDto;
import it.ariaspa.poas.spring.services.IStatoRilevazioneService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class StatoRilevazioneService implements IStatoRilevazioneService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IStatoRilevazioneDao statoRilevazioneDao;
	
	@Override
	public Set<StatoRilevazioneDto> getStati() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<StatoRilevazioneDto> statiRilevazioniDto = new LinkedHashSet<>();
			
			Set<StatoRilevazione> statiRilevazioni = statoRilevazioneDao.getStati();
			if (Objects.nonNull(statiRilevazioni)) {
				Iterator<StatoRilevazione> itStatiRilevazioni = statiRilevazioni.iterator();
				while (itStatiRilevazioni.hasNext()) {
					StatoRilevazione statoRilevazione = itStatiRilevazioni.next();
					
					StatoRilevazioneDto statoRilevazioneDto = mapper.map(statoRilevazione, StatoRilevazioneDto.class);
					statiRilevazioniDto.add(statoRilevazioneDto);
				}
			}
			
			return statiRilevazioniDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}