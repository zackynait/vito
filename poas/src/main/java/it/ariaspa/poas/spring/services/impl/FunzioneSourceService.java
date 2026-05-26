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
import it.ariaspa.poas.model.dao.IFunzioneSourceDao;
import it.ariaspa.poas.model.entities.FunzioneSource;
import it.ariaspa.poas.spring.dto.FunzioneSourceDto;
import it.ariaspa.poas.spring.services.IFunzioneSourceService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class FunzioneSourceService implements IFunzioneSourceService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
    private IFunzioneSourceDao funzioneSourceDao;
	
	@Override
	public Set<FunzioneSourceDto> getFunzioni(String codiceCategoria, String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<FunzioneSourceDto> funzioniSourceDto = new LinkedHashSet<>();
			
			Set<FunzioneSource> funzioniSource = funzioneSourceDao.getFunzioni(codiceCategoria, codiceTipologiaEnte, dataInserimento);
			if (Objects.nonNull(funzioniSource)) {
				Iterator<FunzioneSource> itFunzioniSource = funzioniSource.iterator();
				while (itFunzioniSource.hasNext()) {
					FunzioneSource funzioneSource = itFunzioniSource.next();
					
					String codiceFunzioneSource = funzioneSource.getCodice();
					String descrizioneFunzioneSource = funzioneSource.getDescrizione();
					
					FunzioneSourceDto funzioneSourceDto = mapper.map(funzioneSource, FunzioneSourceDto.class);
					funzioneSourceDto.setDescrizioneEstesa(StringUtils.join(codiceFunzioneSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneFunzioneSource));
					
					funzioniSourceDto.add(funzioneSourceDto);
				}
			}
			
			return funzioniSourceDto;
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
	public Set<FunzioneSourceDto> getFunzioni(String keyPianoOrganizzativo, String codiceCategoria, String codiceTipologiaEnte, String codiceStaffSource, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<FunzioneSourceDto> funzioniSourceDto = new LinkedHashSet<>();
			
			Set<FunzioneSource> funzioniSource = funzioneSourceDao.getFunzioni(keyPianoOrganizzativo, codiceCategoria, codiceTipologiaEnte, codiceStaffSource, dataInserimento);
			if (Objects.nonNull(funzioniSource)) {
				Iterator<FunzioneSource> itFunzioniSource = funzioniSource.iterator();
				while (itFunzioniSource.hasNext()) {
					FunzioneSource funzioneSource = itFunzioniSource.next();
					
					String codiceFunzioneSource = funzioneSource.getCodice();
					String descrizioneFunzioneSource = funzioneSource.getDescrizione();
					
					FunzioneSourceDto funzioneSourceDto = mapper.map(funzioneSource, FunzioneSourceDto.class);
					funzioneSourceDto.setDescrizioneEstesa(StringUtils.join(codiceFunzioneSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneFunzioneSource));
					
					funzioniSourceDto.add(funzioneSourceDto);
				}
			}
			
			return funzioniSourceDto;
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