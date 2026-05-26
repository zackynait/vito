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
import it.ariaspa.poas.model.dao.IAzioneDao;
import it.ariaspa.poas.model.entities.Azione;
import it.ariaspa.poas.spring.dto.AzioneDto;
import it.ariaspa.poas.spring.services.IAzioneService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class AzioneService implements IAzioneService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IAzioneDao azioneDao;
	
	@Override
	public Set<AzioneDto> getAzioni(String keyTipologiaEnte, String keyCategoria) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<AzioneDto> azioniDto = new LinkedHashSet<>();
			
			Set<Azione> azioni = azioneDao.getAzioni(keyTipologiaEnte, keyCategoria);
			if (Objects.nonNull(azioni)) {
				Iterator<Azione> itAzioni = azioni.iterator();
				while (itAzioni.hasNext()) {
					Azione azione = itAzioni.next();
					
					AzioneDto azioneDto = mapper.map(azione, AzioneDto.class);
					azioniDto.add(azioneDto);
				}
			}
			
			return azioniDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<AzioneDto> getAzioni(String keyTipologiaEnte, String keyCategoria, String keyAzione) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<AzioneDto> azioniDto = new LinkedHashSet<>();
			
			Set<Azione> azioni = azioneDao.getAzioni(keyTipologiaEnte, keyCategoria, keyAzione);
			if (Objects.nonNull(azioni)) {
				Iterator<Azione> itAzioni = azioni.iterator();
				while (itAzioni.hasNext()) {
					Azione azione = itAzioni.next();
					
					AzioneDto azioneDto = mapper.map(azione, AzioneDto.class);
					azioniDto.add(azioneDto);
				}
			}
			
			return azioniDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}