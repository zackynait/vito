package it.ariaspa.poas.spring.services.impl;

import java.sql.Timestamp;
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
import it.ariaspa.poas.model.dao.IPresidioSourceDao;
import it.ariaspa.poas.model.entities.PresidioSource;
import it.ariaspa.poas.spring.dto.PresidioSourceDto;
import it.ariaspa.poas.spring.services.IPresidioSourceService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class PresidioSourceService implements IPresidioSourceService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IPresidioSourceDao presidioSourceDao;
	
	@Override
	public Set<PresidioSourceDto> getPresidi(String codiceEnte, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<PresidioSourceDto> presidiDto = new LinkedHashSet<>();
			
			Set<PresidioSource> presidi = presidioSourceDao.getPresidi(codiceEnte, dataInserimento);
			if (Objects.nonNull(presidi)) {
				Iterator<PresidioSource> itPresidi = presidi.iterator();
				while (itPresidi.hasNext()) {
					PresidioSource presidioSource = itPresidi.next();
					
					String codice = presidioSource.getCodice();
					String descrizione = presidioSource.getDescrizione();
					
					PresidioSourceDto presidioSourceDto = mapper.map(presidioSource, PresidioSourceDto.class);
					presidioSourceDto.setDescrizioneEstesa(StringUtils.join(codice, GenericConstants.FLAG_CONCATENE_MINUS, descrizione));
					
					presidiDto.add(presidioSourceDto);
				}
			}
			
			return presidiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}