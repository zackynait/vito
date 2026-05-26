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
import it.ariaspa.poas.model.dao.INotificaDao;
import it.ariaspa.poas.model.entities.Notifica;
import it.ariaspa.poas.spring.dto.NotificaDto;
import it.ariaspa.poas.spring.services.INotificaService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class NotificaService implements INotificaService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private INotificaDao notificaDao;
	
	@Override
	public NotificaDto getNotificaByCodiceTrascodificato(String codiceTrascodificato) throws ApplicationException, ServiceException, DaoException {
		try {
			Notifica notifica = notificaDao.getNotificaByCodiceTrascodificato(codiceTrascodificato);
			
			NotificaDto notificaDto = null;
			if (Objects.nonNull(notifica)) notificaDto = mapper.map(notifica, NotificaDto.class);

			return notificaDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}