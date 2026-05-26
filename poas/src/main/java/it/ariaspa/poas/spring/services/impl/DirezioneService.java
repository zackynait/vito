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
import it.ariaspa.poas.model.dao.IDirezioneDao;
import it.ariaspa.poas.model.entities.Direzione;
import it.ariaspa.poas.spring.dto.DirezioneDto;
import it.ariaspa.poas.spring.services.IDirezioneService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class DirezioneService implements IDirezioneService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IDirezioneDao direzioneDao;
	
	@Override
	public Set<DirezioneDto> getDirezioni(String keyTipologiaEnte) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<DirezioneDto> direzioniDto = new LinkedHashSet<>();
			
			Set<Direzione> direzioni = direzioneDao.getDirezioni(keyTipologiaEnte);
			if (Objects.nonNull(direzioni)) {
				Iterator<Direzione> itDirezioni = direzioni.iterator();
				while (itDirezioni.hasNext()) {
					Direzione direzione = itDirezioni.next();
					
					DirezioneDto direzioneDto = mapper.map(direzione, DirezioneDto.class);
					direzioniDto.add(direzioneDto);
				}
			}
			
			return direzioniDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}