package it.ariaspa.poas.spring.services.impl;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import javax.persistence.Tuple;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.dozer.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.IDocumentoRuoloDao;
import it.ariaspa.poas.model.dao.IPianoOrganizzativoDocumentoDao;
import it.ariaspa.poas.model.entities.DocumentoRuolo;
import it.ariaspa.poas.model.entities.Permesso;
import it.ariaspa.poas.model.entities.PianoOrganizzativoDocumento;
import it.ariaspa.poas.model.entities.StatoDocumento;
import it.ariaspa.poas.spring.dto.PermessoDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDocumentoDto;
import it.ariaspa.poas.spring.dto.RuoloDto;
import it.ariaspa.poas.spring.dto.StatoDocumentoDto;
import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoDocumentoService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class PianoOrganizzativoDocumentoService implements IPianoOrganizzativoDocumentoService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IPianoOrganizzativoDocumentoDao pianoOrganizzativoDocumentoDao;
	@Autowired
	private IDocumentoRuoloDao documentoRuoloDao;
	
	@Override
	public Long getPianoOrganizzativoDocumentiAssentiCount(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException {
		try {
			return pianoOrganizzativoDocumentoDao.getPianoOrganizzativoDocumentiAssentiCount(keyPianoOrganizzativo);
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
	public HashMap<String, Timestamp> getCoerenzaDocumentiGenerati(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException {
		try {
			Tuple tuple = pianoOrganizzativoDocumentoDao.getCoerenzaDocumentiGenerati(keyPianoOrganizzativo);
			
			Timestamp dataMinimaGenerazioneDocumento = (Timestamp) tuple.get(0);
			Timestamp dataUltimaModifica = (Timestamp) tuple.get(1);
			
			HashMap<String, Timestamp> map = new HashMap<>();
			map.put("dataMinimaGenerazioneDocumento", dataMinimaGenerazioneDocumento);
			map.put("dataUltimaModifica", dataUltimaModifica);
			
			return map;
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
	public PianoOrganizzativoDocumentoDto getPianoOrganizzativoDocumentoByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			PianoOrganizzativoDocumento pianoOrganizzativoDocumento = pianoOrganizzativoDocumentoDao.getPianoOrganizzativoDocumentoByKey(key);
			return mapper.map(pianoOrganizzativoDocumento, PianoOrganizzativoDocumentoDto.class);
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
	public Set<PianoOrganizzativoDocumentoDto> getPianoOrganizzativoDocumenti(String keyPianoOrganizzativo, String keyTipologiaDocumento) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<PianoOrganizzativoDocumentoDto> pianiOrganizzativiDocumentiDto = new LinkedHashSet<>();
			
			Set<PianoOrganizzativoDocumento> pianiOrganizzativiDocumenti = pianoOrganizzativoDocumentoDao.getPianoOrganizzativoDocumenti(keyPianoOrganizzativo, keyTipologiaDocumento);
			if (Objects.nonNull(pianiOrganizzativiDocumenti)) {
				Iterator<PianoOrganizzativoDocumento> itPianiOrganizzativiDocumenti = pianiOrganizzativiDocumenti.iterator();
				while (itPianiOrganizzativiDocumenti.hasNext()) {
					PianoOrganizzativoDocumento pianoOrganizzativoDocumento = itPianiOrganizzativiDocumenti.next();
					String keyDocumento = pianoOrganizzativoDocumento.getDocumento().getKey();
					
					Optional<UtenteRuoloViewDto> utenteRuoloViewAttivoDto = ((UtenteViewDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUtenteRuoli().stream().filter(utenteRuoloViewDto -> utenteRuoloViewDto.getFlagAttivo().compareTo(Boolean.TRUE) == 0).findAny();
					RuoloDto ruoloDto = utenteRuoloViewAttivoDto.get().getRuolo();
					
					DocumentoRuolo documentoRuolo = documentoRuoloDao.getDocumentoRuoloByNaturalId(keyDocumento, ruoloDto.getKey());
					Permesso permesso = documentoRuolo.getPermesso();
					
					PianoOrganizzativoDocumentoDto pianoOrganizzativoDocumentoDto = mapper.map(pianoOrganizzativoDocumento, PianoOrganizzativoDocumentoDto.class);
					pianoOrganizzativoDocumentoDto.setPermessoAttivo(mapper.map(permesso, PermessoDto.class));
					
					pianiOrganizzativiDocumentiDto.add(pianoOrganizzativoDocumentoDto);
				}
			}

			return pianiOrganizzativiDocumentiDto;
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
	public Set<PianoOrganizzativoDocumentoDto> getPianoOrganizzativoDocumentiDaProtocollare(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<PianoOrganizzativoDocumentoDto> pianiOrganizzativiDocumentiDto = new LinkedHashSet<>();
			
			Set<PianoOrganizzativoDocumento> pianiOrganizzativiDocumenti = pianoOrganizzativoDocumentoDao.getPianoOrganizzativoDocumentiDaProtocollare(keyPianoOrganizzativo);
			if (Objects.nonNull(pianiOrganizzativiDocumenti)) {
				Iterator<PianoOrganizzativoDocumento> itPianiOrganizzativiDocumenti = pianiOrganizzativiDocumenti.iterator();
				while (itPianiOrganizzativiDocumenti.hasNext()) {
					PianoOrganizzativoDocumento pianoOrganizzativoDocumento = itPianiOrganizzativiDocumenti.next();
					
					PianoOrganizzativoDocumentoDto pianoOrganizzativoDocumentoDto = mapper.map(pianoOrganizzativoDocumento, PianoOrganizzativoDocumentoDto.class);
					pianiOrganizzativiDocumentiDto.add(pianoOrganizzativoDocumentoDto);
				}
			}

			return pianiOrganizzativiDocumentiDto;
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
	public void modify(PianoOrganizzativoDocumentoDto pianoOrganizzativoDocumentoDto) throws ApplicationException, ServiceException, DaoException {
		try {
			PianoOrganizzativoDocumento pianoOrganizzativoDocumento = pianoOrganizzativoDocumentoDao.getPianoOrganizzativoDocumentoByKey(pianoOrganizzativoDocumentoDto.getKey());

			StatoDocumentoDto statoDocumentoDto = pianoOrganizzativoDocumentoDto.getStatoDocumento();
			if (Objects.nonNull(statoDocumentoDto)) {
				StatoDocumento statoDocumento = mapper.map(statoDocumentoDto, StatoDocumento.class);
				pianoOrganizzativoDocumento.setStatoDocumento(statoDocumento);
			} else {
				pianoOrganizzativoDocumento.setStatoDocumento(null);
			}
			
			pianoOrganizzativoDocumento.setUuidProcesso(pianoOrganizzativoDocumentoDto.getUuidProcesso());
			pianoOrganizzativoDocumento.setDataProcesso(pianoOrganizzativoDocumentoDto.getDataProcesso());
			pianoOrganizzativoDocumento.setUtenteProcesso(pianoOrganizzativoDocumentoDto.getUtenteProcesso());
			
			pianoOrganizzativoDocumentoDao.modify(pianoOrganizzativoDocumento);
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