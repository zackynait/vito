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
import it.ariaspa.poas.model.dao.IParametroDao;
import it.ariaspa.poas.model.entities.Parametro;
import it.ariaspa.poas.spring.dto.ParametroDto;
import it.ariaspa.poas.spring.services.IParametroService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class ParametroService implements IParametroService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
    private IParametroDao parametroDao;
	
	@Override
	public Long getParametriCount() throws ApplicationException, ServiceException, DaoException {
		try {
			return parametroDao.getParametriCount();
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
	public Set<ParametroDto> getParametri(Long currentPage) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<ParametroDto> parametriDto = new LinkedHashSet<>();
			
			Set<Parametro> parametri = parametroDao.getParametri(currentPage);
			if (Objects.nonNull(parametri)) {
				Iterator<Parametro> itParametri = parametri.iterator();
				while (itParametri.hasNext()) {
					Parametro parametro = itParametri.next();
					
					ParametroDto parametroDto = mapper.map(parametro, ParametroDto.class);
					parametriDto.add(parametroDto);
				}
			}
			
			return parametriDto;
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
	public ParametroDto getParametroByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			Parametro parametro = parametroDao.getParametroByKey(key);
			return mapper.map(parametro, ParametroDto.class);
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
	public void modify(ParametroDto parametroDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Parametro parametro = mapper.map(parametroDto, Parametro.class);
			parametroDao.modify(parametro);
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