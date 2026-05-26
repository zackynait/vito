package it.ariaspa.poas.spring.services.impl;

import java.util.Objects;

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
import it.ariaspa.poas.model.dao.IConfigDao;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.spring.dto.ConfigDto;
import it.ariaspa.poas.spring.services.IConfigService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class ConfigService implements IConfigService {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
	private Mapper mapper;
	@Autowired
	private IConfigDao configDao;
	
	@Override
	public ConfigDto getConfigByCodiceRiferimento(String codiceRiferimento) throws ApplicationException, ServiceException, DaoException {
		try {
			ConfigDto configDto = null;
			
			Config config = configDao.getConfigByCodiceRiferimento(codiceRiferimento);
			if (Objects.nonNull(config)) {
				configDto = mapper.map(config, ConfigDto.class);
			}
			
			return configDto;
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
	public ConfigDto getConfigByCodice(String codice) throws ApplicationException, ServiceException, DaoException {
		try {
			ConfigDto configDto = null;
			
			Config config = configDao.getConfigByCodice(codice);
			if (Objects.nonNull(config)) {
				configDto = mapper.map(config, ConfigDto.class);
			}
			
			return configDto;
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