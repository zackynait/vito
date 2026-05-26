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
import it.ariaspa.poas.model.dao.IVersioneDao;
import it.ariaspa.poas.model.entities.Versione;
import it.ariaspa.poas.spring.dto.VersioneDto;
import it.ariaspa.poas.spring.services.IVersioneService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class VersioneService implements IVersioneService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IVersioneDao versioneDao;
	
	@Override
	public Set<VersioneDto> getVersioni() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<VersioneDto> versioniDto = new LinkedHashSet<>();
			
			Set<Versione> versioni = versioneDao.getVersioni();
			if (Objects.nonNull(versioni)) {
				Iterator<Versione> itVersioni = versioni.iterator();
				while (itVersioni.hasNext()) {
					Versione versione = itVersioni.next();
					
					VersioneDto versioneDto = mapper.map(versione, VersioneDto.class);
					versioniDto.add(versioneDto);
				}
			}
			
			return versioniDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<VersioneDto> getVersioniByCriteria(String keyEnte, String keyTempo) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<VersioneDto> versioniDto = new LinkedHashSet<>();
			
			Set<Versione> versioni = versioneDao.getVersioniByCriteria(keyEnte, keyTempo);
			if (Objects.nonNull(versioni)) {
				Iterator<Versione> itVersioni = versioni.iterator();
				while (itVersioni.hasNext()) {
					Versione versione = itVersioni.next();
					
					VersioneDto versioneDto = mapper.map(versione, VersioneDto.class);
					versioniDto.add(versioneDto);
				}
			}
			
			return versioniDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public VersioneDto getVersioneByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			Versione versione = versioneDao.getVersioneByKey(key);
			
			VersioneDto versioneDto = null;
			if (Objects.nonNull(versione)) versioneDto = mapper.map(versione, VersioneDto.class);
			
			return versioneDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}