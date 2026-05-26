package it.ariaspa.poas.spring.services.impl;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

import org.apache.commons.collections.CollectionUtils;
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
import it.ariaspa.poas.model.dao.ICoperturaDipartimentoFunzionaleDao;
import it.ariaspa.poas.model.dao.ICoperturaDipartimentoGestionaleDao;
import it.ariaspa.poas.model.dao.ICoperturaUnitaOrganizzativaDao;
import it.ariaspa.poas.model.dao.IPianoOrganizzativoDao;
import it.ariaspa.poas.model.dao.IRilevazioneDao;
import it.ariaspa.poas.model.dao.IRilevazionePianoOrganizzativoDao;
import it.ariaspa.poas.model.entities.PianoOrganizzativo;
import it.ariaspa.poas.model.entities.Rilevazione;
import it.ariaspa.poas.model.entities.RilevazionePianoOrganizzativo;
import it.ariaspa.poas.spring.dto.RilevazioneDto;
import it.ariaspa.poas.spring.services.IRilevazioneService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class RilevazioneService implements IRilevazioneService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IRilevazioneDao rilevazioneDao;
	@Autowired
	private IPianoOrganizzativoDao pianoOrganizzativoDao;
	@Autowired
	private IRilevazionePianoOrganizzativoDao rilevazionePianoOrganizzativoDao;
	@Autowired
	private ICoperturaDipartimentoGestionaleDao coperturaDipartimentoGestionaleDao;
	@Autowired
	private ICoperturaUnitaOrganizzativaDao coperturaUnitaOrganizzativaDao;
	@Autowired
	private ICoperturaDipartimentoFunzionaleDao coperturaDipartimentoFunzionaleDao;
	
	@Override
	public Long getRilevazioniByFilterCount() throws ApplicationException, ServiceException, DaoException {
		try {
			return rilevazioneDao.getRilevazioniByFilterCount();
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
	public Set<RilevazioneDto> getRilevazioniByFilter(Long currentPage) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<RilevazioneDto> rilevazioniDto = new LinkedHashSet<>();
			
			Set<Rilevazione> rilevazioni = rilevazioneDao.getRilevazioniByFilter(currentPage);
			if (Objects.nonNull(rilevazioni)) {
				String keyUltimaRilevazione = rilevazioneDao.getLastRilevazione();
				
				Iterator<Rilevazione> itRilevazioni = rilevazioni.iterator();
				while (itRilevazioni.hasNext()) {
					Rilevazione rilevazione = itRilevazioni.next();
					String key = rilevazione.getKey();
					
					RilevazioneDto rilevazioneDto = mapper.map(rilevazione, RilevazioneDto.class);
					if (StringUtils.equals(key, keyUltimaRilevazione)) rilevazioneDto.setFlagUltimaRilevazione(GenericConstants.FLAG_Y);
					
					rilevazioniDto.add(rilevazioneDto);
				}
			}
			
			return rilevazioniDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<RilevazioneDto> getRilevazioni() throws ApplicationException, ServiceException, DaoException {
		try {
			Set<RilevazioneDto> rilevazioniDto = new LinkedHashSet<>();
			
			Set<Rilevazione> rilevazioni = rilevazioneDao.getRilevazioni();
			if (Objects.nonNull(rilevazioni)) {
				Iterator<Rilevazione> itRilevazioni = rilevazioni.iterator();
				while (itRilevazioni.hasNext()) {
					Rilevazione rilevazione = itRilevazioni.next();
					
					RilevazioneDto rilevazioneDto = mapper.map(rilevazione, RilevazioneDto.class);
					rilevazioniDto.add(rilevazioneDto);
				}
			}
			
			return rilevazioniDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<RilevazioneDto> getRilevazioniByKeyTempo(String keyTempo) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<RilevazioneDto> rilevazioniDto = new LinkedHashSet<>();
			
			Set<Rilevazione> rilevazioni = rilevazioneDao.getRilevazioniByKeyTempo(keyTempo);
			if (Objects.nonNull(rilevazioni)) {
				Iterator<Rilevazione> itRilevazioni = rilevazioni.iterator();
				while (itRilevazioni.hasNext()) {
					Rilevazione rilevazione = itRilevazioni.next();
					
					RilevazioneDto rilevazioneDto = mapper.map(rilevazione, RilevazioneDto.class);
					rilevazioniDto.add(rilevazioneDto);
				}
			}
			
			return rilevazioniDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public RilevazioneDto getRilevazioneByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			Rilevazione rilevazione = rilevazioneDao.getRilevazioneByKey(key);
			
			RilevazioneDto rilevazioneDto = null;
			if (Objects.nonNull(rilevazione)) {
				String keyUltimaRilevazione = rilevazioneDao.getLastRilevazione();
				
				rilevazioneDto = mapper.map(rilevazione, RilevazioneDto.class);
				if (StringUtils.equals(key, keyUltimaRilevazione)) rilevazioneDto.setFlagUltimaRilevazione(GenericConstants.FLAG_Y);
			}
			
			return rilevazioneDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	@Override
	public RilevazioneDto getRilevazioneByDataRilevazione(String dataRilevazione) throws ApplicationException, ServiceException, DaoException {
		try {
			Rilevazione rilevazione = rilevazioneDao.getRilevazioneByDataRilevazione(dataRilevazione);
			
			RilevazioneDto rilevazioneDto = null;
			if (Objects.nonNull(rilevazione)) {
				rilevazioneDto = mapper.map(rilevazione, RilevazioneDto.class);
			}
			
			return rilevazioneDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Long create(RilevazioneDto rilevazioneDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Rilevazione rilevazione = mapper.map(rilevazioneDto, Rilevazione.class);
			return rilevazioneDao.create(rilevazione);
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
	public void modify(RilevazioneDto rilevazioneDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Rilevazione rilevazione = mapper.map(rilevazioneDto, Rilevazione.class);
			
			Set<RilevazionePianoOrganizzativo> rilevazioniPianiOrganizzativi = rilevazionePianoOrganizzativoDao.getRilevazioniPianoOrganizzativoByKeyRilevazione(rilevazioneDto.getKey());
			if (CollectionUtils.isNotEmpty(rilevazioniPianiOrganizzativi)) {
				Iterator<RilevazionePianoOrganizzativo> itRilevazioniPianiOrganizzativi = rilevazioniPianiOrganizzativi.iterator();
				while (itRilevazioniPianiOrganizzativi.hasNext()) {
					RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo = itRilevazioniPianiOrganizzativi.next();
					PianoOrganizzativo pianoOrganizzativo = pianoOrganizzativoDao.getPianoOrganizzativoByKey(rilevazionePianoOrganizzativo.getPianoOrganizzativo().getKey());

					rilevazionePianoOrganizzativo.getPianoOrganizzativo().setPianoOrganizzativoDocumenti(pianoOrganizzativo.getPianoOrganizzativoDocumenti());
					rilevazionePianoOrganizzativo.setDataScadenza(rilevazione.getDataScadenza());
					rilevazionePianoOrganizzativo.setUtenteModifica(rilevazioneDto.getUtenteModifica());
					
					rilevazionePianoOrganizzativoDao.modify(rilevazionePianoOrganizzativo);
				}
			}
			
			rilevazioneDao.modify(rilevazione);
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
	public void delete(RilevazioneDto rilevazioneDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Rilevazione rilevazione = rilevazioneDao.getRilevazioneByKey(rilevazioneDto.getKey());
			
			Set<RilevazionePianoOrganizzativo> rilevazioniPianiOrganizzativi = rilevazionePianoOrganizzativoDao.getRilevazioniPianoOrganizzativoByKeyRilevazione(rilevazione.getKey());
			if (CollectionUtils.isNotEmpty(rilevazioniPianiOrganizzativi)) {
				Iterator<RilevazionePianoOrganizzativo> itRilevazioniPianiOrganizzativi = rilevazioniPianiOrganizzativi.iterator();
				while (itRilevazioniPianiOrganizzativi.hasNext()) {
					RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo = itRilevazioniPianiOrganizzativi.next();
					
					coperturaDipartimentoGestionaleDao.deleteByKeyRilevazionePianoOrganizzativo(rilevazionePianoOrganizzativo.getKey());
					coperturaUnitaOrganizzativaDao.deleteByKeyRilevazionePianoOrganizzativo(rilevazionePianoOrganizzativo.getKey());
					coperturaDipartimentoFunzionaleDao.deleteByKeyRilevazionePianoOrganizzativo(rilevazionePianoOrganizzativo.getKey());
				
					rilevazionePianoOrganizzativoDao.delete(rilevazionePianoOrganizzativo);
				}
			}
			
			rilevazioneDao.delete(rilevazione);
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