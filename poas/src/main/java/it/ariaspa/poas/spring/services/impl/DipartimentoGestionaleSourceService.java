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
import it.ariaspa.poas.model.dao.IDipartimentoGestionaleSourceDao;
import it.ariaspa.poas.model.entities.DipartimentoGestionaleSource;
import it.ariaspa.poas.spring.dto.DipartimentoGestionaleSourceDto;
import it.ariaspa.poas.spring.services.IDipartimentoGestionaleSourceService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class DipartimentoGestionaleSourceService implements IDipartimentoGestionaleSourceService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IDipartimentoGestionaleSourceDao dipartimentoGestionaleSourceDao;
	
	@Override
	public Set<DipartimentoGestionaleSourceDto> getDipartimentiByCodiceTipologiaEnte(String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<DipartimentoGestionaleSourceDto> dipartimentiGestionaliSourceDto = new LinkedHashSet<>();
			
			Set<DipartimentoGestionaleSource> dipartimentiGestionaliSource = dipartimentoGestionaleSourceDao.getDipartimentiByCodiceTipologiaEnte(codiceTipologiaEnte, dataInserimento);
			if (Objects.nonNull(dipartimentiGestionaliSource)) {
				Iterator<DipartimentoGestionaleSource> itDipartimentiGestionaliSource = dipartimentiGestionaliSource.iterator();
				while (itDipartimentiGestionaliSource.hasNext()) {
					DipartimentoGestionaleSource dipartimentoGestionaleSource = itDipartimentiGestionaliSource.next();
					
					String codice = dipartimentoGestionaleSource.getCodice();
					String descrizione = dipartimentoGestionaleSource.getDescrizione();
					
					DipartimentoGestionaleSourceDto dipartimentoGestionaleSourceDto = mapper.map(dipartimentoGestionaleSource, DipartimentoGestionaleSourceDto.class);
					dipartimentoGestionaleSourceDto.setDescrizioneEstesa(StringUtils.join(codice, GenericConstants.FLAG_CONCATENE_MINUS, descrizione));
					
					dipartimentiGestionaliSourceDto.add(dipartimentoGestionaleSourceDto);
				}
			}
			
			return dipartimentiGestionaliSourceDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}