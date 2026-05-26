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
import it.ariaspa.poas.model.dao.IUnitaOrganizzativaSourceDao;
import it.ariaspa.poas.model.entities.UnitaOrganizzativaSource;
import it.ariaspa.poas.spring.dto.UnitaOrganizzativaSourceDto;
import it.ariaspa.poas.spring.services.IUnitaOrganizzativaSourceService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class UnitaOrganizzativaSourceService implements IUnitaOrganizzativaSourceService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
    private IUnitaOrganizzativaSourceDao unitaOrganizzativaSourceDao;
	
	@Override
	public Set<UnitaOrganizzativaSourceDto> getUnitaOrganizzative(String codiceTipologiaEnte, String codiceCategoria, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<UnitaOrganizzativaSourceDto> unitaOrganizzativeSourceDto = new LinkedHashSet<>();
			
			Set<UnitaOrganizzativaSource> unitaOrganizzativeSource = unitaOrganizzativaSourceDao.getUnitaOrganizzative(codiceTipologiaEnte, codiceCategoria, dataInserimento);
			if (Objects.nonNull(unitaOrganizzativeSource)) {
				Iterator<UnitaOrganizzativaSource> itUnitaOrganizzativeSource = unitaOrganizzativeSource.iterator();
				while (itUnitaOrganizzativeSource.hasNext()) {
					UnitaOrganizzativaSource unitaOrganizzativaSource = itUnitaOrganizzativeSource.next();
					
					String codice = unitaOrganizzativaSource.getCodice();
					String descrizione = unitaOrganizzativaSource.getDescrizione();
					
					UnitaOrganizzativaSourceDto unitaOrganizzativaSourceDto = mapper.map(unitaOrganizzativaSource, UnitaOrganizzativaSourceDto.class);
					unitaOrganizzativaSourceDto.setDescrizioneEstesa(StringUtils.join(codice, GenericConstants.FLAG_CONCATENE_MINUS, descrizione));
					
					unitaOrganizzativeSourceDto.add(unitaOrganizzativaSourceDto);
				}
			}
			
			return unitaOrganizzativeSourceDto;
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
	public UnitaOrganizzativaSourceDto getUnitaOrganizzativaByNaturalId(String codiceUnitaOrganizzativa, String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException {
		try {
			UnitaOrganizzativaSource unitaOrganizzativaSource = unitaOrganizzativaSourceDao.getUnitaOrganizzativaByNaturalId(codiceUnitaOrganizzativa, codiceTipologiaEnte, dataInserimento);
			if (Objects.nonNull(unitaOrganizzativaSource)) {
				return mapper.map(unitaOrganizzativaSource, UnitaOrganizzativaSourceDto.class);
			}
			
			return null;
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