package it.ariaspa.poas.spring.services.impl;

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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.IMonitoraggioProtocolloViewDao;
import it.ariaspa.poas.model.entities.MonitoraggioProtocolloView;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.MonitoraggioProtocolloViewDto;
import it.ariaspa.poas.spring.services.IMonitoraggioProtocolloViewService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class MonitoraggioProtocolloViewService implements IMonitoraggioProtocolloViewService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IMonitoraggioProtocolloViewDao monitoraggioProtocolloViewDao;
	
	@Override
	public Long getMonitoraggioProtocolliByFiltriCount(String keyTempoFilter, String keyVersioneFilter, String keyTipologiaEnteFilter, String keyEnteFilter, String keyStatoFilter, String keyStatoControlloFilter) throws ApplicationException, ServiceException, DaoException {
		try {
			return monitoraggioProtocolloViewDao.getMonitoraggioProtocolliByFiltriCount(keyTempoFilter, keyVersioneFilter, keyTipologiaEnteFilter, keyEnteFilter, keyStatoFilter, keyStatoControlloFilter);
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
	public Set<MonitoraggioProtocolloViewDto> getMonitoraggioProtocolliByFiltri(String keyTempoFilter, String keyVersioneFilter, String keyTipologiaEnteFilter, String keyEnteFilter, String keyStatoFilter, String keyStatoControlloFilter, Long currentPage) throws ApplicationException, ServiceException, DaoException {
		Set<MonitoraggioProtocolloViewDto> monitoraggioProtocolliDto = new LinkedHashSet<>();
		
		Set<MonitoraggioProtocolloView> monitoraggioProtocolli = monitoraggioProtocolloViewDao.getMonitoraggioProtocolliByFiltri(keyTempoFilter, keyVersioneFilter, keyTipologiaEnteFilter, keyEnteFilter, keyStatoFilter, keyStatoControlloFilter, currentPage);
		if (Objects.nonNull(monitoraggioProtocolli)) {
			Iterator<MonitoraggioProtocolloView> itMonitoraggioProtocolli = monitoraggioProtocolli.iterator();
			while (itMonitoraggioProtocolli.hasNext()) {
				MonitoraggioProtocolloView monitoraggioProtocolloView = itMonitoraggioProtocolli.next();

				MonitoraggioProtocolloViewDto monitoraggioProtocolloViewDto = mapper.map(monitoraggioProtocolloView, MonitoraggioProtocolloViewDto.class);
				if (Objects.nonNull(monitoraggioProtocolloViewDto)) {
					EnteDto enteDto = monitoraggioProtocolloViewDto.getPianoOrganizzativo().getEnte();
					if (Objects.nonNull(enteDto)) {
						String codiceEnte = enteDto.getCodice();
						String descrizioneEnte = enteDto.getDescrizione();
						
						enteDto.setDescrizioneEstesa(StringUtils.join(codiceEnte, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneEnte));
					}
				}
				
				monitoraggioProtocolliDto.add(monitoraggioProtocolloViewDto);
			}
		}
		
		return monitoraggioProtocolliDto;
	}
}