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
import it.ariaspa.poas.model.dao.ITipologiaDocumentoDao;
import it.ariaspa.poas.model.entities.TipologiaDocumento;
import it.ariaspa.poas.spring.dto.TipologiaDocumentoDto;
import it.ariaspa.poas.spring.services.ITipologiaDocumentoService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class TipologiaDocumentoService implements ITipologiaDocumentoService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private ITipologiaDocumentoDao tipologiaDocumentoDao;
	
	@Override
	public Set<TipologiaDocumentoDto> getTipologieDocumenti() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<TipologiaDocumentoDto> tipologieDocumentiDto = new LinkedHashSet<>();
			
			Set<TipologiaDocumento> tipologieDocumenti = tipologiaDocumentoDao.getTipologieDocumenti();
			if (Objects.nonNull(tipologieDocumenti)) {
				Iterator<TipologiaDocumento> itTipologieDocumenti = tipologieDocumenti.iterator();
				while (itTipologieDocumenti.hasNext()) {
					TipologiaDocumento tipologiaDocumento = itTipologieDocumenti.next();
					
					TipologiaDocumentoDto tipologiaDocumentoDto = mapper.map(tipologiaDocumento, TipologiaDocumentoDto.class);
					tipologieDocumentiDto.add(tipologiaDocumentoDto);
				}
			}
			
			return tipologieDocumentiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}