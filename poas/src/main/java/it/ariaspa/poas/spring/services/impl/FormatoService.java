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
import it.ariaspa.poas.model.dao.IFormatoDao;
import it.ariaspa.poas.model.entities.Formato;
import it.ariaspa.poas.spring.dto.FormatoDto;
import it.ariaspa.poas.spring.services.IFormatoService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class FormatoService implements IFormatoService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IFormatoDao formatoDao;
	
	@Override
	public Set<FormatoDto> getFormati() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<FormatoDto> formatiDto = new LinkedHashSet<>();
			
			Set<Formato> formati = formatoDao.getFormati();
			if (Objects.nonNull(formati)) {
				Iterator<Formato> itFormati = formati.iterator();
				while (itFormati.hasNext()) {
					Formato formato = itFormati.next();
					
					FormatoDto formatoDto = mapper.map(formato, FormatoDto.class);
					formatiDto.add(formatoDto);
				}
			}
			
			return formatiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}