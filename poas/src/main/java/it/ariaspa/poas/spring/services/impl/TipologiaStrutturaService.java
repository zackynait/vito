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
import it.ariaspa.poas.model.dao.ITipologiaStrutturaDao;
import it.ariaspa.poas.model.entities.TipologiaStruttura;
import it.ariaspa.poas.spring.dto.TipologiaStrutturaDto;
import it.ariaspa.poas.spring.services.ITipologiaStrutturaService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class TipologiaStrutturaService implements ITipologiaStrutturaService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private ITipologiaStrutturaDao tipologiaStrutturaDao;
	
	@Override
	public Set<TipologiaStrutturaDto> getTipologieStrutture() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<TipologiaStrutturaDto> tipologieStruttureDto = new LinkedHashSet<>();
			
			Set<TipologiaStruttura> tipologieStrutture = tipologiaStrutturaDao.getTipologieStrutture();
			if (Objects.nonNull(tipologieStrutture)) {
				Iterator<TipologiaStruttura> itTipologieStrutture = tipologieStrutture.iterator();
				while (itTipologieStrutture.hasNext()) {
					TipologiaStruttura tipologiaStruttura = itTipologieStrutture.next();
					
					String codice = tipologiaStruttura.getCodice();
					String descrizione = tipologiaStruttura.getDescrizione();
					
					TipologiaStrutturaDto tipologiaStrutturaDto = mapper.map(tipologiaStruttura, TipologiaStrutturaDto.class);
					tipologiaStrutturaDto.setDescrizioneEstesa(StringUtils.join(codice, GenericConstants.FLAG_CONCATENE_MINUS, descrizione));
					
					tipologieStruttureDto.add(tipologiaStrutturaDto);
				}
			}
			
			return tipologieStruttureDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<TipologiaStrutturaDto> getTipologieStruttureByCriteria(String keyCategoria, String keyTipologiaEnte) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<TipologiaStrutturaDto> tipologieStruttureDto = new LinkedHashSet<>();
			
			Set<TipologiaStruttura> tipologieStrutture = tipologiaStrutturaDao.getTipologieStruttureByCriteria(keyCategoria, keyTipologiaEnte);
			if (Objects.nonNull(tipologieStrutture)) {
				Iterator<TipologiaStruttura> itTipologieStrutture = tipologieStrutture.iterator();
				while (itTipologieStrutture.hasNext()) {
					TipologiaStruttura tipologiaStruttura = itTipologieStrutture.next();
					
					String codice = tipologiaStruttura.getCodice();
					String descrizione = tipologiaStruttura.getDescrizione();
					
					TipologiaStrutturaDto tipologiaStrutturaDto = mapper.map(tipologiaStruttura, TipologiaStrutturaDto.class);
					tipologiaStrutturaDto.setDescrizioneEstesa(StringUtils.join(codice, GenericConstants.FLAG_CONCATENE_MINUS, descrizione));
					
					tipologieStruttureDto.add(tipologiaStrutturaDto);
				}
			}
			
			return tipologieStruttureDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<TipologiaStrutturaDto> getTipologieStruttureByCriteria(String keyCategoria, String keyTipologiaEnte, String flagDistrettoAfferenza) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<TipologiaStrutturaDto> tipologieStruttureDto = new LinkedHashSet<>();
			
			Set<TipologiaStruttura> tipologieStrutture = tipologiaStrutturaDao.getTipologieStruttureByCriteria(keyCategoria, keyTipologiaEnte, flagDistrettoAfferenza);
			if (Objects.nonNull(tipologieStrutture)) {
				Iterator<TipologiaStruttura> itTipologieStrutture = tipologieStrutture.iterator();
				while (itTipologieStrutture.hasNext()) {
					TipologiaStruttura tipologiaStruttura = itTipologieStrutture.next();
					
					String codice = tipologiaStruttura.getCodice();
					String descrizione = tipologiaStruttura.getDescrizione();
					
					TipologiaStrutturaDto tipologiaStrutturaDto = mapper.map(tipologiaStruttura, TipologiaStrutturaDto.class);
					tipologiaStrutturaDto.setDescrizioneEstesa(StringUtils.join(codice, GenericConstants.FLAG_CONCATENE_MINUS, descrizione));
					
					tipologieStruttureDto.add(tipologiaStrutturaDto);
				}
			}
			
			return tipologieStruttureDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}