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
import it.ariaspa.poas.model.dao.IIncaricoDao;
import it.ariaspa.poas.model.entities.Incarico;
import it.ariaspa.poas.spring.dto.IncaricoDto;
import it.ariaspa.poas.spring.services.IIncaricoService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class IncaricoService implements IIncaricoService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IIncaricoDao incaricoDao;
	
	@Override
	public Set<IncaricoDto> getIncarichi(String keyAzione) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<IncaricoDto> incarichiDto = new LinkedHashSet<>();
			
			Set<Incarico> incarichi = incaricoDao.getIncarichi(keyAzione);
			if (Objects.nonNull(incarichi)) {
				Iterator<Incarico> itIncarichi = incarichi.iterator();
				while (itIncarichi.hasNext()) {
					Incarico incarico = itIncarichi.next();
					
					IncaricoDto incaricoDto = mapper.map(incarico, IncaricoDto.class);
					incarichiDto.add(incaricoDto);
				}
			}
			
			return incarichiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}