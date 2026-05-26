package it.ariaspa.poas.spring.services.impl;

import java.sql.Timestamp;
import java.util.Arrays;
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
import org.springframework.context.MessageSource;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.IConfigDao;
import it.ariaspa.poas.model.dao.IDipartimentoGestionaleDao;
import it.ariaspa.poas.model.dao.IDipartimentoGestionaleSourceDao;
import it.ariaspa.poas.model.entities.Azione;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.entities.DipartimentoGestionale;
import it.ariaspa.poas.model.entities.DipartimentoGestionaleSource;
import it.ariaspa.poas.spring.dto.DipartimentoGestionaleDto;
import it.ariaspa.poas.spring.services.IDipartimentoGestionaleService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class DipartimentoGestionaleService implements IDipartimentoGestionaleService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
    private MessageSource messageSource;
	@Autowired
	private Mapper mapper;
	@Autowired
	private IConfigDao configDao;
	@Autowired
    private IDipartimentoGestionaleSourceDao dipartimentoGestionaleSourceDao;
	@Autowired
    private IDipartimentoGestionaleDao dipartimentoGestionaleDao;
	
	@Override
	public Long getDipartimentiGestionaliCountByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException {
		try {
			return dipartimentoGestionaleDao.getDipartimentiGestionaliCountByFiltri(codiceFilter, descrizioneFilter, keyDirezioneFilter, keyAzioneFilter, dataModificaDaFilter, dataModificaAFilter, keyPianoOrganizzativo);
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
	public Set<DipartimentoGestionaleDto> getDipartimentiGestionaliByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<DipartimentoGestionaleDto> dipartimentiGestionaliDto = new LinkedHashSet<>();
			
			Set<DipartimentoGestionale> dipartimentiGestionali = dipartimentoGestionaleDao.getDipartimentiGestionaliByFiltri(codiceFilter, descrizioneFilter, keyDirezioneFilter, keyAzioneFilter, dataModificaDaFilter, dataModificaAFilter, keyPianoOrganizzativo, currentPage);
			if (Objects.nonNull(dipartimentiGestionali)) {
				Iterator<DipartimentoGestionale> itDipartimentiGestionali = dipartimentiGestionali.iterator();
				while (itDipartimentiGestionali.hasNext()) {
					DipartimentoGestionale dipartimentoGestionale = itDipartimentiGestionali.next();
					
					String codiceDipartimentoGestionale = dipartimentoGestionale.getCodice();
					String descrizioneDipartimentoGestionale = dipartimentoGestionale.getDescrizione();
					Integer progressivo = dipartimentoGestionale.getProgressivo();

					DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(dipartimentoGestionale, DipartimentoGestionaleDto.class);
					dipartimentoGestionaleDto.setDescrizioneEstesa(StringUtils.join(codiceDipartimentoGestionale, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoGestionale));
					dipartimentoGestionaleDto.setProgressivo(StringUtils.leftPad(Integer.toString(progressivo), 2, Integer.toString(0)));
					
					dipartimentiGestionaliDto.add(dipartimentoGestionaleDto);
				}
			}
			
			return dipartimentiGestionaliDto;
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
	public Set<DipartimentoGestionaleDto> getDipartimentiGestionaliByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<DipartimentoGestionaleDto> dipartimentiGestionaliDto = new LinkedHashSet<>();
			
			Set<DipartimentoGestionale> dipartimentiGestionali = dipartimentoGestionaleDao.getDipartimentiGestionaliByKeyPianoOrganizzativo(keyPianoOrganizzativo);
			if (Objects.nonNull(dipartimentiGestionali)) {
				Iterator<DipartimentoGestionale> itDipartimentiGestionali = dipartimentiGestionali.iterator();
				while (itDipartimentiGestionali.hasNext()) {
					DipartimentoGestionale dipartimentoGestionale = itDipartimentiGestionali.next();
					
					String codiceDipartimentoGestionale = dipartimentoGestionale.getCodice();
					String descrizioneDipartimentoGestionale = dipartimentoGestionale.getDescrizione();
					Integer progressivo = dipartimentoGestionale.getProgressivo();
					
					DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(dipartimentoGestionale, DipartimentoGestionaleDto.class);
					dipartimentoGestionaleDto.setDescrizioneEstesa(StringUtils.join(codiceDipartimentoGestionale, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoGestionale));
					dipartimentoGestionaleDto.setProgressivo(StringUtils.leftPad(Integer.toString(progressivo), 2, Integer.toString(0)));
					
					dipartimentiGestionaliDto.add(dipartimentoGestionaleDto);
				}
			}
			
			return dipartimentiGestionaliDto;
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
	public DipartimentoGestionaleDto getDipartimentoGestionaleByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByKey(key);
			
			String codiceDipartimentoGestionale = dipartimentoGestionale.getCodice();
			String descrizioneDipartimentoGestionale = dipartimentoGestionale.getDescrizione();
			Integer progressivo = dipartimentoGestionale.getProgressivo();
			
			DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(dipartimentoGestionale, DipartimentoGestionaleDto.class);
			dipartimentoGestionaleDto.setDescrizioneEstesa(StringUtils.join(codiceDipartimentoGestionale, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoGestionale));
			dipartimentoGestionaleDto.setProgressivo(StringUtils.leftPad(Integer.toString(progressivo), 2, Integer.toString(0)));
			
			return dipartimentoGestionaleDto;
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
	public DipartimentoGestionaleDto getDipartimentoGestionalePreviousByNaturalId(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, ServiceException, DaoException {
		try {
			DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionalePreviousByNaturalId(keyPianoOrganizzativo, codiceDipartimento);
			
			DipartimentoGestionaleDto dipartimentoGestionaleDto = null;
			if (Objects.nonNull(dipartimentoGestionale)) {
				String codiceDipartimentoGestionale = dipartimentoGestionale.getCodice();
				String descrizioneDipartimentoGestionale = dipartimentoGestionale.getDescrizione();
				Integer progressivo = dipartimentoGestionale.getProgressivo();
				
				dipartimentoGestionaleDto = mapper.map(dipartimentoGestionale, DipartimentoGestionaleDto.class);
				dipartimentoGestionaleDto.setDescrizioneEstesa(StringUtils.join(codiceDipartimentoGestionale, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoGestionale));
				dipartimentoGestionaleDto.setProgressivo(StringUtils.leftPad(Integer.toString(progressivo), 2, Integer.toString(0)));
			}
			
			return dipartimentoGestionaleDto;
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
	public String generateProgressivo(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, ServiceException, DaoException {
		try {
			return dipartimentoGestionaleDao.generateProgressivo(keyPianoOrganizzativo, codiceDipartimento);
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
	public void undo(DipartimentoGestionaleDto dipartimentoGestionaleDto) throws ApplicationException, ServiceException, DaoException {
		try {
			DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByKey(dipartimentoGestionaleDto.getKey());
			
			DipartimentoGestionale dipartimentoGestionalePrevious = dipartimentoGestionaleDao.getDipartimentoGestionalePreviousByNaturalId(dipartimentoGestionale.getPianoOrganizzativo().getKey(), dipartimentoGestionale.getCodice());
			if (Objects.isNull(dipartimentoGestionalePrevious)) throw new ApplicationException(messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_ERROR_OCCURRENCE_VERSION_PREVIOUS, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DIPARTIMENTO_GESTIONALE_SELEZIONATO)}, null));
			
			DipartimentoGestionale dipartimentoGestionaleUndo = mapper.map(dipartimentoGestionalePrevious, DipartimentoGestionale.class);
			dipartimentoGestionaleUndo.setKey(dipartimentoGestionale.getKey());
			dipartimentoGestionaleUndo.setPianoOrganizzativo(dipartimentoGestionale.getPianoOrganizzativo());
			
			if (Arrays.asList(new String[] {ConfigConstants.CONFIG_CODICE_STATO_APPROVATO, ConfigConstants.CONFIG_CODICE_STATO_APPROVATO_CON_PRESCRIZIONE, ConfigConstants.CONFIG_CODICE_STATO_MODIFICATO}).contains(dipartimentoGestionalePrevious.getPianoOrganizzativo().getStato().getConfig().getCodice()) && (dipartimentoGestionalePrevious.getDataAttuazione().equals(dipartimentoGestionalePrevious.getPianoOrganizzativo().getDataInizioValidita()) || dipartimentoGestionalePrevious.getDataAttuazione().after(dipartimentoGestionalePrevious.getPianoOrganizzativo().getDataInizioValidita())) && (dipartimentoGestionalePrevious.getDataAttuazione().equals(dipartimentoGestionalePrevious.getPianoOrganizzativo().getDataFineValidita()) || dipartimentoGestionalePrevious.getDataAttuazione().before(dipartimentoGestionalePrevious.getPianoOrganizzativo().getDataFineValidita()))) {
				Config configAzioneDaMantenere = configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_AZIONE_MANTENERE);
				
				Azione azioneDaMantenere = new Azione(); 
				azioneDaMantenere.setKey(configAzioneDaMantenere.getCodiceRiferimento());
				azioneDaMantenere.setConfig(configAzioneDaMantenere);
				
				dipartimentoGestionaleUndo.setAzione(azioneDaMantenere);				
			}
			
			dipartimentoGestionaleDao.modify(dipartimentoGestionaleUndo);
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
	public void insert(DipartimentoGestionaleDto dipartimentoGestionaleDto) throws ApplicationException, ServiceException, DaoException {
		try {
			DipartimentoGestionale dipartimentoGestionale = mapper.map(dipartimentoGestionaleDto, DipartimentoGestionale.class);
			
			DipartimentoGestionaleSource dipartimentoGestionaleSource = dipartimentoGestionaleSourceDao.getDipartimentoByNaturalId(dipartimentoGestionaleDto.getDipartimentoGestionaleSource().getCodice(), dipartimentoGestionaleDto.getPianoOrganizzativo().getEnte().getTipologiaEnte().getCodice(), new Timestamp(System.currentTimeMillis()));
			dipartimentoGestionale.setDipartimentoGestionaleSource(dipartimentoGestionaleSource);
			
			dipartimentoGestionaleDao.insert(dipartimentoGestionale);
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
	public void modify(DipartimentoGestionaleDto dipartimentoGestionaleDto) throws ApplicationException, ServiceException, DaoException {
		try {
			DipartimentoGestionale dipartimentoGestionale = mapper.map(dipartimentoGestionaleDto, DipartimentoGestionale.class);
			
			DipartimentoGestionale _dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByKey(dipartimentoGestionaleDto.getKey());
			dipartimentoGestionale.setDipartimentoGestionaleSource(_dipartimentoGestionale.getDipartimentoGestionaleSource());
			
			dipartimentoGestionaleDao.modify(dipartimentoGestionale);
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
	public void delete(DipartimentoGestionaleDto dipartimentoGestionaleDto) throws ApplicationException, ServiceException, DaoException {
		try {
			DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByKey(dipartimentoGestionaleDto.getKey());
			dipartimentoGestionaleDao.delete(dipartimentoGestionale);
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