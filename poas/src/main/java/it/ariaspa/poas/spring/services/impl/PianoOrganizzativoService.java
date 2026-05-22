package it.ariaspa.poas.spring.services.impl;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.dozer.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.IDipartimentoFunzionaleDao;
import it.ariaspa.poas.model.dao.IDipartimentoGestionaleDao;
import it.ariaspa.poas.model.dao.IDocumentoDao;
import it.ariaspa.poas.model.dao.IFunzioneDao;
import it.ariaspa.poas.model.dao.IPianoOrganizzativoDao;
import it.ariaspa.poas.model.dao.IPianoOrganizzativoDocumentoDao;
import it.ariaspa.poas.model.dao.IReportControlloDao;
import it.ariaspa.poas.model.dao.IUnitaOrganizzativaDao;
import it.ariaspa.poas.model.dao.impl.ConfigDao;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.entities.Documento;
import it.ariaspa.poas.model.entities.PianoOrganizzativo;
import it.ariaspa.poas.model.entities.PianoOrganizzativoDocumento;
import it.ariaspa.poas.model.entities.PianoOrganizzativoDocumentoPK;
import it.ariaspa.poas.spring.dto.DocumentoEnteDto;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDocumentoDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class PianoOrganizzativoService implements IPianoOrganizzativoService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private ConfigDao configDao;
	@Autowired
	private IPianoOrganizzativoDao pianoOrganizzativoDao;
	@Autowired
	private IPianoOrganizzativoDocumentoDao pianoOrganizzativoDocumentoDao;
	@Autowired
	private IDocumentoDao documentoDao;
	@Autowired
	private IDipartimentoGestionaleDao dipartimentoGestionaleDao;
	@Autowired
	private IUnitaOrganizzativaDao unitaOrganizzativaDao;
	@Autowired
	private IFunzioneDao funzioneDao;
	@Autowired
	private IDipartimentoFunzionaleDao dipartimentoFunzionaleDao;
	@Autowired
	private IReportControlloDao reportControlloDao;
	
	@Override
	public Set<PianoOrganizzativoDto> getPianiOrganizzativiByKeyEnte(String keyEnte) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<PianoOrganizzativoDto> pianiOrganizzativiDto = new LinkedHashSet<>();
			
			Set<PianoOrganizzativo> pianiOrganizzativi = pianoOrganizzativoDao.getPianiOrganizzativiByKeyEnte(keyEnte);
			if (Objects.nonNull(pianiOrganizzativi)) {
				Iterator<PianoOrganizzativo> itPianiOrganizzativi = pianiOrganizzativi.iterator();
				while (itPianiOrganizzativi.hasNext()) {
					PianoOrganizzativo pianoOrganizzativo = itPianiOrganizzativi.next();
					
					EnteDto enteDto = mapper.map(pianoOrganizzativo.getEnte(), EnteDto.class);
					enteDto.setDescrizioneEstesa(StringUtils.join(pianoOrganizzativo.getEnte().getCodice(), GenericConstants.FLAG_CONCATENE_MINUS, pianoOrganizzativo.getEnte().getDescrizione()));
					
					PianoOrganizzativoDto pianoOrganizzativoDto = mapper.map(pianoOrganizzativo, PianoOrganizzativoDto.class);
					pianoOrganizzativoDto.setEnte(enteDto);
					logger.info("DEBUG - PianoOrganizzativo loaded: key=" + pianoOrganizzativoDto.getKey() + ", versione.key=" + (pianoOrganizzativoDto.getVersione() != null ? pianoOrganizzativoDto.getVersione().getKey() : "null") + ", versione.valore=" + (pianoOrganizzativoDto.getVersione() != null ? pianoOrganizzativoDto.getVersione().getValore() : "null") + ", versione.descrizione=" + (pianoOrganizzativoDto.getVersione() != null ? pianoOrganizzativoDto.getVersione().getDescrizione() : "null") + ", isSimplified=" + pianoOrganizzativoDto.getIsSimplified());
					pianiOrganizzativiDto.add(pianoOrganizzativoDto);
				}
			}
			
			return pianiOrganizzativiDto;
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
	public PianoOrganizzativoDto getPianoOrganizzativoByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			PianoOrganizzativo pianoOrganizzativo = pianoOrganizzativoDao.getPianoOrganizzativoByKey(key);
			
			PianoOrganizzativoDto pianoOrganizzativoDto = null;
			if (Objects.nonNull(pianoOrganizzativo)) {
				pianoOrganizzativoDto = mapper.map(pianoOrganizzativo, PianoOrganizzativoDto.class);
				
				EnteDto enteDto = mapper.map(pianoOrganizzativo.getEnte(), EnteDto.class);
				enteDto.setDescrizioneEstesa(StringUtils.join(pianoOrganizzativo.getEnte().getCodice(), GenericConstants.FLAG_CONCATENE_MINUS, pianoOrganizzativo.getEnte().getDescrizione()));
				
				pianoOrganizzativoDto.setEnte(enteDto);
			}
			
			return pianoOrganizzativoDto;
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
	public Long controlPianoOrganizzativo(String keyPianoOrganizzativo, String codiceProcesso, String username) throws ApplicationException, ServiceException, DaoException {
		try {
			return pianoOrganizzativoDao.controlPianoOrganizzativo(keyPianoOrganizzativo, codiceProcesso, username);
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
	public void changeStatusPianiOrganizzativi(String keyStatoIniziale, String keyStatoFinale, List<String> keysEnte) throws ApplicationException, ServiceException, DaoException {
		try {
			UtenteViewDto utenteViewDto = (UtenteViewDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			Iterator<String> itKeysEnte = keysEnte.iterator();
			while (itKeysEnte.hasNext()) {
				String keyEnte = itKeysEnte.next();
				
				PianoOrganizzativo pianoOrganizzativo = pianoOrganizzativoDao.getLastPianoOrganizzativoByCriteria(keyEnte, keyStatoIniziale);
				pianoOrganizzativoDao.changeStatusPianiOrganizzativi(pianoOrganizzativo.getKey(), keyStatoFinale, utenteViewDto.getUsername());
			}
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
	public void changeStatusPianiOrganizzativi(String keyStatoIniziale, String keyStatoFinale, List<String> keysEnte, String dataApprovazione, String numeroDelibera, String codiceProcessoDelibera) throws ApplicationException, ServiceException, DaoException {
		try {
			UtenteViewDto utenteViewDto = (UtenteViewDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			Iterator<String> itKeysEnte = keysEnte.iterator();
			while (itKeysEnte.hasNext()) {
				String keyEnte = itKeysEnte.next();
				
				PianoOrganizzativo pianoOrganizzativo = pianoOrganizzativoDao.getLastPianoOrganizzativoByCriteria(keyEnte, keyStatoIniziale);
				pianoOrganizzativoDao.changeStatusPianiOrganizzativi(pianoOrganizzativo.getKey(), keyStatoFinale, dataApprovazione, codiceProcessoDelibera, numeroDelibera, utenteViewDto.getUsername());
				
				dipartimentoGestionaleDao.changeDataApprovazione(pianoOrganizzativo.getKey(), dataApprovazione);
				unitaOrganizzativaDao.changeDataApprovazione(pianoOrganizzativo.getKey(), dataApprovazione);
				funzioneDao.changeDataApprovazione(pianoOrganizzativo.getKey(), dataApprovazione);
				dipartimentoFunzionaleDao.changeDataApprovazione(pianoOrganizzativo.getKey(), dataApprovazione);
			}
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
	public Long insert(Integer scelta, Integer periodoDa, Integer periodoA, String keyTempo, String dataInizioValidita, String dataFineValidita, String dataInizioProtocollazione, String dataFineProtocollazione, String isSimplified, List<DocumentoEnteDto> documentoEnti, String codiceProcesso, String username) throws ApplicationException, ServiceException, DaoException {
		try {
			Multimap<String, String> mapDocumentoEnte = ArrayListMultimap.create();
			
			if (CollectionUtils.isNotEmpty(documentoEnti)) {
				documentoEnti.removeIf((DocumentoEnteDto documentoEnteDto) -> Objects.isNull(documentoEnteDto));
				
				Iterator<DocumentoEnteDto> itDocumentoEnti = documentoEnti.iterator();
				while (itDocumentoEnti.hasNext()) {
					DocumentoEnteDto documentoEnteDto = itDocumentoEnti.next();
					
					String keyDocumento = documentoEnteDto.getKeyDocumento();
					List<String> keysEnti = documentoEnteDto.getKeysEnte();

					mapDocumentoEnte.putAll(keyDocumento, keysEnti);
				}
			}
			
			return pianoOrganizzativoDao.insert(scelta, periodoDa, periodoA, keyTempo, dataInizioValidita, dataFineValidita, dataInizioProtocollazione, dataFineProtocollazione, isSimplified, mapDocumentoEnte, codiceProcesso, username);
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
	public void modify(PianoOrganizzativoDto pianoOrganizzativoDto) throws ApplicationException, ServiceException, DaoException {
		try {
			PianoOrganizzativo pianoOrganizzativo = mapper.map(pianoOrganizzativoDto, PianoOrganizzativo.class);
			pianoOrganizzativo.getPianoOrganizzativoDocumenti().clear();
			
			if (CollectionUtils.isNotEmpty(pianoOrganizzativoDto.getPianoOrganizzativoDocumenti())) {
				Iterator<PianoOrganizzativoDocumentoDto> itPianoOrganizzativoDocumentiDto = pianoOrganizzativoDto.getPianoOrganizzativoDocumenti().iterator();
				while (itPianoOrganizzativoDocumentiDto.hasNext()) {
					PianoOrganizzativoDocumentoDto pianoOrganizzativoDocumentoDto = (PianoOrganizzativoDocumentoDto) itPianoOrganizzativoDocumentiDto.next();
					
					if (Objects.nonNull(pianoOrganizzativoDocumentoDto)) {
						PianoOrganizzativoDocumento pianoOrganizzativoDocumentoPresente = pianoOrganizzativoDocumentoDao.getPianoOrganizzativoDocumentoByKey(pianoOrganizzativoDocumentoDto.getKey());
						
						if (Objects.nonNull(pianoOrganizzativoDocumentoPresente)) pianoOrganizzativo.getPianoOrganizzativoDocumenti().add(pianoOrganizzativoDocumentoPresente);
						else if (Objects.nonNull(pianoOrganizzativoDocumentoDto.getDocumento())) {
							Documento documento = documentoDao.getDocumentoByKey(pianoOrganizzativoDocumentoDto.getDocumento().getKey());
							
							PianoOrganizzativoDocumentoPK pianoOrganizzativoDocumentoPK = new PianoOrganizzativoDocumentoPK();
							pianoOrganizzativoDocumentoPK.setKey(UUID.randomUUID().toString());
							pianoOrganizzativoDocumentoPK.setPianoOrganizzativo(pianoOrganizzativo);
							pianoOrganizzativoDocumentoPK.setDocumento(documento);
							
							PianoOrganizzativoDocumento pianoOrganizzativoDocumento = new PianoOrganizzativoDocumento();
							pianoOrganizzativoDocumento.setPianoOrganizzativoDocumentoPK(pianoOrganizzativoDocumentoPK);
							pianoOrganizzativoDocumento.setDataModifica(pianoOrganizzativoDto.getDataModifica());
							pianoOrganizzativoDocumento.setUtenteModifica(pianoOrganizzativoDto.getUtenteModifica());
							
							pianoOrganizzativo.getPianoOrganizzativoDocumenti().add(pianoOrganizzativoDocumento);
						}
					}
				}
			}
			
			pianoOrganizzativoDao.modify(pianoOrganizzativo);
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
	public void delete(PianoOrganizzativoDto pianoOrganizzativoDto) throws ApplicationException, ServiceException, DaoException {
		try {
			PianoOrganizzativo pianoOrganizzativo = pianoOrganizzativoDao.getPianoOrganizzativoByKey(pianoOrganizzativoDto.getKey());

			reportControlloDao.deleteByKeyPianoOrganizzativo(pianoOrganizzativo.getKey());
			dipartimentoFunzionaleDao.deleteByKeyPianoOrganizzativo(pianoOrganizzativo.getKey());
			funzioneDao.deleteByKeyPianoOrganizzativo(pianoOrganizzativo.getKey());
			unitaOrganizzativaDao.deleteByKeyPianoOrganizzativo(pianoOrganizzativo.getKey());
			dipartimentoGestionaleDao.deleteByKeyPianoOrganizzativo(pianoOrganizzativo.getKey());
			pianoOrganizzativoDao.delete(pianoOrganizzativo);
			
			PianoOrganizzativo ultimoPianoOrganizzativo = pianoOrganizzativoDao.getLastPianoOrganizzativoByKeyEnte(pianoOrganizzativo.getEnte().getKey());
			if (Objects.nonNull(ultimoPianoOrganizzativo) && StringUtils.equals(ultimoPianoOrganizzativo.getStato().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_STATO_IN_REVISIONE)) {
				Config configStatoDaApprovare = configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_STATO_DA_APPROVARE);
				pianoOrganizzativoDao.changeStatusPianiOrganizzativi(ultimoPianoOrganizzativo.getKey(), configStatoDaApprovare.getCodiceRiferimento(), pianoOrganizzativoDto.getUtenteModifica());
			} else if (Objects.nonNull(ultimoPianoOrganizzativo) && StringUtils.equals(ultimoPianoOrganizzativo.getStato().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_STATO_MODIFICATO)) {
				pianoOrganizzativoDao.changeStatusPianiOrganizzativi(ultimoPianoOrganizzativo.getKey(), ultimoPianoOrganizzativo.getStatoApprovazione().getKey(), pianoOrganizzativoDto.getUtenteModifica());
			}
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