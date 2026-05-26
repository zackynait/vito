package it.ariaspa.poas.spring.services.impl;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

import javax.persistence.Tuple;

import org.apache.commons.lang3.StringUtils;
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
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.ITempoDao;
import it.ariaspa.poas.model.entities.Tempo;
import it.ariaspa.poas.spring.dto.TempoDto;
import it.ariaspa.poas.spring.services.ITempoService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class TempoService implements ITempoService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private ITempoDao tempoDao;
	
	@Override
	public Set<TempoDto> getTempi() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<TempoDto> tempiDto = new LinkedHashSet<>();
			
			Set<Tempo> tempi = tempoDao.getTempi();
			if (Objects.nonNull(tempi)) {
				Iterator<Tempo> itTempi = tempi.iterator();
				while (itTempi.hasNext()) {
					Tempo tempo = itTempi.next();
					
					TempoDto tempoDto = mapper.map(tempo, TempoDto.class);
					tempiDto.add(tempoDto);
				}
			}
			
			return tempiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<TempoDto> getTempiPianiOrganizzativi() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<TempoDto> tempiDto = new LinkedHashSet<>();
			
			Set<Tempo> tempi = tempoDao.getTempiPianiOrganizzativi();
			if (Objects.nonNull(tempi)) {
				Iterator<Tempo> itTempi = tempi.iterator();
				while (itTempi.hasNext()) {
					Tempo tempo = itTempi.next();
					
					TempoDto tempoDto = mapper.map(tempo, TempoDto.class);
					tempiDto.add(tempoDto);
				}
			}
			
			return tempiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<TempoDto> getTempiByValiditaPianiOrganizzativi() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<TempoDto> tempiDto = new LinkedHashSet<>();
			
			Set<Tuple> tempi = tempoDao.getTempiByValiditaPianiOrganizzativi();
			if (Objects.nonNull(tempi)) {
				Iterator<Tuple> itTempi = tempi.iterator();
				while (itTempi.hasNext()) {
					Tuple tuple = itTempi.next();
					
					String key = (String) tuple.get(0);
					Integer annoInizioValidita = (Integer) tuple.get(2);
					Integer annoFineValidita = (Integer) tuple.get(3);
					
					TempoDto tempoDto = new TempoDto();
					tempoDto.setKey(key);
					tempoDto.setDescrizione(StringUtils.join(annoInizioValidita, GenericConstants.FLAG_CONCATENE_MINUS, annoFineValidita));

					tempiDto.add(tempoDto);
				}
			}
			
			return tempiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public TempoDto getTempoByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			Tempo tempo = tempoDao.getTempoByKey(key);
			
			TempoDto tempoDto = null;
			if (Objects.nonNull(tempo)) tempoDto = mapper.map(tempo, TempoDto.class);
			
			return tempoDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}