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
import it.ariaspa.poas.model.dao.IEnteDao;
import it.ariaspa.poas.model.dao.IPianoOrganizzativoDao;
import it.ariaspa.poas.model.entities.Ente;
import it.ariaspa.poas.model.entities.PianoOrganizzativo;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDto;
import it.ariaspa.poas.spring.services.IEnteService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class EnteService implements IEnteService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IEnteDao enteDao;
	@Autowired
	private IPianoOrganizzativoDao pianoOrganizzativoDao;
	
	@Override
	public Set<EnteDto> getEnti() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<EnteDto> entiDto = new LinkedHashSet<>();
			
			Set<Ente> enti = enteDao.getEnti();
			if (Objects.nonNull(enti)) {
				Iterator<Ente> itEnti = enti.iterator();
				while (itEnti.hasNext()) {
					Ente ente = itEnti.next();
					
					String codiceEnte = ente.getCodice();
					String descrizioneEnte = ente.getDescrizione();
					
					EnteDto enteDto = mapper.map(ente, EnteDto.class);
					enteDto.setDescrizioneEstesa(StringUtils.join(codiceEnte, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneEnte));
					
					entiDto.add(enteDto);
				}
			}
			
			return entiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<EnteDto> getEntiValidiByCriteria(Integer periodoDa, Integer periodoA) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<EnteDto> entiDto = new LinkedHashSet<>();
			
			Set<Ente> enti = enteDao.getEntiValidiByCriteria(periodoDa, periodoA);
			if (Objects.nonNull(enti)) {
				Iterator<Ente> itEnti = enti.iterator();
				while (itEnti.hasNext()) {
					Ente ente = itEnti.next();
					
					String codiceEnte = ente.getCodice();
					String descrizioneEnte = ente.getDescrizione();
					
					EnteDto enteDto = mapper.map(ente, EnteDto.class);
					enteDto.setDescrizioneEstesa(StringUtils.join(codiceEnte, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneEnte));
					
					entiDto.add(enteDto);
				}
			}
			
			return entiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<EnteDto> getEntiValidiByCriteria(String keyTempo) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<EnteDto> entiDto = new LinkedHashSet<>();
			
			Set<Ente> enti = enteDao.getEntiValidiByCriteria(keyTempo);
			if (Objects.nonNull(enti)) {
				Iterator<Ente> itEnti = enti.iterator();
				while (itEnti.hasNext()) {
					Ente ente = itEnti.next();
					
					String codiceEnte = ente.getCodice();
					String descrizioneEnte = ente.getDescrizione();
					
					EnteDto enteDto = mapper.map(ente, EnteDto.class);
					enteDto.setDescrizioneEstesa(StringUtils.join(codiceEnte, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneEnte));
					
					entiDto.add(enteDto);
				}
			}
			
			return entiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<EnteDto> getEntiAssociatiByCriteria(String keyDirezione, String flagReale) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<EnteDto> entiDto = new LinkedHashSet<>();
			
			Set<Ente> enti = enteDao.getEntiAssociatiByCriteria(keyDirezione, flagReale);
			if (Objects.nonNull(enti)) {
				Iterator<Ente> itEnti = enti.iterator();
				while (itEnti.hasNext()) {
					Ente ente = itEnti.next();
					
					String keyEnte = ente.getKey();
					String codiceEnte = ente.getCodice();
					String descrizioneEnte = ente.getDescrizione();

					EnteDto enteDto = mapper.map(ente, EnteDto.class);
					enteDto.setDescrizioneEstesa(StringUtils.join(codiceEnte, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneEnte));

					PianoOrganizzativo ultimoPianoOrganizzativo = pianoOrganizzativoDao.getLastPianoOrganizzativoByKeyEnte(keyEnte);
					if (Objects.nonNull(ultimoPianoOrganizzativo)) {
						PianoOrganizzativoDto ultimoPianoOrganizzativoDto = mapper.map(ultimoPianoOrganizzativo, PianoOrganizzativoDto.class);
						enteDto.setUltimoPianoOrganizzativo(ultimoPianoOrganizzativoDto);
					}
					
					entiDto.add(enteDto);
				}
			}
			
			return entiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<EnteDto> getEntiByCriteria(String keyTipologiaEnte) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<EnteDto> entiDto = new LinkedHashSet<>();
			
			Set<Ente> enti = enteDao.getEntiByCriteria(keyTipologiaEnte);
			if (Objects.nonNull(enti)) {
				Iterator<Ente> itEnti = enti.iterator();
				while (itEnti.hasNext()) {
					Ente ente = itEnti.next();
					
					String codiceEnte = ente.getCodice();
					String descrizioneEnte = ente.getDescrizione();
					
					EnteDto enteDto = mapper.map(ente, EnteDto.class);
					enteDto.setDescrizioneEstesa(StringUtils.join(codiceEnte, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneEnte));
					
					entiDto.add(enteDto);
				}
			}
			
			return entiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<EnteDto> getEntiByCriteria(String keyStatoIniziale, String keyTipologiaEnte) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<EnteDto> entiDto = new LinkedHashSet<>();
			
			Set<Ente> enti = enteDao.getEntiByCriteria(keyStatoIniziale, keyTipologiaEnte);
			if (Objects.nonNull(enti)) {
				Iterator<Ente> itEnti = enti.iterator();
				while (itEnti.hasNext()) {
					Ente ente = itEnti.next();
					
					String codiceEnte = ente.getCodice();
					String descrizioneEnte = ente.getDescrizione();
					
					EnteDto enteDto = mapper.map(ente, EnteDto.class);
					enteDto.setDescrizioneEstesa(StringUtils.join(codiceEnte, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneEnte));
					
					entiDto.add(enteDto);
				}
			}
			
			return entiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<EnteDto> getRilevazioniEntiByCriteria(String keyTempo, String keyRilevazione, String keyTipologiaEnte) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<EnteDto> entiDto = new LinkedHashSet<>();
			
			Set<Ente> enti = enteDao.getRilevazioniEntiByCriteria(keyTempo, keyRilevazione, keyTipologiaEnte);
			if (Objects.nonNull(enti)) {
				Iterator<Ente> itEnti = enti.iterator();
				while (itEnti.hasNext()) {
					Ente ente = itEnti.next();
					
					String codiceEnte = ente.getCodice();
					String descrizioneEnte = ente.getDescrizione();
					
					EnteDto enteDto = mapper.map(ente, EnteDto.class);
					enteDto.setDescrizioneEstesa(StringUtils.join(codiceEnte, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneEnte));
					
					entiDto.add(enteDto);
				}
			}
			
			return entiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public EnteDto getEnteByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			Ente ente = enteDao.getEnteByKey(key);
			
			EnteDto enteDto = null;
			if (Objects.nonNull(ente)) {
				String codiceEnte = ente.getCodice();
				String descrizioneEnte = ente.getDescrizione();

				enteDto = mapper.map(ente, EnteDto.class);
				enteDto.setDescrizioneEstesa(StringUtils.join(codiceEnte, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneEnte));
			}
			
			return enteDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public EnteDto getEnteValidoByCodice(String codiceEnte) throws ApplicationException, ServiceException, DaoException {
		try {
			Ente ente = enteDao.getEnteValidoByCodice(codiceEnte);
			
			EnteDto enteDto = null;
			if (Objects.nonNull(ente)) {
				String descrizioneEnte = ente.getDescrizione();

				enteDto = mapper.map(ente, EnteDto.class);
				enteDto.setDescrizioneEstesa(StringUtils.join(codiceEnte, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneEnte));
			}
			
			return enteDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}