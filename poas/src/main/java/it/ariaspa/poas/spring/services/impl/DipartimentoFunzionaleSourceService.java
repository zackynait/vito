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
import it.ariaspa.poas.model.dao.IDipartimentoFunzionaleSourceDao;
import it.ariaspa.poas.model.entities.DipartimentoFunzionaleSource;
import it.ariaspa.poas.spring.dto.DipartimentoFunzionaleSourceDto;
import it.ariaspa.poas.spring.services.IDipartimentoFunzionaleSourceService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class DipartimentoFunzionaleSourceService implements IDipartimentoFunzionaleSourceService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IDipartimentoFunzionaleSourceDao dipartimentoFunzionaleSourceDao;
	
	@Override
	public Set<DipartimentoFunzionaleSourceDto> getDipartimentiByCriteria(String codiceCategoria, String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<DipartimentoFunzionaleSourceDto> dipartimentiFunzionaliSourceDto = new LinkedHashSet<>();
			
			Set<DipartimentoFunzionaleSource> dipartimentiFunzionaliSource = dipartimentoFunzionaleSourceDao.getDipartimentiByCriteria(codiceCategoria, codiceTipologiaEnte, dataInserimento);
			if (Objects.nonNull(dipartimentiFunzionaliSource)) {
				Iterator<DipartimentoFunzionaleSource> itDipartimentiFunzionaliSource = dipartimentiFunzionaliSource.iterator();
				while (itDipartimentiFunzionaliSource.hasNext()) {
					DipartimentoFunzionaleSource dipartimentoFunzionaleSource = itDipartimentiFunzionaliSource.next();
					
					String codice = dipartimentoFunzionaleSource.getCodice();
					String descrizione = dipartimentoFunzionaleSource.getDescrizione();
					
					DipartimentoFunzionaleSourceDto dipartimentoFunzionaleSourceDto = mapper.map(dipartimentoFunzionaleSource, DipartimentoFunzionaleSourceDto.class);
					dipartimentoFunzionaleSourceDto.setDescrizioneEstesa(StringUtils.join(codice, GenericConstants.FLAG_CONCATENE_MINUS, descrizione));
					
					dipartimentiFunzionaliSourceDto.add(dipartimentoFunzionaleSourceDto);
				}
			}
			
			return dipartimentiFunzionaliSourceDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}