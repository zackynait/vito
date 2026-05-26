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
import it.ariaspa.poas.model.dao.ICategoriaDao;
import it.ariaspa.poas.model.dao.IConfigDao;
import it.ariaspa.poas.model.dao.IDipartimentoGestionaleDao;
import it.ariaspa.poas.model.dao.IFunzioneDao;
import it.ariaspa.poas.model.dao.IFunzioneSourceDao;
import it.ariaspa.poas.model.dao.IStaffSourceDao;
import it.ariaspa.poas.model.dao.IUnitaOrganizzativaDao;
import it.ariaspa.poas.model.entities.Azione;
import it.ariaspa.poas.model.entities.Categoria;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.entities.DipartimentoGestionale;
import it.ariaspa.poas.model.entities.Funzione;
import it.ariaspa.poas.model.entities.FunzioneSource;
import it.ariaspa.poas.model.entities.StaffSource;
import it.ariaspa.poas.model.entities.UnitaOrganizzativa;
import it.ariaspa.poas.spring.dto.FunzioneDto;
import it.ariaspa.poas.spring.dto.FunzioneSourceDto;
import it.ariaspa.poas.spring.dto.StaffSourceDto;
import it.ariaspa.poas.spring.services.IFunzioneService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class FunzioneService implements IFunzioneService {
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
	private ICategoriaDao categoriaDao;
	@Autowired
    private IDipartimentoGestionaleDao dipartimentoGestionaleDao;
	@Autowired
    private IStaffSourceDao staffSourceDao;
	@Autowired
    private IFunzioneSourceDao funzioneSourceDao;
	@Autowired
    private IFunzioneDao funzioneDao;
	@Autowired
    private IUnitaOrganizzativaDao unitaOrganizzativaDao;
	
	@Override
	public Long getFunzioniCountByFiltri(String codiceStaffSourceFilter, String codiceFilter, String descrizioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException {
		try {
			return funzioneDao.getFunzioniCountByFiltri(codiceStaffSourceFilter, codiceFilter, descrizioneFilter, keyAzioneFilter, dataModificaDaFilter, dataModificaAFilter, keyCategoria, keyPianoOrganizzativo);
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
	public Set<FunzioneDto> getFunzioniByFiltri(String codiceStaffSourceFilter, String codiceFilter, String descrizioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<FunzioneDto> funzioniDto = new LinkedHashSet<>();
			
			Set<Funzione> funzioni = funzioneDao.getFunzioniByFiltri(codiceStaffSourceFilter, codiceFilter, descrizioneFilter, keyAzioneFilter, dataModificaDaFilter, dataModificaAFilter, keyCategoria, keyPianoOrganizzativo, currentPage);
			if (Objects.nonNull(funzioni)) {
				Iterator<Funzione> itFunzioni = funzioni.iterator();
				while (itFunzioni.hasNext()) {
					Funzione funzione = itFunzioni.next();
					
					String codiceTipologiaEnte = funzione.getPianoOrganizzativo().getEnte().getTipologiaEnte().getCodice();
					String codiceCategoriaTrascodificato = funzione.getCategoria().getConfig().getCodice();
					String codiceStaffSource = funzione.getCodiceStaffSource();
					Integer progressivo = funzione.getProgressivo();
					Timestamp dataInserimento = funzione.getDataInserimento();
					
					FunzioneDto funzioneDto = mapper.map(funzione, FunzioneDto.class);
					funzioneDto.setProgressivo(StringUtils.leftPad(Integer.toString(progressivo), 2, Integer.toString(0)));
					
					if (StringUtils.equals(codiceCategoriaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_FUNZIONI_DIPARTIMENTALE)) {
						DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByNaturalId(keyPianoOrganizzativo, codiceStaffSource);
						if (Objects.nonNull(dipartimentoGestionale)) {
							String descrizioneDipartimentoGestionale = dipartimentoGestionale.getDescrizione();
							
							StaffSourceDto staffSourceDto = new StaffSourceDto();
							staffSourceDto.setCodice(codiceStaffSource);
							staffSourceDto.setDescrizione(descrizioneDipartimentoGestionale);
							staffSourceDto.setDescrizioneEstesa(StringUtils.join(codiceStaffSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoGestionale));
							
							funzioneDto.setStaffSource(staffSourceDto);
						}
					} else if (StringUtils.equals(codiceCategoriaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_FUNZIONI_DIREZIONALE)) {
						Categoria categoria = categoriaDao.getCategoriaByKey(keyCategoria);
						String codiceCategoria = categoria.getCodice();
						
						StaffSource staffSource = staffSourceDao.getStaff(codiceStaffSource, codiceTipologiaEnte, codiceCategoria, dataInserimento);
						if (Objects.nonNull(staffSource)) {
							String descrizioneStaffSource = staffSource.getDescrizione();
							
							StaffSourceDto staffSourceDto = new StaffSourceDto();
							staffSourceDto.setCodice(codiceStaffSource);
							staffSourceDto.setDescrizione(descrizioneStaffSource);
							staffSourceDto.setDescrizioneEstesa(StringUtils.join(codiceStaffSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneStaffSource));
							
							funzioneDto.setStaffSource(staffSourceDto);
						}
					}
					
					FunzioneSource funzioneSource = funzione.getFunzioneSource();
					if (Objects.nonNull(funzioneSource)) {
						FunzioneSourceDto funzioneSourceDto = funzioneDto.getFunzioneSource();
						
						String codiceFunzioneSourceSource = funzioneSource.getCodice();
						String descrizioneFunzioneSourceSource = funzioneSource.getDescrizione();
						
						funzioneSourceDto.setDescrizioneEstesa(StringUtils.join(codiceFunzioneSourceSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneFunzioneSourceSource));
					}
					
					funzioniDto.add(funzioneDto);
				}
			}
			
			return funzioniDto;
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
	public Set<FunzioneDto> getFunzioniByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<FunzioneDto> funzioniDto = new LinkedHashSet<>();
			
			Set<Funzione> funzioni = funzioneDao.getFunzioniByKeyPianoOrganizzativo(keyPianoOrganizzativo);
			if (Objects.nonNull(funzioni)) {
				Iterator<Funzione> itFunzioni = funzioni.iterator();
				while (itFunzioni.hasNext()) {
					Funzione funzione = itFunzioni.next();
					
					String codiceTipologiaEnte = funzione.getPianoOrganizzativo().getEnte().getTipologiaEnte().getCodice();
					String codiceCategoria = funzione.getCategoria().getCodice();
					String codiceCategoriaTrascodificato = funzione.getCategoria().getConfig().getCodice();
					String codice = funzione.getCodice();
					String descrizione = funzione.getDescrizione();
					String codiceStaffSource = funzione.getCodiceStaffSource();
					Integer progressivo = funzione.getProgressivo();
					Timestamp dataInserimento = funzione.getDataInserimento();
					
					FunzioneDto funzioneDto = mapper.map(funzione, FunzioneDto.class);
					funzioneDto.setProgressivo(StringUtils.leftPad(Integer.toString(progressivo), 2, Integer.toString(0)));
					funzioneDto.setDescrizioneEstesa(StringUtils.join(codice, GenericConstants.FLAG_CONCATENE_MINUS, descrizione));
					
					if (StringUtils.equals(codiceCategoriaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_FUNZIONI_DIPARTIMENTALE)) {
						DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByNaturalId(keyPianoOrganizzativo, codiceStaffSource);
						if (Objects.nonNull(dipartimentoGestionale)) {
							String descrizioneDipartimentoGestionale = dipartimentoGestionale.getDescrizione();
							
							StaffSourceDto staffSourceDto = new StaffSourceDto();
							staffSourceDto.setCodice(codiceStaffSource);
							staffSourceDto.setDescrizione(descrizioneDipartimentoGestionale);
							staffSourceDto.setDescrizioneEstesa(StringUtils.join(codiceStaffSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoGestionale));
							
							funzioneDto.setStaffSource(staffSourceDto);
						}
					} else if (StringUtils.equals(codiceCategoriaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_FUNZIONI_DIREZIONALE)) {
						StaffSource staffSource = staffSourceDao.getStaff(codiceStaffSource, codiceTipologiaEnte, codiceCategoria, dataInserimento);
						if (Objects.nonNull(staffSource)) {
							String descrizioneStaffSource = staffSource.getDescrizione();
							
							StaffSourceDto staffSourceDto = new StaffSourceDto();
							staffSourceDto.setCodice(codiceStaffSource);
							staffSourceDto.setDescrizione(descrizioneStaffSource);
							staffSourceDto.setDescrizioneEstesa(StringUtils.join(codiceStaffSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneStaffSource));
							
							funzioneDto.setStaffSource(staffSourceDto);
						}
					}
					
					FunzioneSource funzioneSource = funzione.getFunzioneSource();
					if (Objects.nonNull(funzioneSource)) {
						FunzioneSourceDto funzioneSourceDto = funzioneDto.getFunzioneSource();
						
						String codiceFunzioneSourceSource = funzioneSource.getCodice();
						String descrizioneFunzioneSourceSource = funzioneSource.getDescrizione();
						
						funzioneSourceDto.setDescrizioneEstesa(StringUtils.join(codiceFunzioneSourceSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneFunzioneSourceSource));
					}
					
					funzioniDto.add(funzioneDto);
				}
			}
			
			return funzioniDto;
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
	public FunzioneDto getFunzioneByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			Funzione funzione = funzioneDao.getFunzioneByKey(key);
			
			String keyPianoOrganizzativo = funzione.getPianoOrganizzativo().getKey();
			String codiceCategoria = funzione.getCategoria().getCodice();
			String codiceCategoriaTrascodificato = funzione.getCategoria().getConfig().getCodice();
			String codiceTipologiaEnte = funzione.getPianoOrganizzativo().getEnte().getTipologiaEnte().getCodice();
			String codiceStaffSource = funzione.getCodiceStaffSource();
			Integer progressivo = funzione.getProgressivo();
			Timestamp dataInserimento = funzione.getDataInserimento();
			
			FunzioneDto funzioneDto = mapper.map(funzione, FunzioneDto.class);
			funzioneDto.setProgressivo(StringUtils.leftPad(Integer.toString(progressivo), 2, Integer.toString(0)));
			
			if (StringUtils.equals(codiceCategoriaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_FUNZIONI_DIPARTIMENTALE)) {
				DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByNaturalId(keyPianoOrganizzativo, codiceStaffSource);
				if (Objects.nonNull(dipartimentoGestionale)) {
					String descrizioneDipartimentoGestionale = dipartimentoGestionale.getDescrizione();
					
					StaffSourceDto staffSourceDto = new StaffSourceDto();
					staffSourceDto.setCodice(codiceStaffSource);
					staffSourceDto.setDescrizione(descrizioneDipartimentoGestionale);
					staffSourceDto.setDescrizioneEstesa(StringUtils.join(codiceStaffSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoGestionale));
					
					funzioneDto.setStaffSource(staffSourceDto);
				}
			} else if (StringUtils.equals(codiceCategoriaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_FUNZIONI_DIREZIONALE)) {
				StaffSource staffSource = staffSourceDao.getStaff(codiceStaffSource, codiceTipologiaEnte, codiceCategoria, dataInserimento);
				if (Objects.nonNull(staffSource)) {
					String descrizioneStaffSource = staffSource.getDescrizione();
					
					StaffSourceDto staffSourceDto = new StaffSourceDto();
					staffSourceDto.setCodice(codiceStaffSource);
					staffSourceDto.setDescrizione(descrizioneStaffSource);
					staffSourceDto.setDescrizioneEstesa(StringUtils.join(codiceStaffSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneStaffSource));
					
					funzioneDto.setStaffSource(staffSourceDto);
				}
			}
			
			FunzioneSource funzioneSource = funzione.getFunzioneSource();
			if (Objects.nonNull(funzioneSource)) {
				FunzioneSourceDto funzioneSourceDto = funzioneDto.getFunzioneSource();
				
				String codiceFunzioneSourceSource = funzioneSource.getCodice();
				String descrizioneFunzioneSourceSource = funzioneSource.getDescrizione();
				
				funzioneSourceDto.setDescrizioneEstesa(StringUtils.join(codiceFunzioneSourceSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneFunzioneSourceSource));
			}
			
			return funzioneDto;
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
	public FunzioneDto getFunzionePreviousByNaturalId(String keyPianoOrganizzativo, String codiceFunzione) throws ApplicationException, ServiceException, DaoException {
		try {
			Funzione funzionePrevious = funzioneDao.getFunzionePreviousByNaturalId(keyPianoOrganizzativo, codiceFunzione);
			
			FunzioneDto funzionePreviousDto = null;
			if (Objects.nonNull(funzionePrevious)) {
				String codiceCategoria = funzionePrevious.getCategoria().getCodice();
				String codiceCategoriaTrascodificato = funzionePrevious.getCategoria().getConfig().getCodice();
				String codiceTipologiaEnte = funzionePrevious.getPianoOrganizzativo().getEnte().getTipologiaEnte().getCodice();
				String codiceStaffSource = funzionePrevious.getCodiceStaffSource();
				Integer progressivo = funzionePrevious.getProgressivo();
				Timestamp dataInserimento = funzionePrevious.getDataInserimento();
				
				funzionePreviousDto = mapper.map(funzionePrevious, FunzioneDto.class);
				funzionePreviousDto.setProgressivo(StringUtils.leftPad(Integer.toString(progressivo), 2, Integer.toString(0)));
				
				if (StringUtils.equals(codiceCategoriaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_FUNZIONI_DIPARTIMENTALE)) {
					DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByNaturalId(keyPianoOrganizzativo, codiceStaffSource);
					if (Objects.nonNull(dipartimentoGestionale)) {
						String descrizioneDipartimentoGestionale = dipartimentoGestionale.getDescrizione();
						
						StaffSourceDto staffSourceDto = new StaffSourceDto();
						staffSourceDto.setCodice(codiceStaffSource);
						staffSourceDto.setDescrizione(descrizioneDipartimentoGestionale);
						staffSourceDto.setDescrizioneEstesa(StringUtils.join(codiceStaffSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoGestionale));
						
						funzionePreviousDto.setStaffSource(staffSourceDto);
					}
				} else if (StringUtils.equals(codiceCategoriaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_FUNZIONI_DIREZIONALE)) {
					StaffSource staffSource = staffSourceDao.getStaff(codiceStaffSource, codiceTipologiaEnte, codiceCategoria, dataInserimento);
					if (Objects.nonNull(staffSource)) {
						String descrizioneStaffSource = staffSource.getDescrizione();
						
						StaffSourceDto staffSourceDto = new StaffSourceDto();
						staffSourceDto.setCodice(codiceStaffSource);
						staffSourceDto.setDescrizione(descrizioneStaffSource);
						staffSourceDto.setDescrizioneEstesa(StringUtils.join(codiceStaffSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneStaffSource));
						
						funzionePreviousDto.setStaffSource(staffSourceDto);
					}
				}
				
				FunzioneSource funzioneSource = funzionePrevious.getFunzioneSource();
				if (Objects.nonNull(funzioneSource)) {
					FunzioneSourceDto funzioneSourceDto = funzionePreviousDto.getFunzioneSource();
					
					String codiceFunzioneSourceSource = funzioneSource.getCodice();
					String descrizioneFunzioneSourceSource = funzioneSource.getDescrizione();
					
					funzioneSourceDto.setDescrizioneEstesa(StringUtils.join(codiceFunzioneSourceSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneFunzioneSourceSource));
				}
			}
			
			return funzionePreviousDto;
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
	public String generateProgressivo(String keyPianoOrganizzativo, String codiceFunzione) throws ApplicationException, ServiceException, DaoException {
		try {
			return funzioneDao.generateProgressivo(keyPianoOrganizzativo, codiceFunzione);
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
	public void undo(FunzioneDto funzioneDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Funzione funzione = funzioneDao.getFunzioneByKey(funzioneDto.getKey());
			
			Funzione funzionePrevious = funzioneDao.getFunzionePreviousByNaturalId(funzione.getPianoOrganizzativo().getKey(), funzione.getCodice());
			if (Objects.isNull(funzionePrevious)) throw new ApplicationException(messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_ERROR_OCCURRENCE_VERSION_PREVIOUS, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_FUNZIONE_SELEZIONATA)}, null));
			
			Funzione funzioneUndo = mapper.map(funzionePrevious, Funzione.class);
			funzioneUndo.setKey(funzione.getKey());
			funzioneUndo.setPianoOrganizzativo(funzione.getPianoOrganizzativo());
			
			if (Arrays.asList(new String[] {ConfigConstants.CONFIG_CODICE_STATO_APPROVATO, ConfigConstants.CONFIG_CODICE_STATO_APPROVATO_CON_PRESCRIZIONE, ConfigConstants.CONFIG_CODICE_STATO_MODIFICATO}).contains(funzionePrevious.getPianoOrganizzativo().getStato().getConfig().getCodice()) && (funzionePrevious.getDataAttuazione().equals(funzionePrevious.getPianoOrganizzativo().getDataInizioValidita()) || funzionePrevious.getDataAttuazione().after(funzionePrevious.getPianoOrganizzativo().getDataInizioValidita())) && (funzionePrevious.getDataAttuazione().equals(funzionePrevious.getPianoOrganizzativo().getDataFineValidita()) || funzionePrevious.getDataAttuazione().before(funzionePrevious.getPianoOrganizzativo().getDataFineValidita()))) {
				Config configAzioneDaMantenere = configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_AZIONE_MANTENERE);
				
				Azione azioneDaMantenere = new Azione(); 
				azioneDaMantenere.setKey(configAzioneDaMantenere.getCodiceRiferimento());
				azioneDaMantenere.setConfig(configAzioneDaMantenere);
				
				funzioneUndo.setAzione(azioneDaMantenere);				
			}
			
			UnitaOrganizzativa unitaOrganizzativaComplessaAfferente = funzionePrevious.getUnitaOrganizzativa();
			if (Objects.nonNull(unitaOrganizzativaComplessaAfferente)) {
				String codiceUnitaOrganizzativa = unitaOrganizzativaComplessaAfferente.getCodice();
				String codicePresidioSource = unitaOrganizzativaComplessaAfferente.getPresidioSource().getCodice();
				
				UnitaOrganizzativa unitaOrganizzativaComplessaAfferenteUndo = unitaOrganizzativaDao.getUnitaOrganizzativaByNaturalId(funzione.getPianoOrganizzativo().getKey(), codiceUnitaOrganizzativa, codicePresidioSource);
				funzioneUndo.setUnitaOrganizzativa(unitaOrganizzativaComplessaAfferenteUndo);
			}
			
			funzioneDao.modify(funzioneUndo);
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
	public void insert(FunzioneDto funzioneDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Funzione funzione = mapper.map(funzioneDto, Funzione.class);
			funzione.setCodiceStaffSource(funzioneDto.getStaffSource().getCodice());
			
			FunzioneSource funzioneSource = funzioneSourceDao.getFunzioneByNaturalId(funzioneDto.getFunzioneSource().getCodice(), new Timestamp(System.currentTimeMillis()));
			funzione.setFunzioneSource(funzioneSource);
			
			funzioneDao.insert(funzione);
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
	public void modify(FunzioneDto funzioneDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Funzione funzione = mapper.map(funzioneDto, Funzione.class);
			funzione.setCodiceStaffSource(funzioneDto.getStaffSource().getCodice());
			
			Funzione _funzione = funzioneDao.getFunzioneByKey(funzioneDto.getKey());
			funzione.setFunzioneSource(_funzione.getFunzioneSource());
			
			funzioneDao.modify(funzione);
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
	public void delete(FunzioneDto funzioneDto) throws ApplicationException, ServiceException, DaoException {
		try {
			Funzione funzione = funzioneDao.getFunzioneByKey(funzioneDto.getKey());
			funzioneDao.delete(funzione);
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