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
import it.ariaspa.poas.model.dao.IReportControlloDao;
import it.ariaspa.poas.model.entities.ReportControllo;
import it.ariaspa.poas.spring.dto.ReportControlloDto;
import it.ariaspa.poas.spring.services.IReportControlloService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class ReportControlloService implements IReportControlloService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IReportControlloDao reportControlloDao;
	
	@Override
	public Long getReportControlliNonGiustificatiCount(String keyPianoOrganizzativo, String codiceProcesso) throws ApplicationException, ServiceException, DaoException {
		try {
			return reportControlloDao.getReportControlliNonGiustificatiCount(keyPianoOrganizzativo, codiceProcesso);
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
	public Long getReportControlliDaGiustificareByFilterCount(String keyPianoOrganizzativo, String codiceProcesso, String codiceFilter, String descrizioneFilter) throws ApplicationException, ServiceException, DaoException {
		try {
			return reportControlloDao.getReportControlliDaGiustificareByFilterCount(keyPianoOrganizzativo, codiceProcesso, codiceFilter, descrizioneFilter);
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
	public Set<ReportControlloDto> getReportControlliDaGiustificareByFilter(String keyPianoOrganizzativo, String codiceProcesso, String codiceFilter, String descrizioneFilter, Long currentPage) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<ReportControlloDto> reportControlliDto = new LinkedHashSet<>();
			
			Set<ReportControllo> reportControlli = reportControlloDao.getReportControlliDaGiustificareByFilter(keyPianoOrganizzativo, codiceProcesso, codiceFilter, descrizioneFilter, currentPage);
			if (Objects.nonNull(reportControlli)) {
				Iterator<ReportControllo> itReportControlli = reportControlli.iterator();
				while (itReportControlli.hasNext()) {
					ReportControllo reportControllo = itReportControlli.next();
					
					ReportControlloDto reportControlloDto = mapper.map(reportControllo, ReportControlloDto.class);
					reportControlliDto.add(reportControlloDto);
				}
			}
			
			return reportControlliDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<ReportControlloDto> getReportControlliByFilter(String keyPianoOrganizzativo, String codiceProcesso, String codiceControlloFilter, String descrizioneControlloFilter) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<ReportControlloDto> reportControlliDto = new LinkedHashSet<>();
			
			Set<ReportControllo> reportControlli = reportControlloDao.getReportControlliByFilter(keyPianoOrganizzativo, codiceProcesso, codiceControlloFilter, descrizioneControlloFilter);
			if (Objects.nonNull(reportControlli)) {
				Iterator<ReportControllo> itReportControlli = reportControlli.iterator();
				while (itReportControlli.hasNext()) {
					ReportControllo reportControllo = itReportControlli.next();
					
					ReportControlloDto reportControlloDto = mapper.map(reportControllo, ReportControlloDto.class);
					reportControlliDto.add(reportControlloDto);
				}
			}
			
			return reportControlliDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public ReportControlloDto getReportControlloByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			ReportControllo reportControllo = reportControlloDao.getReportControlloByKey(key);
			
			ReportControlloDto reportControlloDto = null;
			if (Objects.nonNull(reportControllo)) reportControlloDto = mapper.map(reportControllo, ReportControlloDto.class);
			
			return reportControlloDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public void updateGiustificazione(ReportControlloDto reportControlloDto) throws ApplicationException, ServiceException, DaoException {
		try {
			ReportControllo reportControllo = mapper.map(reportControlloDto, ReportControllo.class);
			reportControlloDao.updateGiustificazione(reportControllo);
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
	public void updateStatoByFilter(String keyPianoOrganizzativo, String codiceProcesso, String username) throws ApplicationException, ServiceException, DaoException {
		try {
			reportControlloDao.updateStatoByFilter(keyPianoOrganizzativo, codiceProcesso, username);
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