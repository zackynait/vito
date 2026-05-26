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
import it.ariaspa.poas.model.dao.IComuneDao;
import it.ariaspa.poas.model.entities.Comune;
import it.ariaspa.poas.spring.dto.ComuneDto;
import it.ariaspa.poas.spring.services.IComuneService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class ComuneService implements IComuneService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IComuneDao comuneDao;
	
	@Override
	public Set<ComuneDto> getComuni(String keyProvincia) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<ComuneDto> comuniDto = new LinkedHashSet<>();
			
			Set<Comune> comuni = comuneDao.getComuni(keyProvincia);
			if (Objects.nonNull(comuni)) {
				Iterator<Comune> itComuni = comuni.iterator();
				while (itComuni.hasNext()) {
					Comune comune = itComuni.next();
					
					ComuneDto provinciaDto = mapper.map(comune, ComuneDto.class);
					comuniDto.add(provinciaDto);
				}
			}
			
			return comuniDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}