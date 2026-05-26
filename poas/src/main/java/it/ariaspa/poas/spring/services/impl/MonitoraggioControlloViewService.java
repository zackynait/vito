package it.ariaspa.poas.spring.services.impl;

import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.dozer.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.IMonitoraggioControlloViewDao;
import it.ariaspa.poas.model.entities.MonitoraggioControlloView;
import it.ariaspa.poas.spring.dto.MonitoraggioControlloViewDto;
import it.ariaspa.poas.spring.services.IMonitoraggioControlloViewService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class MonitoraggioControlloViewService implements IMonitoraggioControlloViewService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
	private Mapper mapper;
	@Autowired
	private IMonitoraggioControlloViewDao monitoraggioControlloViewDao;
	
	@Override
	public Long getMonitoraggioControlliCount(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException {
		try {
			return monitoraggioControlloViewDao.getMonitoraggioControlliCount(keyPianoOrganizzativo);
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
	public MonitoraggioControlloViewDto getUltimoMonitoraggioControllo(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException {
		try {
			MonitoraggioControlloViewDto ultimoMonitoraggioControlloDto = null;
			
			MonitoraggioControlloView ultimoMonitoraggioControllo = monitoraggioControlloViewDao.getUltimoMonitoraggioControllo(keyPianoOrganizzativo);
			if (Objects.nonNull(ultimoMonitoraggioControllo)) {
				ultimoMonitoraggioControlloDto = mapper.map(ultimoMonitoraggioControllo, MonitoraggioControlloViewDto.class);
			}
			
			return ultimoMonitoraggioControlloDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<MonitoraggioControlloViewDto> getMonitoraggioControlli(String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<MonitoraggioControlloViewDto> monitoraggioControlliDto = new LinkedHashSet<>();
			
			Set<MonitoraggioControlloView> monitoraggioControlli = monitoraggioControlloViewDao.getMonitoraggioControlli(keyPianoOrganizzativo, currentPage);
			if (Objects.nonNull(monitoraggioControlli)) {
				Iterator<MonitoraggioControlloView> itMonitoraggioControlli = monitoraggioControlli.iterator();
				while (itMonitoraggioControlli.hasNext()) {
					MonitoraggioControlloView monitoraggioControlloView = itMonitoraggioControlli.next();
					
					MonitoraggioControlloViewDto monitoraggioControlloViewDto = mapper.map(monitoraggioControlloView, MonitoraggioControlloViewDto.class);
					String flagEnteReale = monitoraggioControlloViewDto.getPianoOrganizzativo().getEnte().getFlagEnteReale();
					
					if (StringUtils.equals(flagEnteReale, GenericConstants.FLAG_N)) monitoraggioControlloViewDto.setFlagProtocollazioneAttiva(Boolean.FALSE);
					else {
						Date dataInizioProtocollazione = monitoraggioControlloViewDto.getPianoOrganizzativo().getDataInizioProtocollazione();
						Date dataFineProtocollazione = monitoraggioControlloViewDto.getPianoOrganizzativo().getDataFineProtocollazione();
						Date currentDate = new Date();
						
						if (Boolean.valueOf(environment.getProperty(PropertyConstants.PROPERTY_EDMA_ENABLED)) && Objects.nonNull(dataInizioProtocollazione) && Objects.nonNull(dataFineProtocollazione) && ((currentDate.after(dataInizioProtocollazione) && (currentDate.before(dataFineProtocollazione))) || (currentDate.equals(dataInizioProtocollazione) || currentDate.equals(dataFineProtocollazione)))) {
							monitoraggioControlloViewDto.setFlagProtocollazioneAttiva(true);
						} else {
							monitoraggioControlloViewDto.setFlagProtocollazioneAttiva(false);
						}
					}
					
					monitoraggioControlliDto.add(monitoraggioControlloViewDto);
				}
			}
			
			return monitoraggioControlliDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}