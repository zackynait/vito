package it.ariaspa.poas.spring.services.impl;

import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.dozer.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.IConfigDao;
import it.ariaspa.poas.model.dao.IPianoOrganizzativoDao;
import it.ariaspa.poas.model.dao.IRilevazionePianoOrganizzativoDao;
import it.ariaspa.poas.model.dao.IStatoRilevazioneDao;
import it.ariaspa.poas.model.entities.Ente;
import it.ariaspa.poas.model.entities.PianoOrganizzativo;
import it.ariaspa.poas.model.entities.RilevazionePianoOrganizzativo;
import it.ariaspa.poas.model.entities.StatoRilevazione;
import it.ariaspa.poas.spring.dto.RilevazionePianoOrganizzativoDto;
import it.ariaspa.poas.spring.services.IRilevazionePianoOrganizzativoService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class RilevazionePianoOrganizzativoService implements IRilevazionePianoOrganizzativoService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IConfigDao configDao;
	@Autowired
	private IStatoRilevazioneDao statoRilevazioneDao;
	@Autowired
	private IPianoOrganizzativoDao pianoOrganizzativoDao;
	@Autowired
	private IRilevazionePianoOrganizzativoDao rilevazionePianoOrganizzativoDao;
	
	@Override
	public Long getRilevazioniCopertureEmptyByKeyCount(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			return rilevazionePianoOrganizzativoDao.getRilevazioniCopertureEmptyByKeyCount(key);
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
	public Long getRilevazioniPianiOrganizzativiByFiltriCount(String keyTempoFilter, String keyEnteFilter, String keyRilevazioneFilter, String keyStatoRilevazioneFilter) throws ApplicationException, ServiceException, DaoException {
		try {
			return rilevazionePianoOrganizzativoDao.getRilevazioniPianiOrganizzativiByFiltriCount(keyTempoFilter, keyEnteFilter, keyRilevazioneFilter, keyStatoRilevazioneFilter);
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
	public Set<RilevazionePianoOrganizzativoDto> getRilevazioniPianiOrganizzativiByFiltri(String keyTempoFilter, String keyEnteFilter, String keyRilevazioneFilter, String keyStatoRilevazioneFilter, Long currentPage) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<RilevazionePianoOrganizzativoDto> rilevazioniPianiOrganizzativiDto = new LinkedHashSet<>();
			
			Set<RilevazionePianoOrganizzativo> rilevazioniPianiOrganizzativi = rilevazionePianoOrganizzativoDao.getRilevazioniPianiOrganizzativiByFiltri(keyTempoFilter, keyEnteFilter, keyRilevazioneFilter, keyStatoRilevazioneFilter, currentPage);
			if (Objects.nonNull(rilevazioniPianiOrganizzativi)) {
				Iterator<RilevazionePianoOrganizzativo> itRilevazioniPianiOrganizzativi = rilevazioniPianiOrganizzativi.iterator();
				while (itRilevazioniPianiOrganizzativi.hasNext()) {
					RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo = itRilevazioniPianiOrganizzativi.next();
					
					String codice = rilevazionePianoOrganizzativo.getPianoOrganizzativo().getEnte().getCodice();
					String descrizione = rilevazionePianoOrganizzativo.getPianoOrganizzativo().getEnte().getDescrizione();
					
					RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = mapper.map(rilevazionePianoOrganizzativo, RilevazionePianoOrganizzativoDto.class);
					rilevazionePianoOrganizzativoDto.getPianoOrganizzativo().getEnte().setDescrizioneEstesa(StringUtils.join(codice, GenericConstants.FLAG_CONCATENE_MINUS, descrizione));
					
					rilevazioniPianiOrganizzativiDto.add(rilevazionePianoOrganizzativoDto);
				}
			}
			
			return rilevazioniPianiOrganizzativiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<RilevazionePianoOrganizzativoDto> getRilevazioniPianoOrganizzativoByKeyEnte(String keyEnte) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<RilevazionePianoOrganizzativoDto> rilevazioniPianiOrganizzativiDto = new LinkedHashSet<>();
			
			Set<RilevazionePianoOrganizzativo> rilevazioniPianiOrganizzativi = rilevazionePianoOrganizzativoDao.getRilevazioniPianoOrganizzativoByKeyEnte(keyEnte);
			if (Objects.nonNull(rilevazioniPianiOrganizzativi)) {
				Iterator<RilevazionePianoOrganizzativo> itRilevazioniPianiOrganizzativi = rilevazioniPianiOrganizzativi.iterator();
				while (itRilevazioniPianiOrganizzativi.hasNext()) {
					RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo = itRilevazioniPianiOrganizzativi.next();
					
					String codice = rilevazionePianoOrganizzativo.getPianoOrganizzativo().getEnte().getCodice();
					String descrizione = rilevazionePianoOrganizzativo.getPianoOrganizzativo().getEnte().getDescrizione();
					
					RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = mapper.map(rilevazionePianoOrganizzativo, RilevazionePianoOrganizzativoDto.class);
					rilevazionePianoOrganizzativoDto.getPianoOrganizzativo().getEnte().setDescrizioneEstesa(StringUtils.join(codice, GenericConstants.FLAG_CONCATENE_MINUS, descrizione));
					
					rilevazioniPianiOrganizzativiDto.add(rilevazionePianoOrganizzativoDto);
				}
			}
			
			return rilevazioniPianiOrganizzativiDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public RilevazionePianoOrganizzativoDto getRilevazionePianoOrganizzativoByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo = rilevazionePianoOrganizzativoDao.getRilevazionePianoOrganizzativoByKey(key);
			
			RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = null;
			if (Objects.nonNull(rilevazionePianoOrganizzativo)) {
				Ente ente = rilevazionePianoOrganizzativo.getPianoOrganizzativo().getEnte();
				String codiceEnte = ente.getCodice();
				String descrizioneEnte = ente.getDescrizione();
				
				rilevazionePianoOrganizzativoDto = mapper.map(rilevazionePianoOrganizzativo, RilevazionePianoOrganizzativoDto.class);
				rilevazionePianoOrganizzativoDto.getPianoOrganizzativo().getEnte().setDescrizioneEstesa(StringUtils.join(codiceEnte, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneEnte));
				rilevazionePianoOrganizzativoDto.setFlagCoperturaStatoAttivo((DateUtils.truncate(rilevazionePianoOrganizzativo.getDataScadenza(), Calendar.DATE).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(rilevazionePianoOrganizzativo.getDataScadenza(), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) && StringUtils.equals(rilevazionePianoOrganizzativo.getStatoRilevazione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_STATO_RILEVAZIONE_NON_COMPLETO) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
				rilevazionePianoOrganizzativoDto.setFlagMonitoraggioStatoAttivo((DateUtils.truncate(rilevazionePianoOrganizzativo.getDataScadenza(), Calendar.DATE).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(rilevazionePianoOrganizzativo.getDataScadenza(), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
			}
			
			return rilevazionePianoOrganizzativoDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public void confirm(RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto) throws ApplicationException, ServiceException, DaoException {
		try {
			String codiceStatoRilevazioneCompleto = configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_STATO_RILEVAZIONE_COMPLETO).getCodiceRiferimento();
			StatoRilevazione statoRilevazione = statoRilevazioneDao.getStatoByKey(codiceStatoRilevazioneCompleto);
			
			RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo = rilevazionePianoOrganizzativoDao.getRilevazionePianoOrganizzativoByKey(rilevazionePianoOrganizzativoDto.getKey());
			rilevazionePianoOrganizzativo.setStatoRilevazione(statoRilevazione);
			rilevazionePianoOrganizzativo.setUtenteModifica(rilevazionePianoOrganizzativoDto.getUtenteModifica());
			
			rilevazionePianoOrganizzativoDao.modify(rilevazionePianoOrganizzativo);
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
	public void modify(RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto) throws ApplicationException, ServiceException, DaoException {
		try {
			PianoOrganizzativo pianoOrganizzativo = pianoOrganizzativoDao.getPianoOrganizzativoByKey(rilevazionePianoOrganizzativoDto.getPianoOrganizzativo().getKey());

			RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo = mapper.map(rilevazionePianoOrganizzativoDto, RilevazionePianoOrganizzativo.class);
			rilevazionePianoOrganizzativo.getPianoOrganizzativo().setPianoOrganizzativoDocumenti(pianoOrganizzativo.getPianoOrganizzativoDocumenti());
			
			rilevazionePianoOrganizzativo.setDataScadenza(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT));
			rilevazionePianoOrganizzativo.setUtenteModifica(rilevazionePianoOrganizzativoDto.getUtenteModifica());
			
			rilevazionePianoOrganizzativoDao.modify(rilevazionePianoOrganizzativo);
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