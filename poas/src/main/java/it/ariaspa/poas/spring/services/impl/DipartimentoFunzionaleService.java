package it.ariaspa.poas.spring.services.impl;

import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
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
import org.springframework.context.MessageSource;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.app.generals.collections.predicates.DipartimentoFunzionaleEnteFoundPredicate;
import it.ariaspa.poas.app.generals.collections.transformers.DipartimentoFunzionaleFunzioneFoundTransformer;
import it.ariaspa.poas.app.generals.collections.transformers.DipartimentoFunzionaleUnitaOrganizzativaFoundTransformer;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.IConfigDao;
import it.ariaspa.poas.model.dao.IDipartimentoFunzionaleDao;
import it.ariaspa.poas.model.dao.IDipartimentoFunzionaleEnteDao;
import it.ariaspa.poas.model.dao.IDipartimentoFunzionaleFunzioneDao;
import it.ariaspa.poas.model.dao.IDipartimentoFunzionaleSourceDao;
import it.ariaspa.poas.model.dao.IDipartimentoFunzionaleUnitaOrganizzativaDao;
import it.ariaspa.poas.model.dao.IDipartimentoGestionaleDao;
import it.ariaspa.poas.model.dao.IFunzioneDao;
import it.ariaspa.poas.model.dao.IPianoOrganizzativoDao;
import it.ariaspa.poas.model.dao.IStaffSourceDao;
import it.ariaspa.poas.model.dao.IUnitaOrganizzativaDao;
import it.ariaspa.poas.model.entities.Azione;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.entities.DipartimentoFunzionale;
import it.ariaspa.poas.model.entities.DipartimentoFunzionaleEnte;
import it.ariaspa.poas.model.entities.DipartimentoFunzionaleFunzione;
import it.ariaspa.poas.model.entities.DipartimentoFunzionaleSource;
import it.ariaspa.poas.model.entities.DipartimentoFunzionaleUnitaOrganizzativa;
import it.ariaspa.poas.model.entities.DipartimentoGestionale;
import it.ariaspa.poas.model.entities.Funzione;
import it.ariaspa.poas.model.entities.PianoOrganizzativo;
import it.ariaspa.poas.model.entities.StaffSource;
import it.ariaspa.poas.model.entities.UnitaOrganizzativa;
import it.ariaspa.poas.spring.dto.DipartimentoFunzionaleDto;
import it.ariaspa.poas.spring.dto.DipartimentoFunzionaleEnteDto;
import it.ariaspa.poas.spring.dto.DipartimentoGestionaleDto;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDto;
import it.ariaspa.poas.spring.dto.StaffSourceDto;
import it.ariaspa.poas.spring.services.IDipartimentoFunzionaleService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class DipartimentoFunzionaleService implements IDipartimentoFunzionaleService {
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
    private IPianoOrganizzativoDao pianoOrganizzativoDao;
	@Autowired
    private IDipartimentoFunzionaleSourceDao dipartimentoFunzionaleSourceDao;
	@Autowired
    private IUnitaOrganizzativaDao unitaOrganizzativaDao;
	@Autowired
    private IStaffSourceDao staffSourceDao;
	@Autowired
    private IDipartimentoGestionaleDao dipartimentoGestionaleDao;
	@Autowired
    private IFunzioneDao funzioneDao;
	@Autowired
    private IDipartimentoFunzionaleDao dipartimentoFunzionaleDao;
	@Autowired
    private IDipartimentoFunzionaleEnteDao dipartimentoFunzionaleEnteDao;
	@Autowired
    private IDipartimentoFunzionaleUnitaOrganizzativaDao dipartimentoFunzionaleUnitaOrganizzativaDao;
	@Autowired
    private IDipartimentoFunzionaleFunzioneDao dipartimentoFunzionaleFunzioneDao;
	
	@Override
	public Long getDipartimentiFunzionaliCountByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException {
		try {
			return dipartimentoFunzionaleDao.getDipartimentiFunzionaliCountByFiltri(codiceFilter, descrizioneFilter, keyDirezioneFilter, keyAzioneFilter, dataModificaDaFilter, dataModificaAFilter, keyCategoria, keyPianoOrganizzativo);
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
	public Collection<DipartimentoFunzionaleDto> getDipartimentiFunzionaliByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, ServiceException, DaoException {
		try {
			List<DipartimentoFunzionaleDto> dipartimentiFunzionaliDto = new LinkedList<>();
			
			Collection<DipartimentoFunzionale> dipartimentiFunzionali = dipartimentoFunzionaleDao.getDipartimentiFunzionaliByFiltri(codiceFilter, descrizioneFilter, keyDirezioneFilter, keyAzioneFilter, dataModificaDaFilter, dataModificaAFilter, keyCategoria, keyPianoOrganizzativo, currentPage);
			if (Objects.nonNull(dipartimentiFunzionali)) {
				Iterator<DipartimentoFunzionale> itDipartimentiFunzionali = dipartimentiFunzionali.iterator();
				while (itDipartimentiFunzionali.hasNext()) {
					DipartimentoFunzionale dipartimentoFunzionale = itDipartimentiFunzionali.next();
					
					String codiceDipartimentoFunzionale = dipartimentoFunzionale.getCodice();
					String descrizioneDipartimentoFunzionale = dipartimentoFunzionale.getDescrizione();
					Integer progressivo = dipartimentoFunzionale.getProgressivo();
					
					DipartimentoFunzionaleDto dipartimentoFunzionaleDto = mapper.map(dipartimentoFunzionale, DipartimentoFunzionaleDto.class);
					dipartimentoFunzionaleDto.setDescrizioneEstesa(StringUtils.join(codiceDipartimentoFunzionale, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoFunzionale));
					dipartimentoFunzionaleDto.setProgressivo(StringUtils.leftPad(Integer.toString(progressivo), 2, Integer.toString(0)));

					if (StringUtils.equals(dipartimentoFunzionale.getCategoria().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_CATEGORIA_DIP_FUNZIONALE_INTERAZIENDALE)) {
						Character flagRiepilogoPianoOrganizzativoProposto = dipartimentoFunzionaleEnteDao.getFlagRiepilogoPianoOrganizzativoProposto(dipartimentoFunzionale.getKey());
						String flagRiepilogoAccettazione = dipartimentoFunzionaleEnteDao.getFlagRiepilogoAccettazioneByNaturalId(dipartimentoFunzionale.getKey(), dipartimentoFunzionale.getPianoOrganizzativo().getEnte().getKey());

						dipartimentoFunzionaleDto.setFlagRiepilogoPianoOrganizzativoProposto(Objects.nonNull(flagRiepilogoPianoOrganizzativoProposto) ? Character.toString(flagRiepilogoPianoOrganizzativoProposto) : GenericConstants.FLAG_N);
						dipartimentoFunzionaleDto.setFlagRiepilogoAccettazione(flagRiepilogoAccettazione);
					
						List<DipartimentoFunzionaleEnteDto> dipartimentoFunzionaleEntiDto = dipartimentoFunzionaleDto.getDipartimentoFunzionaleEnti();
						if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleEntiDto)) {
							Iterator<DipartimentoFunzionaleEnteDto> itDipartimentoFunzionaleEntiDto = dipartimentoFunzionaleEntiDto.iterator();
							while (itDipartimentoFunzionaleEntiDto.hasNext()) {
								DipartimentoFunzionaleEnteDto dipartimentoFunzionaleEnteDto = itDipartimentoFunzionaleEntiDto.next();
								
								EnteDto enteDto = dipartimentoFunzionaleEnteDto.getEnte();
								enteDto.setDescrizioneEstesa(StringUtils.join(enteDto.getCodice(), GenericConstants.FLAG_CONCATENE_MINUS, enteDto.getDescrizione()));
								
								PianoOrganizzativo ultimoPianoOrganizzativo = pianoOrganizzativoDao.getLastPianoOrganizzativoByKeyEnte(enteDto.getKey());
								if (Objects.nonNull(ultimoPianoOrganizzativo)) {
									PianoOrganizzativoDto ultimoPianoOrganizzativoDto = mapper.map(ultimoPianoOrganizzativo, PianoOrganizzativoDto.class);
									enteDto.setUltimoPianoOrganizzativo(ultimoPianoOrganizzativoDto);
								}
							}
						}
					}

					dipartimentiFunzionaliDto.add(dipartimentoFunzionaleDto);
				}
			}
			
			return dipartimentiFunzionaliDto;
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
	public DipartimentoFunzionaleDto getDipartimentoFunzionaleByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			DipartimentoFunzionale dipartimentoFunzionale = dipartimentoFunzionaleDao.getDipartimentoFunzionaleByKey(key);
			
			DipartimentoFunzionaleDto dipartimentoFunzionaleDto = null;
			if (Objects.nonNull(dipartimentoFunzionale)) {
				String codiceDipartimentoFunzionale = dipartimentoFunzionale.getCodice();
				String descrizioneDipartimentoFunzionale = dipartimentoFunzionale.getDescrizione();
				Integer progressivo = dipartimentoFunzionale.getProgressivo();
				
				dipartimentoFunzionaleDto = mapper.map(dipartimentoFunzionale, DipartimentoFunzionaleDto.class);
				dipartimentoFunzionaleDto.setDescrizioneEstesa(StringUtils.join(codiceDipartimentoFunzionale, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoFunzionale));
				dipartimentoFunzionaleDto.setProgressivo(StringUtils.leftPad(Integer.toString(progressivo), 2, Integer.toString(0)));
				
				if (StringUtils.equals(dipartimentoFunzionale.getCategoria().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_CATEGORIA_DIP_FUNZIONALE_INTERAZIENDALE)) {
					Character flagRiepilogoPianoOrganizzativoProposto = dipartimentoFunzionaleEnteDao.getFlagRiepilogoPianoOrganizzativoProposto(dipartimentoFunzionale.getKey());
					dipartimentoFunzionaleDto.setFlagRiepilogoPianoOrganizzativoProposto(Objects.nonNull(flagRiepilogoPianoOrganizzativoProposto) ? Character.toString(flagRiepilogoPianoOrganizzativoProposto) : GenericConstants.FLAG_N);

					List<DipartimentoFunzionaleEnteDto> dipartimentoFunzionaleEntiDto = dipartimentoFunzionaleDto.getDipartimentoFunzionaleEnti();
					if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleEntiDto)) {
						Iterator<DipartimentoFunzionaleEnteDto> itDipartimentoFunzionaleEntiDto = dipartimentoFunzionaleEntiDto.iterator();
						while (itDipartimentoFunzionaleEntiDto.hasNext()) {
							DipartimentoFunzionaleEnteDto dipartimentoFunzionaleEnteDto = itDipartimentoFunzionaleEntiDto.next();
							
							EnteDto enteDto = dipartimentoFunzionaleEnteDto.getEnte();
							enteDto.setDescrizioneEstesa(StringUtils.join(enteDto.getCodice(), GenericConstants.FLAG_CONCATENE_MINUS, enteDto.getDescrizione()));
							
							PianoOrganizzativo ultimoPianoOrganizzativo = pianoOrganizzativoDao.getLastPianoOrganizzativoByKeyEnte(enteDto.getKey());
							if (Objects.nonNull(ultimoPianoOrganizzativo)) {
								PianoOrganizzativoDto ultimoPianoOrganizzativoDto = mapper.map(ultimoPianoOrganizzativo, PianoOrganizzativoDto.class);
								enteDto.setUltimoPianoOrganizzativo(ultimoPianoOrganizzativoDto);
							}
						}
					}				
				}
				
				Set<DipartimentoFunzionaleUnitaOrganizzativa> dipartimentoFunzionaleUnitaOrganizzative = dipartimentoFunzionale.getDipartimentoFunzionaleUnitaOrganizzative();
				if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleUnitaOrganizzative)) {
					Iterator<DipartimentoFunzionaleUnitaOrganizzativa> itDipartimentoFunzionaleUnitaOrganizzative = dipartimentoFunzionaleUnitaOrganizzative.iterator();
					while (itDipartimentoFunzionaleUnitaOrganizzative.hasNext()) {
						DipartimentoFunzionaleUnitaOrganizzativa dipartimentoFunzionaleUnitaOrganizzativa = itDipartimentoFunzionaleUnitaOrganizzative.next();
						
						UnitaOrganizzativa unitaOrganizzativa = dipartimentoFunzionaleUnitaOrganizzativa.getUnitaOrganizzativa();
						String keyPianoOrganizzativo = unitaOrganizzativa.getPianoOrganizzativo().getKey();
						String codiceDipartimentoGestionale = unitaOrganizzativa.getCodiceDipartimentoGestionale();
						String codiceCategoriaStruttura = unitaOrganizzativa.getCategoria().getCodice();
						String codiceCategoriaStrutturaTrascodificato = unitaOrganizzativa.getCategoria().getConfig().getCodice();
						String codiceTipologiaEnte = unitaOrganizzativa.getPianoOrganizzativo().getEnte().getTipologiaEnte().getCodice();
						Timestamp dataInserimento = unitaOrganizzativa.getDataInserimento();
						
						if (StringUtils.isNotEmpty(codiceCategoriaStrutturaTrascodificato) && StringUtils.equals(codiceCategoriaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_STRUTTURA_DIPARTIMENTALE)) {
							DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByNaturalId(keyPianoOrganizzativo, codiceDipartimentoGestionale);
							String descrizioneDipartimentoGestionale = dipartimentoGestionale.getDescrizione();
							
							DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(dipartimentoGestionale, DipartimentoGestionaleDto.class);
							dipartimentoGestionaleDto.setDescrizioneEstesa(StringUtils.join(codiceDipartimentoGestionale, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoGestionale));
							
							CollectionUtils.collect(dipartimentoFunzionaleDto.getDipartimentoFunzionaleUnitaOrganizzative(), new DipartimentoFunzionaleUnitaOrganizzativaFoundTransformer(unitaOrganizzativa.getKey(), dipartimentoGestionaleDto));
						} else if (StringUtils.isNotEmpty(codiceCategoriaStrutturaTrascodificato) && StringUtils.equals(codiceCategoriaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_STRUTTURA_DIREZIONALE)) {
							StaffSource staffSource = staffSourceDao.getStaff(codiceDipartimentoGestionale, codiceTipologiaEnte, codiceCategoriaStruttura, dataInserimento);
							String descrizioneStaff = staffSource.getDescrizione();
							
							DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(staffSource, DipartimentoGestionaleDto.class);
							dipartimentoGestionaleDto.setDescrizioneEstesa(StringUtils.join(codiceDipartimentoGestionale, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneStaff));
	
							CollectionUtils.collect(dipartimentoFunzionaleDto.getDipartimentoFunzionaleUnitaOrganizzative(), new DipartimentoFunzionaleUnitaOrganizzativaFoundTransformer(unitaOrganizzativa.getKey(), dipartimentoGestionaleDto));
						}
					}
				}
	
				Set<DipartimentoFunzionaleFunzione> dipartimentoFunzionaleFunzioni = dipartimentoFunzionale.getDipartimentoFunzionaleFunzioni();
				if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleFunzioni)) {
					Iterator<DipartimentoFunzionaleFunzione> itDipartimentoFunzionaleFunzioni = dipartimentoFunzionaleFunzioni.iterator();
					while (itDipartimentoFunzionaleFunzioni.hasNext()) {
						DipartimentoFunzionaleFunzione dipartimentoFunzionaleFunzione = itDipartimentoFunzionaleFunzioni.next();
						
						Funzione funzione = dipartimentoFunzionaleFunzione.getFunzione();
						String keyPianoOrganizzativo = funzione.getPianoOrganizzativo().getKey();
						String codiceStaffSource = funzione.getCodiceStaffSource();
						String codiceCategoriaFunzione = funzione.getCategoria().getCodice();
						String codiceCategoriaFunzioneTrascodificato = funzione.getCategoria().getConfig().getCodice();
						String codiceTipologiaEnte = funzione.getPianoOrganizzativo().getEnte().getTipologiaEnte().getCodice();
						Timestamp dataInserimento = funzione.getDataInserimento();
						
						if (StringUtils.equals(codiceCategoriaFunzioneTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_FUNZIONI_DIPARTIMENTALE)) {
							DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByNaturalId(keyPianoOrganizzativo, codiceStaffSource);
							if (Objects.nonNull(dipartimentoGestionale)) {
								String descrizioneDipartimentoGestionale = dipartimentoGestionale.getDescrizione();
								
								StaffSourceDto staffSourceDto = new StaffSourceDto();
								staffSourceDto.setCodice(codiceStaffSource);
								staffSourceDto.setDescrizione(descrizioneDipartimentoGestionale);
								staffSourceDto.setDescrizioneEstesa(StringUtils.join(codiceStaffSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoGestionale));
	
								CollectionUtils.collect(dipartimentoFunzionaleDto.getDipartimentoFunzionaleFunzioni(), new DipartimentoFunzionaleFunzioneFoundTransformer(funzione.getKey(), staffSourceDto));
							}
						} else if (StringUtils.equals(codiceCategoriaFunzioneTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_FUNZIONI_DIREZIONALE)) {
							StaffSource staffSource = staffSourceDao.getStaff(codiceStaffSource, codiceTipologiaEnte, codiceCategoriaFunzione, dataInserimento);
							if (Objects.nonNull(staffSource)) {
								String descrizioneStaffSource = staffSource.getDescrizione();
								
								StaffSourceDto staffSourceDto = new StaffSourceDto();
								staffSourceDto.setCodice(codiceStaffSource);
								staffSourceDto.setDescrizione(descrizioneStaffSource);
								staffSourceDto.setDescrizioneEstesa(StringUtils.join(codiceStaffSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneStaffSource));
	
								CollectionUtils.collect(dipartimentoFunzionaleDto.getDipartimentoFunzionaleFunzioni(), new DipartimentoFunzionaleFunzioneFoundTransformer(funzione.getKey(), staffSourceDto));
							}
						}
					}
				}
			}
			
			return dipartimentoFunzionaleDto;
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
	public DipartimentoFunzionaleDto getDipartimentoFunzionalePreviousByNaturalId(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, ServiceException, DaoException {
		try {
			DipartimentoFunzionale dipartimentoFunzionalePrevious = dipartimentoFunzionaleDao.getDipartimentoFunzionalePreviousByNaturalId(keyPianoOrganizzativo, codiceDipartimento);
			
			DipartimentoFunzionaleDto dipartimentoFunzionalePreviousDto = null;
			if (Objects.nonNull(dipartimentoFunzionalePrevious)) {
				String codiceDipartimentoFunzionale = dipartimentoFunzionalePrevious.getCodice();
				String descrizioneDipartimentoFunzionale = dipartimentoFunzionalePrevious.getDescrizione();
				Integer progressivo = dipartimentoFunzionalePrevious.getProgressivo();

				dipartimentoFunzionalePreviousDto = mapper.map(dipartimentoFunzionalePrevious, DipartimentoFunzionaleDto.class);
				dipartimentoFunzionalePreviousDto.setDescrizioneEstesa(StringUtils.join(codiceDipartimentoFunzionale, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoFunzionale));
				dipartimentoFunzionalePreviousDto.setProgressivo(StringUtils.leftPad(Integer.toString(progressivo), 2, Integer.toString(0)));
				
				List<DipartimentoFunzionaleEnteDto> dipartimentoFunzionaleEntiDto = dipartimentoFunzionalePreviousDto.getDipartimentoFunzionaleEnti();
				if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleEntiDto)) {
					Iterator<DipartimentoFunzionaleEnteDto> itDipartimentoFunzionaleEntiDto = dipartimentoFunzionaleEntiDto.iterator();
					while (itDipartimentoFunzionaleEntiDto.hasNext()) {
						DipartimentoFunzionaleEnteDto dipartimentoFunzionaleEnteDto = itDipartimentoFunzionaleEntiDto.next();
						
						EnteDto enteDto = dipartimentoFunzionaleEnteDto.getEnte();
						enteDto.setDescrizioneEstesa(StringUtils.join(enteDto.getCodice(), GenericConstants.FLAG_CONCATENE_MINUS, enteDto.getDescrizione()));
						
						PianoOrganizzativo ultimoPianoOrganizzativo = pianoOrganizzativoDao.getLastPianoOrganizzativoByKeyEnte(enteDto.getKey());
						if (Objects.nonNull(ultimoPianoOrganizzativo)) {
							PianoOrganizzativoDto ultimoPianoOrganizzativoDto = mapper.map(ultimoPianoOrganizzativo, PianoOrganizzativoDto.class);
							enteDto.setUltimoPianoOrganizzativo(ultimoPianoOrganizzativoDto);
						}
					}
				}
				
				Set<DipartimentoFunzionaleUnitaOrganizzativa> dipartimentoFunzionaleUnitaOrganizzative = dipartimentoFunzionalePrevious.getDipartimentoFunzionaleUnitaOrganizzative();
				if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleUnitaOrganizzative)) {
					Iterator<DipartimentoFunzionaleUnitaOrganizzativa> itDipartimentoFunzionaleUnitaOrganizzative = dipartimentoFunzionaleUnitaOrganizzative.iterator();
					while (itDipartimentoFunzionaleUnitaOrganizzative.hasNext()) {
						DipartimentoFunzionaleUnitaOrganizzativa dipartimentoFunzionaleUnitaOrganizzativa = itDipartimentoFunzionaleUnitaOrganizzative.next();
						
						UnitaOrganizzativa unitaOrganizzativa = dipartimentoFunzionaleUnitaOrganizzativa.getUnitaOrganizzativa();
						String codiceDipartimentoGestionale = unitaOrganizzativa.getCodiceDipartimentoGestionale();
						String codiceCategoriaStruttura = unitaOrganizzativa.getCategoria().getCodice();
						String codiceCategoriaStrutturaTrascodificato = unitaOrganizzativa.getCategoria().getConfig().getCodice();
						String codiceTipologiaEnte = unitaOrganizzativa.getPianoOrganizzativo().getEnte().getTipologiaEnte().getCodice();
						Timestamp dataInserimento = unitaOrganizzativa.getDataInserimento();
						
						if (StringUtils.isNotEmpty(codiceCategoriaStrutturaTrascodificato) && StringUtils.equals(codiceCategoriaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_STRUTTURA_DIPARTIMENTALE)) {
							DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByNaturalId(keyPianoOrganizzativo, codiceDipartimentoGestionale);
							String descrizioneDipartimentoGestionale = dipartimentoGestionale.getDescrizione();
							
							DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(dipartimentoGestionale, DipartimentoGestionaleDto.class);
							dipartimentoGestionaleDto.setDescrizioneEstesa(StringUtils.join(codiceDipartimentoGestionale, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoGestionale));
							
							CollectionUtils.collect(dipartimentoFunzionalePreviousDto.getDipartimentoFunzionaleUnitaOrganizzative(), new DipartimentoFunzionaleUnitaOrganizzativaFoundTransformer(unitaOrganizzativa.getKey(), dipartimentoGestionaleDto));
						} else if (StringUtils.isNotEmpty(codiceCategoriaStrutturaTrascodificato) && StringUtils.equals(codiceCategoriaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_STRUTTURA_DIREZIONALE)) {
							StaffSource staffSource = staffSourceDao.getStaff(codiceDipartimentoGestionale, codiceTipologiaEnte, codiceCategoriaStruttura, dataInserimento);
							String descrizioneStaff = staffSource.getDescrizione();
							
							DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(staffSource, DipartimentoGestionaleDto.class);
							dipartimentoGestionaleDto.setDescrizioneEstesa(StringUtils.join(codiceDipartimentoGestionale, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneStaff));

							CollectionUtils.collect(dipartimentoFunzionalePreviousDto.getDipartimentoFunzionaleUnitaOrganizzative(), new DipartimentoFunzionaleUnitaOrganizzativaFoundTransformer(unitaOrganizzativa.getKey(), dipartimentoGestionaleDto));
						}
					}
				}

				Set<DipartimentoFunzionaleFunzione> dipartimentoFunzionaleFunzioni = dipartimentoFunzionalePrevious.getDipartimentoFunzionaleFunzioni();
				if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleFunzioni)) {
					Iterator<DipartimentoFunzionaleFunzione> itDipartimentoFunzionaleFunzioni = dipartimentoFunzionaleFunzioni.iterator();
					while (itDipartimentoFunzionaleFunzioni.hasNext()) {
						DipartimentoFunzionaleFunzione dipartimentoFunzionaleFunzione = itDipartimentoFunzionaleFunzioni.next();
						
						Funzione funzione = dipartimentoFunzionaleFunzione.getFunzione();
						String codiceStaffSource = funzione.getCodiceStaffSource();
						String codiceCategoriaFunzione = funzione.getCategoria().getCodice();
						String codiceCategoriaFunzioneTrascodificato = funzione.getCategoria().getConfig().getCodice();
						String codiceTipologiaEnte = funzione.getPianoOrganizzativo().getEnte().getTipologiaEnte().getCodice();
						Timestamp dataInserimento = funzione.getDataInserimento();
						
						if (StringUtils.equals(codiceCategoriaFunzioneTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_FUNZIONI_DIPARTIMENTALE)) {
							DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByNaturalId(keyPianoOrganizzativo, codiceStaffSource);
							if (Objects.nonNull(dipartimentoGestionale)) {
								String descrizioneDipartimentoGestionale = dipartimentoGestionale.getDescrizione();
								
								StaffSourceDto staffSourceDto = new StaffSourceDto();
								staffSourceDto.setCodice(codiceStaffSource);
								staffSourceDto.setDescrizione(descrizioneDipartimentoGestionale);
								staffSourceDto.setDescrizioneEstesa(StringUtils.join(codiceStaffSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoGestionale));

								CollectionUtils.collect(dipartimentoFunzionalePreviousDto.getDipartimentoFunzionaleFunzioni(), new DipartimentoFunzionaleFunzioneFoundTransformer(funzione.getKey(), staffSourceDto));
							}
						} else if (StringUtils.equals(codiceCategoriaFunzioneTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_FUNZIONI_DIREZIONALE)) {
							StaffSource staffSource = staffSourceDao.getStaff(codiceStaffSource, codiceTipologiaEnte, codiceCategoriaFunzione, dataInserimento);
							if (Objects.nonNull(staffSource)) {
								String descrizioneStaffSource = staffSource.getDescrizione();
								
								StaffSourceDto staffSourceDto = new StaffSourceDto();
								staffSourceDto.setCodice(codiceStaffSource);
								staffSourceDto.setDescrizione(descrizioneStaffSource);
								staffSourceDto.setDescrizioneEstesa(StringUtils.join(codiceStaffSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneStaffSource));

								CollectionUtils.collect(dipartimentoFunzionalePreviousDto.getDipartimentoFunzionaleFunzioni(), new DipartimentoFunzionaleFunzioneFoundTransformer(funzione.getKey(), staffSourceDto));
							}
						}
					}
				}
			}
			
			return dipartimentoFunzionalePreviousDto;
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
	public String generateProgressivo(String keyPianoOrganizzativo, String codiceDipartimento, String keyCategoria) throws ApplicationException, ServiceException, DaoException {
		try {
			return dipartimentoFunzionaleDao.generateProgressivo(keyPianoOrganizzativo, codiceDipartimento, keyCategoria);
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
	public void undo(DipartimentoFunzionaleDto dipartimentoFunzionaleDto) throws ApplicationException, ServiceException, DaoException {
		try {
			DipartimentoFunzionale dipartimentoFunzionale = dipartimentoFunzionaleDao.getDipartimentoFunzionaleByKey(dipartimentoFunzionaleDto.getKey());
			
			DipartimentoFunzionale dipartimentoFunzionalePrevious = dipartimentoFunzionaleDao.getDipartimentoFunzionalePreviousByNaturalId(dipartimentoFunzionale.getPianoOrganizzativo().getKey(), dipartimentoFunzionale.getCodice());
			if (Objects.isNull(dipartimentoFunzionalePrevious)) throw new ApplicationException(messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_ERROR_OCCURRENCE_VERSION_PREVIOUS, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DIPARTIMENTO_FUNZIONALE_SELEZIONATO)}, null));

			DipartimentoFunzionale dipartimentoFunzionaleUndo = mapper.map(dipartimentoFunzionalePrevious, DipartimentoFunzionale.class);
			dipartimentoFunzionaleUndo.setKey(dipartimentoFunzionale.getKey());
			dipartimentoFunzionaleUndo.setPianoOrganizzativo(dipartimentoFunzionale.getPianoOrganizzativo());
			
			Collection<DipartimentoFunzionaleEnte> dipartimentoFunzionaleEntiPrevious = dipartimentoFunzionalePrevious.getDipartimentoFunzionaleEnti();
			if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleEntiPrevious)) {
				Set<DipartimentoFunzionaleEnte> dipartimentoFunzionaleEntiUndo = new LinkedHashSet<>();
				
				Iterator<DipartimentoFunzionaleEnte> itDipartimentoFunzionaleEntiPrevious = dipartimentoFunzionaleEntiPrevious.iterator();
				while (itDipartimentoFunzionaleEntiPrevious.hasNext()) {
					DipartimentoFunzionaleEnte dipartimentoFunzionaleEntePrevious = itDipartimentoFunzionaleEntiPrevious.next();
					DipartimentoFunzionaleEnte dipartimentoFunzionaleEnte = dipartimentoFunzionaleEnteDao.getDipartimentoFunzionaleEnteByNaturalId(dipartimentoFunzionale.getKey(), dipartimentoFunzionaleEntePrevious.getEnte().getKey());
					
					if (StringUtils.equals(dipartimentoFunzionaleEntePrevious.getFlagCapofila(), GenericConstants.FLAG_N)) {
						PianoOrganizzativo pianoOrganizzativo_EnteAssociatoUndo = pianoOrganizzativoDao.getLastPianoOrganizzativoByKeyEnte(dipartimentoFunzionaleEntePrevious.getEnte().getKey());
						DipartimentoFunzionale dipartimentoFunzionale_EnteAssociatoUndo = dipartimentoFunzionaleDao.getDipartimentoFunzionaleByNaturalId(pianoOrganizzativo_EnteAssociatoUndo.getKey(), dipartimentoFunzionale.getCodice());
						
						if (Objects.isNull(dipartimentoFunzionale_EnteAssociatoUndo)) {
							dipartimentoFunzionale_EnteAssociatoUndo = new DipartimentoFunzionale();
							dipartimentoFunzionale_EnteAssociatoUndo.setKey(UUID.randomUUID().toString());
							dipartimentoFunzionale_EnteAssociatoUndo.setPianoOrganizzativo(pianoOrganizzativo_EnteAssociatoUndo);
							dipartimentoFunzionale_EnteAssociatoUndo.setDipartimentoFunzionaleSource(dipartimentoFunzionalePrevious.getDipartimentoFunzionaleSource());
							dipartimentoFunzionale_EnteAssociatoUndo.setCodice(dipartimentoFunzionalePrevious.getCodice());
							dipartimentoFunzionale_EnteAssociatoUndo.setProgressivo(dipartimentoFunzionalePrevious.getProgressivo());
							dipartimentoFunzionale_EnteAssociatoUndo.setCategoria(dipartimentoFunzionalePrevious.getCategoria());
						}
						
						dipartimentoFunzionale_EnteAssociatoUndo.setDescrizione(dipartimentoFunzionalePrevious.getDescrizione());
						dipartimentoFunzionale_EnteAssociatoUndo.setDirezione(dipartimentoFunzionalePrevious.getDirezione());
						
						DipartimentoFunzionale dipartimentoFunzionalePrevious_EnteAssociatoUndo = dipartimentoFunzionaleDao.getDipartimentoFunzionalePreviousByNaturalId(pianoOrganizzativo_EnteAssociatoUndo.getKey(), dipartimentoFunzionale.getCodice());
						if (Objects.nonNull(dipartimentoFunzionalePrevious_EnteAssociatoUndo) && Arrays.asList(new String[] {ConfigConstants.CONFIG_CODICE_STATO_APPROVATO, ConfigConstants.CONFIG_CODICE_STATO_APPROVATO_CON_PRESCRIZIONE, ConfigConstants.CONFIG_CODICE_STATO_MODIFICATO}).contains(dipartimentoFunzionalePrevious_EnteAssociatoUndo.getPianoOrganizzativo().getStato().getConfig().getCodice())) {
							Config configAzioneDaMantenere = configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_AZIONE_MANTENERE);
							
							Azione azioneDaMantenere = new Azione(); 
							azioneDaMantenere.setKey(configAzioneDaMantenere.getCodiceRiferimento());
							azioneDaMantenere.setConfig(configAzioneDaMantenere);
							
							dipartimentoFunzionale_EnteAssociatoUndo.setAzione(azioneDaMantenere);
							dipartimentoFunzionale_EnteAssociatoUndo.setNota(dipartimentoFunzionalePrevious_EnteAssociatoUndo.getNota());
							dipartimentoFunzionale_EnteAssociatoUndo.setCompetenza(dipartimentoFunzionalePrevious_EnteAssociatoUndo.getCompetenza());
						} else if (Objects.nonNull(dipartimentoFunzionalePrevious_EnteAssociatoUndo) && !Arrays.asList(new String[] {ConfigConstants.CONFIG_CODICE_STATO_APPROVATO, ConfigConstants.CONFIG_CODICE_STATO_APPROVATO_CON_PRESCRIZIONE, ConfigConstants.CONFIG_CODICE_STATO_MODIFICATO}).contains(dipartimentoFunzionalePrevious_EnteAssociatoUndo.getPianoOrganizzativo().getStato().getConfig().getCodice())) {
							dipartimentoFunzionale_EnteAssociatoUndo.setAzione(dipartimentoFunzionalePrevious_EnteAssociatoUndo.getAzione());
							dipartimentoFunzionale_EnteAssociatoUndo.setNota(dipartimentoFunzionalePrevious_EnteAssociatoUndo.getNota());
							dipartimentoFunzionale_EnteAssociatoUndo.setCompetenza(dipartimentoFunzionalePrevious_EnteAssociatoUndo.getCompetenza());
						} else {
							Config configAzioneDaAttivare = configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE);
							
							Azione azioneDaAttivare = new Azione(); 
							azioneDaAttivare.setKey(configAzioneDaAttivare.getCodiceRiferimento());
							azioneDaAttivare.setConfig(configAzioneDaAttivare);
							
							dipartimentoFunzionale_EnteAssociatoUndo.setAzione(azioneDaAttivare);
						}
						
						dipartimentoFunzionale_EnteAssociatoUndo.setDataAttuazione(dipartimentoFunzionalePrevious.getDataAttuazione());
						dipartimentoFunzionale_EnteAssociatoUndo.setFlagApprovazioneDataAttuazione(dipartimentoFunzionalePrevious.getFlagApprovazioneDataAttuazione());
						dipartimentoFunzionale_EnteAssociatoUndo.setDataTermine(dipartimentoFunzionalePrevious.getDataTermine());
						dipartimentoFunzionale_EnteAssociatoUndo.setFlagApprovazioneDataTermine(dipartimentoFunzionalePrevious.getFlagApprovazioneDataTermine());
						dipartimentoFunzionale_EnteAssociatoUndo.setDataModifica(dipartimentoFunzionalePrevious.getDataModifica());
						dipartimentoFunzionale_EnteAssociatoUndo.setUtenteModifica(dipartimentoFunzionalePrevious.getUtenteModifica());
						dipartimentoFunzionale_EnteAssociatoUndo.setDataInserimento(dipartimentoFunzionalePrevious.getDataInserimento());
						dipartimentoFunzionale_EnteAssociatoUndo.setUtenteInserimento(dipartimentoFunzionalePrevious.getUtenteInserimento());
						
						dipartimentoFunzionaleDao.modify(dipartimentoFunzionale_EnteAssociatoUndo);
					}
					
					DipartimentoFunzionaleEnte dipartimentoFunzionaleEnteUndo = new DipartimentoFunzionaleEnte();
					if (Objects.isNull(dipartimentoFunzionaleEnte)) dipartimentoFunzionaleEnteUndo.setKey(UUID.randomUUID().toString());
					else dipartimentoFunzionaleEnteUndo.setKey(dipartimentoFunzionaleEnte.getKey());
					dipartimentoFunzionaleEnteUndo.setDipartimentoFunzionale(dipartimentoFunzionaleUndo);
					dipartimentoFunzionaleEnteUndo.setEnte(dipartimentoFunzionaleEntePrevious.getEnte());
					dipartimentoFunzionaleEnteUndo.setFlagCapofila(dipartimentoFunzionaleEntePrevious.getFlagCapofila());
					dipartimentoFunzionaleEnteUndo.setFlagAccettazione(dipartimentoFunzionaleEntePrevious.getFlagAccettazione());
					dipartimentoFunzionaleEnteUndo.setOrdine(dipartimentoFunzionaleEntePrevious.getOrdine());
					dipartimentoFunzionaleEnteUndo.setDataModifica(dipartimentoFunzionale.getDataModifica());
					dipartimentoFunzionaleEnteUndo.setUtenteModifica(dipartimentoFunzionale.getUtenteModifica());
					dipartimentoFunzionaleEnteUndo.setDataInserimento(dipartimentoFunzionale.getDataInserimento());
					dipartimentoFunzionaleEnteUndo.setUtenteInserimento(dipartimentoFunzionale.getUtenteInserimento());
					
					dipartimentoFunzionaleEntiUndo.add(dipartimentoFunzionaleEnteUndo);						
				}
				
				dipartimentoFunzionaleUndo.setDipartimentoFunzionaleEnti(dipartimentoFunzionaleEntiUndo);
			}
			
			if (Arrays.asList(new String[] {ConfigConstants.CONFIG_CODICE_STATO_APPROVATO, ConfigConstants.CONFIG_CODICE_STATO_APPROVATO_CON_PRESCRIZIONE, ConfigConstants.CONFIG_CODICE_STATO_MODIFICATO}).contains(dipartimentoFunzionalePrevious.getPianoOrganizzativo().getStato().getConfig().getCodice()) && (dipartimentoFunzionalePrevious.getDataAttuazione().equals(dipartimentoFunzionalePrevious.getPianoOrganizzativo().getDataInizioValidita()) || dipartimentoFunzionalePrevious.getDataAttuazione().after(dipartimentoFunzionalePrevious.getPianoOrganizzativo().getDataInizioValidita())) && (dipartimentoFunzionalePrevious.getDataAttuazione().equals(dipartimentoFunzionalePrevious.getPianoOrganizzativo().getDataFineValidita()) || dipartimentoFunzionalePrevious.getDataAttuazione().before(dipartimentoFunzionalePrevious.getPianoOrganizzativo().getDataFineValidita()))) {
				Config configAzioneDaMantenere = configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_AZIONE_MANTENERE);
				
				Azione azioneDaMantenere = new Azione(); 
				azioneDaMantenere.setKey(configAzioneDaMantenere.getCodiceRiferimento());
				azioneDaMantenere.setConfig(configAzioneDaMantenere);
				
				dipartimentoFunzionaleUndo.setAzione(azioneDaMantenere);
			}
			
			Collection<DipartimentoFunzionaleUnitaOrganizzativa> dipartimentoFunzionaleUnitaOrganizzativePrevious = dipartimentoFunzionalePrevious.getDipartimentoFunzionaleUnitaOrganizzative();
			if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleUnitaOrganizzativePrevious)) {
				Set<DipartimentoFunzionaleUnitaOrganizzativa> dipartimentoFunzionaleUnitaOrganizzativeUndo = new LinkedHashSet<>();
				
				Iterator<DipartimentoFunzionaleUnitaOrganizzativa> itDipartimentoFunzionaleUnitaOrganizzativePrevious = dipartimentoFunzionaleUnitaOrganizzativePrevious.iterator();
				while (itDipartimentoFunzionaleUnitaOrganizzativePrevious.hasNext()) {
					DipartimentoFunzionaleUnitaOrganizzativa dipartimentoFunzionaleUnitaOrganizzativaPrevious = itDipartimentoFunzionaleUnitaOrganizzativePrevious.next();
					String codiceUnitaOrganizzativaPrevious = dipartimentoFunzionaleUnitaOrganizzativaPrevious.getUnitaOrganizzativa().getCodice();
					String codicePresidioSourcePrevious = dipartimentoFunzionaleUnitaOrganizzativaPrevious.getUnitaOrganizzativa().getPresidioSource().getCodice();
					String competenzaPrevious = dipartimentoFunzionaleUnitaOrganizzativaPrevious.getCompetenza();
					
					UnitaOrganizzativa unitaOrganizzativaUndo = unitaOrganizzativaDao.getUnitaOrganizzativaByNaturalId(dipartimentoFunzionale.getPianoOrganizzativo().getKey(), codiceUnitaOrganizzativaPrevious, codicePresidioSourcePrevious);
					if (Objects.nonNull(unitaOrganizzativaUndo)) {
						DipartimentoFunzionaleUnitaOrganizzativa dipartimentoFunzionaleUnitaOrganizzativa = dipartimentoFunzionaleUnitaOrganizzativaDao.getDipartimentoFunzionaleUnitaOrganizzativaByNaturalId(dipartimentoFunzionale.getKey(), unitaOrganizzativaUndo.getKey());
						
						DipartimentoFunzionaleUnitaOrganizzativa dipartimentoFunzionaleUnitaOrganizzativaUndo = new DipartimentoFunzionaleUnitaOrganizzativa();
						if (Objects.isNull(dipartimentoFunzionaleUnitaOrganizzativa)) dipartimentoFunzionaleUnitaOrganizzativaUndo.setKey(UUID.randomUUID().toString());
						else dipartimentoFunzionaleUnitaOrganizzativaUndo.setKey(dipartimentoFunzionaleUnitaOrganizzativa.getKey());
						dipartimentoFunzionaleUnitaOrganizzativaUndo.setDipartimentoFunzionale(dipartimentoFunzionaleUndo);
						dipartimentoFunzionaleUnitaOrganizzativaUndo.setUnitaOrganizzativa(unitaOrganizzativaUndo);
						dipartimentoFunzionaleUnitaOrganizzativaUndo.setCompetenza(competenzaPrevious);
						dipartimentoFunzionaleUnitaOrganizzativaUndo.setDataModifica(dipartimentoFunzionale.getDataModifica());
						dipartimentoFunzionaleUnitaOrganizzativaUndo.setUtenteModifica(dipartimentoFunzionale.getUtenteModifica());
						dipartimentoFunzionaleUnitaOrganizzativaUndo.setDataInserimento(dipartimentoFunzionale.getDataInserimento());
						dipartimentoFunzionaleUnitaOrganizzativaUndo.setUtenteInserimento(dipartimentoFunzionale.getUtenteInserimento());
						
						dipartimentoFunzionaleUnitaOrganizzativeUndo.add(dipartimentoFunzionaleUnitaOrganizzativaUndo);						
					}
				}
				
				dipartimentoFunzionaleUndo.setDipartimentoFunzionaleUnitaOrganizzative(dipartimentoFunzionaleUnitaOrganizzativeUndo);
			}
			
			Collection<DipartimentoFunzionaleFunzione> dipartimentoFunzionaleFunzioniPrevious = dipartimentoFunzionalePrevious.getDipartimentoFunzionaleFunzioni();
			if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleFunzioniPrevious)) {
				Set<DipartimentoFunzionaleFunzione> dipartimentoFunzionaleFunzioniUndo = new LinkedHashSet<>();
				
				Iterator<DipartimentoFunzionaleFunzione> itDipartimentoFunzionaleFunzioniPrevious = dipartimentoFunzionaleFunzioniPrevious.iterator();
				while (itDipartimentoFunzionaleFunzioniPrevious.hasNext()) {
					DipartimentoFunzionaleFunzione dipartimentoFunzionaleFunzionePrevious = itDipartimentoFunzionaleFunzioniPrevious.next();
					String codiceFunzionePrevious = dipartimentoFunzionaleFunzionePrevious.getFunzione().getCodice();
					
					Funzione funzioneUndo = funzioneDao.getFunzionePreviousByNaturalId(dipartimentoFunzionale.getPianoOrganizzativo().getKey(), codiceFunzionePrevious);
					if (Objects.nonNull(funzioneUndo)) {
						DipartimentoFunzionaleFunzione dipartimentoFunzionaleFunzione = dipartimentoFunzionaleFunzioneDao.getDipartimentoFunzionaleFunzioneByNaturalId(dipartimentoFunzionale.getKey(), funzioneUndo.getKey());
						
						DipartimentoFunzionaleFunzione dipartimentoFunzionaleFunzioneUndo = new DipartimentoFunzionaleFunzione();
						if (Objects.isNull(dipartimentoFunzionaleFunzione)) dipartimentoFunzionaleFunzioneUndo.setKey(UUID.randomUUID().toString());
						else dipartimentoFunzionaleFunzioneUndo.setKey(dipartimentoFunzionaleFunzione.getKey());
						dipartimentoFunzionaleFunzioneUndo.setDipartimentoFunzionale(dipartimentoFunzionaleUndo);
						dipartimentoFunzionaleFunzioneUndo.setFunzione(funzioneUndo);
						dipartimentoFunzionaleFunzioneUndo.setDataModifica(dipartimentoFunzionale.getDataModifica());
						dipartimentoFunzionaleFunzioneUndo.setUtenteModifica(dipartimentoFunzionale.getUtenteModifica());
						dipartimentoFunzionaleFunzioneUndo.setDataInserimento(dipartimentoFunzionale.getDataInserimento());
						dipartimentoFunzionaleFunzioneUndo.setUtenteInserimento(dipartimentoFunzionale.getUtenteInserimento());
				
						dipartimentoFunzionaleFunzioniUndo.add(dipartimentoFunzionaleFunzioneUndo);
					}
				}
				
				dipartimentoFunzionaleUndo.setDipartimentoFunzionaleFunzioni(dipartimentoFunzionaleFunzioniUndo);
			}
			
			dipartimentoFunzionaleDao.modify(dipartimentoFunzionaleUndo);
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
	public void insert(DipartimentoFunzionaleDto dipartimentoFunzionaleDto) throws ApplicationException, ServiceException, DaoException {
		try {
			DipartimentoFunzionale dipartimentoFunzionale = mapper.map(dipartimentoFunzionaleDto, DipartimentoFunzionale.class);
			
			DipartimentoFunzionaleSource dipartimentoFunzionaleSource = dipartimentoFunzionaleSourceDao.getDipartimentoByNaturalId(dipartimentoFunzionaleDto.getDipartimentoFunzionaleSource().getCodice(), dipartimentoFunzionaleDto.getCategoria().getCodice(), new Timestamp(System.currentTimeMillis()));
			dipartimentoFunzionale.setDipartimentoFunzionaleSource(dipartimentoFunzionaleSource);
			
			Collection<DipartimentoFunzionaleEnte> dipartimentoFunzionaleEnti = dipartimentoFunzionale.getDipartimentoFunzionaleEnti();
			if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleEnti)) {
				Iterator<DipartimentoFunzionaleEnte> itDipartimentoFunzionaleEnti = dipartimentoFunzionaleEnti.iterator();
				
				for (int countEnte=0; itDipartimentoFunzionaleEnti.hasNext(); countEnte++) {
					DipartimentoFunzionaleEnte dipartimentoFunzionaleEnte = itDipartimentoFunzionaleEnti.next();
					
					if (Objects.nonNull(dipartimentoFunzionaleEnte.getEnte()) && StringUtils.isNotEmpty(dipartimentoFunzionaleEnte.getEnte().getKey())) {
						dipartimentoFunzionaleEnte.setKey(UUID.randomUUID().toString());
						dipartimentoFunzionaleEnte.setDipartimentoFunzionale(dipartimentoFunzionale);
						if (StringUtils.equals(dipartimentoFunzionaleEnte.getEnte().getKey(), dipartimentoFunzionaleDto.getPianoOrganizzativo().getEnte().getKey())) 
							dipartimentoFunzionaleEnte.setFlagAccettazione(GenericConstants.FLAG_Y);
						dipartimentoFunzionaleEnte.setOrdine(countEnte+1);
						dipartimentoFunzionaleEnte.setDataInserimento(dipartimentoFunzionaleDto.getDataInserimento());
						dipartimentoFunzionaleEnte.setUtenteInserimento(dipartimentoFunzionaleDto.getUtenteInserimento());

						if (StringUtils.equals(dipartimentoFunzionaleEnte.getFlagCapofila(), GenericConstants.FLAG_N)) {
							PianoOrganizzativo pianoOrganizzativo_EnteDaAssociare = pianoOrganizzativoDao.getLastPianoOrganizzativoByKeyEnte(dipartimentoFunzionaleEnte.getEnte().getKey());
							
							DipartimentoFunzionale dipartimentoFunzionale_EnteDaAssociare = mapper.map(dipartimentoFunzionale, DipartimentoFunzionale.class);
							dipartimentoFunzionale_EnteDaAssociare.setKey(UUID.randomUUID().toString());
							dipartimentoFunzionale_EnteDaAssociare.setPianoOrganizzativo(pianoOrganizzativo_EnteDaAssociare);
							dipartimentoFunzionale_EnteDaAssociare.setDipartimentoFunzionaleUnitaOrganizzative(new LinkedHashSet<>());
							dipartimentoFunzionale_EnteDaAssociare.setDipartimentoFunzionaleFunzioni(new LinkedHashSet<>());
							
							Set<DipartimentoFunzionaleEnte> dipartimentoFunzionaleEnti_EnteDaAssociare = new LinkedHashSet<>();
							if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleEnti)) {
								Iterator<DipartimentoFunzionaleEnte> itDipartimentoFunzionaleEnti_EnteDaAssociare = dipartimentoFunzionaleEnti.iterator();
								for (int countEnte_EnteDaAssociare=0; itDipartimentoFunzionaleEnti_EnteDaAssociare.hasNext(); countEnte_EnteDaAssociare++) {
									DipartimentoFunzionaleEnte dipartimentoFunzionaleEnte_EnteDaAssociarePresente = itDipartimentoFunzionaleEnti_EnteDaAssociare.next();
									
									DipartimentoFunzionaleEnte dipartimentoFunzionaleEnte_EnteDaAssociare = new DipartimentoFunzionaleEnte();
									dipartimentoFunzionaleEnte_EnteDaAssociare.setKey(UUID.randomUUID().toString());
									dipartimentoFunzionaleEnte_EnteDaAssociare.setDipartimentoFunzionale(dipartimentoFunzionale_EnteDaAssociare);
									dipartimentoFunzionaleEnte_EnteDaAssociare.setEnte(dipartimentoFunzionaleEnte_EnteDaAssociarePresente.getEnte());
									if (StringUtils.equals(dipartimentoFunzionaleEnte_EnteDaAssociarePresente.getEnte().getKey(), dipartimentoFunzionaleDto.getPianoOrganizzativo().getEnte().getKey())) 
										dipartimentoFunzionaleEnte_EnteDaAssociare.setFlagAccettazione(GenericConstants.FLAG_Y);
									dipartimentoFunzionaleEnte_EnteDaAssociare.setFlagCapofila(dipartimentoFunzionaleEnte_EnteDaAssociarePresente.getFlagCapofila());
									dipartimentoFunzionaleEnte_EnteDaAssociare.setOrdine(countEnte_EnteDaAssociare+1);
									dipartimentoFunzionaleEnte_EnteDaAssociare.setDataInserimento(dipartimentoFunzionaleDto.getDataInserimento());
									dipartimentoFunzionaleEnte_EnteDaAssociare.setUtenteInserimento(dipartimentoFunzionaleDto.getUtenteInserimento());
									
									dipartimentoFunzionaleEnti_EnteDaAssociare.add(dipartimentoFunzionaleEnte_EnteDaAssociare);
								}
							}
							
							dipartimentoFunzionale_EnteDaAssociare.setDipartimentoFunzionaleEnti(dipartimentoFunzionaleEnti_EnteDaAssociare);
							dipartimentoFunzionaleDao.insert(dipartimentoFunzionale_EnteDaAssociare);
						}
					}
				}
			}
			
			Collection<DipartimentoFunzionaleUnitaOrganizzativa> dipartimentoFunzionaleUnitaOrganizzative = dipartimentoFunzionale.getDipartimentoFunzionaleUnitaOrganizzative();
			if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleUnitaOrganizzative)) {
				Iterator<DipartimentoFunzionaleUnitaOrganizzativa> itDipartimentoFunzionaleUnitaOrganizzative = dipartimentoFunzionaleUnitaOrganizzative.iterator();
				while (itDipartimentoFunzionaleUnitaOrganizzative.hasNext()) {
					DipartimentoFunzionaleUnitaOrganizzativa dipartimentoFunzionaleUnitaOrganizzativa = itDipartimentoFunzionaleUnitaOrganizzative.next();
					
					if (Objects.nonNull(dipartimentoFunzionaleUnitaOrganizzativa.getUnitaOrganizzativa()) && StringUtils.isNotEmpty(dipartimentoFunzionaleUnitaOrganizzativa.getUnitaOrganizzativa().getKey())) {
						UnitaOrganizzativa unitaOrganizzativa = unitaOrganizzativaDao.getUnitaOrganizzativaByKey(dipartimentoFunzionaleUnitaOrganizzativa.getUnitaOrganizzativa().getKey());
						
						dipartimentoFunzionaleUnitaOrganizzativa.setKey(UUID.randomUUID().toString());
						dipartimentoFunzionaleUnitaOrganizzativa.setDipartimentoFunzionale(dipartimentoFunzionale);
						dipartimentoFunzionaleUnitaOrganizzativa.setUnitaOrganizzativa(unitaOrganizzativa);
						dipartimentoFunzionaleUnitaOrganizzativa.setDataInserimento(dipartimentoFunzionaleDto.getDataInserimento());
						dipartimentoFunzionaleUnitaOrganizzativa.setUtenteInserimento(dipartimentoFunzionaleDto.getUtenteInserimento());
					}
				}
			}
			
			Collection<DipartimentoFunzionaleFunzione> dipartimentoFunzionaleFunzioni = dipartimentoFunzionale.getDipartimentoFunzionaleFunzioni();
			if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleFunzioni)) {
				Iterator<DipartimentoFunzionaleFunzione> itDipartimentoFunzionaleFunzioni = dipartimentoFunzionaleFunzioni.iterator();
				while (itDipartimentoFunzionaleFunzioni.hasNext()) {
					DipartimentoFunzionaleFunzione dipartimentoFunzionaleFunzione = itDipartimentoFunzionaleFunzioni.next();
					
					if (Objects.nonNull(dipartimentoFunzionaleFunzione.getFunzione()) && StringUtils.isNotEmpty(dipartimentoFunzionaleFunzione.getFunzione().getKey())) {
						Funzione funzione = funzioneDao.getFunzioneByKey(dipartimentoFunzionaleFunzione.getFunzione().getKey());
						
						dipartimentoFunzionaleFunzione.setKey(UUID.randomUUID().toString());
						dipartimentoFunzionaleFunzione.setDipartimentoFunzionale(dipartimentoFunzionale);
						dipartimentoFunzionaleFunzione.setFunzione(funzione);
						dipartimentoFunzionaleFunzione.setDataInserimento(dipartimentoFunzionaleDto.getDataInserimento());
						dipartimentoFunzionaleFunzione.setUtenteInserimento(dipartimentoFunzionaleDto.getUtenteInserimento());
					}
				}
			}
			
			dipartimentoFunzionaleDao.insert(dipartimentoFunzionale);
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
	public void modify(DipartimentoFunzionaleDto dipartimentoFunzionaleDto) throws ApplicationException, ServiceException, DaoException {
		try {
			DipartimentoFunzionale dipartimentoFunzionale = mapper.map(dipartimentoFunzionaleDto, DipartimentoFunzionale.class);
			
			DipartimentoFunzionale dipartimentoFunzionale_Presente = dipartimentoFunzionaleDao.getDipartimentoFunzionaleByKey(dipartimentoFunzionaleDto.getKey());
			dipartimentoFunzionale.setDipartimentoFunzionaleSource(dipartimentoFunzionale_Presente.getDipartimentoFunzionaleSource());

			if (StringUtils.equals(dipartimentoFunzionale.getCategoria().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_CATEGORIA_DIP_FUNZIONALE_INTERAZIENDALE)) {
				DipartimentoFunzionaleEnte dipartimentoFunzionaleEnte_EnteCollegato = (DipartimentoFunzionaleEnte) CollectionUtils.find(dipartimentoFunzionale.getDipartimentoFunzionaleEnti(), new DipartimentoFunzionaleEnteFoundPredicate(dipartimentoFunzionaleDto.getPianoOrganizzativo().getEnte().getKey()));
				String flagCapofila = dipartimentoFunzionaleEnte_EnteCollegato.getFlagCapofila();
				
				if (StringUtils.equals(flagCapofila, GenericConstants.FLAG_N)) {
					Collection<DipartimentoFunzionaleEnte> dipartimentoFunzionaleEnti = dipartimentoFunzionale.getDipartimentoFunzionaleEnti();
					if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleEnti)) {
						Set<DipartimentoFunzionaleEnte> dipartimentoFunzionaleEnti_DaAssociare = new LinkedHashSet<>();
						
						Iterator<DipartimentoFunzionaleEnte> itDipartimentoFunzionaleEnti = dipartimentoFunzionaleEnti.iterator();
						for (int countEnte=0; itDipartimentoFunzionaleEnti.hasNext(); countEnte++) {
							DipartimentoFunzionaleEnte dipartimentoFunzionaleEnte = itDipartimentoFunzionaleEnti.next();
							
							String keyEnte = dipartimentoFunzionaleEnte.getEnte().getKey();
							if (!StringUtils.equals(keyEnte, dipartimentoFunzionaleDto.getPianoOrganizzativo().getEnte().getKey())) {
								PianoOrganizzativo pianoOrganizzativo_EnteAssociato = pianoOrganizzativoDao.getLastPianoOrganizzativoByKeyEnte(keyEnte);
								DipartimentoFunzionale dipartimentoFunzionale_EnteAssociato = dipartimentoFunzionaleDao.getDipartimentoFunzionaleByNaturalId(pianoOrganizzativo_EnteAssociato.getKey(), dipartimentoFunzionaleDto.getCodice());
								
								dipartimentoFunzionaleEnteDao.changeFlagAccettazioneByNaturalId(dipartimentoFunzionale_EnteAssociato.getKey(), dipartimentoFunzionaleDto.getPianoOrganizzativo().getEnte().getKey(), dipartimentoFunzionaleEnte_EnteCollegato.getFlagAccettazione());
							}
							
							DipartimentoFunzionaleEnte dipartimentoFunzionaleEnte_DaAssociare = new DipartimentoFunzionaleEnte();
							dipartimentoFunzionaleEnte_DaAssociare.setKey(dipartimentoFunzionaleEnte.getKey());
							dipartimentoFunzionaleEnte_DaAssociare.setDipartimentoFunzionale(dipartimentoFunzionale);
							dipartimentoFunzionaleEnte_DaAssociare.setEnte(dipartimentoFunzionaleEnte.getEnte());
							dipartimentoFunzionaleEnte_DaAssociare.setFlagAccettazione(dipartimentoFunzionaleEnte.getFlagAccettazione());
							dipartimentoFunzionaleEnte_DaAssociare.setFlagCapofila(dipartimentoFunzionaleEnte.getFlagCapofila());
							dipartimentoFunzionaleEnte_DaAssociare.setOrdine(countEnte+1);
							dipartimentoFunzionaleEnte_DaAssociare.setDataModifica(dipartimentoFunzionaleDto.getDataModifica());
							dipartimentoFunzionaleEnte_DaAssociare.setUtenteModifica(dipartimentoFunzionaleDto.getUtenteModifica());
							dipartimentoFunzionaleEnte_DaAssociare.setDataInserimento(dipartimentoFunzionaleDto.getDataModifica());
							dipartimentoFunzionaleEnte_DaAssociare.setUtenteInserimento(dipartimentoFunzionaleDto.getUtenteModifica());
							
							dipartimentoFunzionaleEnti_DaAssociare.add(dipartimentoFunzionaleEnte_DaAssociare);
						}
						
						dipartimentoFunzionale.setDipartimentoFunzionaleEnti(dipartimentoFunzionaleEnti_DaAssociare);
					}
				} else {
					Collection<DipartimentoFunzionaleEnte> dipartimentoFunzionaleEnti = dipartimentoFunzionale.getDipartimentoFunzionaleEnti();
					if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleEnti)) {
						Set<String> keysEntiAssociati = dipartimentoFunzionaleEnteDao.getEntiNonCapofilaByDipartimentoFunzionaleKey(dipartimentoFunzionale.getKey());
						if (CollectionUtils.isNotEmpty(keysEntiAssociati)) {
							Iterator<String> itKeysEntiAssociati = keysEntiAssociati.iterator();
							while (itKeysEntiAssociati.hasNext()) {
								String keyEnteAssociato = itKeysEntiAssociati.next();
								
								DipartimentoFunzionaleEnte dipartimentoFunzionaleEnte_EnteAssociato = (DipartimentoFunzionaleEnte) CollectionUtils.find(dipartimentoFunzionaleEnti, new DipartimentoFunzionaleEnteFoundPredicate(keyEnteAssociato));
								if (Objects.isNull(dipartimentoFunzionaleEnte_EnteAssociato)) {
									PianoOrganizzativo pianoOrganizzativo_EnteAssociato = pianoOrganizzativoDao.getLastPianoOrganizzativoByKeyEnte(keyEnteAssociato);
									DipartimentoFunzionale dipartimentoFunzionale_EnteAssociato = dipartimentoFunzionaleDao.getDipartimentoFunzionaleByNaturalId(pianoOrganizzativo_EnteAssociato.getKey(), dipartimentoFunzionale.getCodice());		
									
									dipartimentoFunzionaleDao.delete(dipartimentoFunzionale_EnteAssociato);
								}
							}
						}
						
						Iterator<DipartimentoFunzionaleEnte> itDipartimentoFunzionaleEnti = dipartimentoFunzionaleEnti.iterator();
						for (int countEnte=0; itDipartimentoFunzionaleEnti.hasNext(); countEnte++) {
							DipartimentoFunzionaleEnte dipartimentoFunzionaleEnte = itDipartimentoFunzionaleEnti.next();
							if (StringUtils.isEmpty(dipartimentoFunzionaleEnte.getKey())) dipartimentoFunzionaleEnte.setKey(UUID.randomUUID().toString());
							dipartimentoFunzionaleEnte.setDipartimentoFunzionale(dipartimentoFunzionale);
							dipartimentoFunzionaleEnte.setOrdine(countEnte+1);
							dipartimentoFunzionaleEnte.setDataModifica(dipartimentoFunzionaleDto.getDataModifica());
							dipartimentoFunzionaleEnte.setUtenteModifica(dipartimentoFunzionaleDto.getUtenteModifica());
							dipartimentoFunzionaleEnte.setDataInserimento(dipartimentoFunzionaleDto.getDataModifica());
							dipartimentoFunzionaleEnte.setUtenteInserimento(dipartimentoFunzionaleDto.getUtenteModifica());
							
							if (StringUtils.equals(dipartimentoFunzionaleEnte.getFlagCapofila(), GenericConstants.FLAG_N)) {
								PianoOrganizzativo pianoOrganizzativo_EnteDaAssociare = pianoOrganizzativoDao.getLastPianoOrganizzativoByKeyEnte(dipartimentoFunzionaleEnte.getEnte().getKey());
								DipartimentoFunzionale dipartimentoFunzionale_EnteDaAssociare_Presente = dipartimentoFunzionaleDao.getDipartimentoFunzionaleByNaturalId(pianoOrganizzativo_EnteDaAssociare.getKey(), dipartimentoFunzionale.getCodice());
								
								DipartimentoFunzionale dipartimentoFunzionale_EnteDaAssociare = new DipartimentoFunzionale();
								if (Objects.isNull(dipartimentoFunzionale_EnteDaAssociare_Presente)) {
									dipartimentoFunzionale_EnteDaAssociare.setKey(UUID.randomUUID().toString());
									dipartimentoFunzionale_EnteDaAssociare.setPianoOrganizzativo(pianoOrganizzativo_EnteDaAssociare);
									dipartimentoFunzionale_EnteDaAssociare.setDipartimentoFunzionaleSource(dipartimentoFunzionale.getDipartimentoFunzionaleSource());
									dipartimentoFunzionale_EnteDaAssociare.setCodice(dipartimentoFunzionale.getCodice());
									dipartimentoFunzionale_EnteDaAssociare.setDescrizione(dipartimentoFunzionale.getDescrizione());
									dipartimentoFunzionale_EnteDaAssociare.setProgressivo(dipartimentoFunzionale.getProgressivo());
									dipartimentoFunzionale_EnteDaAssociare.setCategoria(dipartimentoFunzionale.getCategoria());
									dipartimentoFunzionale_EnteDaAssociare.setDirezione(dipartimentoFunzionale.getDirezione());
									dipartimentoFunzionale_EnteDaAssociare.setAzione(dipartimentoFunzionale.getAzione());
									dipartimentoFunzionale_EnteDaAssociare.setNota(dipartimentoFunzionale.getNota());
									dipartimentoFunzionale_EnteDaAssociare.setDataAttuazione(dipartimentoFunzionale.getDataAttuazione());
									dipartimentoFunzionale_EnteDaAssociare.setFlagApprovazioneDataAttuazione(dipartimentoFunzionale.getFlagApprovazioneDataAttuazione());
									dipartimentoFunzionale_EnteDaAssociare.setDataTermine(dipartimentoFunzionale.getDataTermine());
									dipartimentoFunzionale_EnteDaAssociare.setFlagApprovazioneDataTermine(dipartimentoFunzionale.getFlagApprovazioneDataTermine());
									dipartimentoFunzionale_EnteDaAssociare.setDipartimentoFunzionaleUnitaOrganizzative(new LinkedHashSet<>());
									dipartimentoFunzionale_EnteDaAssociare.setDipartimentoFunzionaleFunzioni(new LinkedHashSet<>());
									dipartimentoFunzionale_EnteDaAssociare.setDataModifica(dipartimentoFunzionaleDto.getDataModifica());
									dipartimentoFunzionale_EnteDaAssociare.setUtenteModifica(dipartimentoFunzionaleDto.getUtenteModifica());
									dipartimentoFunzionale_EnteDaAssociare.setDataInserimento(dipartimentoFunzionaleDto.getDataModifica());
									dipartimentoFunzionale_EnteDaAssociare.setUtenteInserimento(dipartimentoFunzionaleDto.getUtenteModifica());
								} else {
									dipartimentoFunzionale_EnteDaAssociare.setKey(dipartimentoFunzionale_EnteDaAssociare_Presente.getKey());
									dipartimentoFunzionale_EnteDaAssociare.setPianoOrganizzativo(pianoOrganizzativo_EnteDaAssociare);
									dipartimentoFunzionale_EnteDaAssociare.setDipartimentoFunzionaleSource(dipartimentoFunzionale_EnteDaAssociare_Presente.getDipartimentoFunzionaleSource());
									dipartimentoFunzionale_EnteDaAssociare.setCodice(dipartimentoFunzionale_EnteDaAssociare_Presente.getCodice());
									dipartimentoFunzionale_EnteDaAssociare.setDescrizione(dipartimentoFunzionale.getDescrizione());
									dipartimentoFunzionale_EnteDaAssociare.setProgressivo(dipartimentoFunzionale_EnteDaAssociare_Presente.getProgressivo());
									dipartimentoFunzionale_EnteDaAssociare.setCategoria(dipartimentoFunzionale_EnteDaAssociare_Presente.getCategoria());
									dipartimentoFunzionale_EnteDaAssociare.setDirezione(dipartimentoFunzionale.getDirezione());
									dipartimentoFunzionale_EnteDaAssociare.setAzione(dipartimentoFunzionale.getAzione());
									dipartimentoFunzionale_EnteDaAssociare.setNota(dipartimentoFunzionale_EnteDaAssociare_Presente.getNota());
									dipartimentoFunzionale_EnteDaAssociare.setDataAttuazione(dipartimentoFunzionale.getDataAttuazione());
									dipartimentoFunzionale_EnteDaAssociare.setFlagApprovazioneDataAttuazione(dipartimentoFunzionale.getFlagApprovazioneDataAttuazione());
									dipartimentoFunzionale_EnteDaAssociare.setDataTermine(dipartimentoFunzionale.getDataTermine());
									dipartimentoFunzionale_EnteDaAssociare.setFlagApprovazioneDataTermine(dipartimentoFunzionale.getFlagApprovazioneDataTermine());
									dipartimentoFunzionale_EnteDaAssociare.setDipartimentoFunzionaleUnitaOrganizzative(dipartimentoFunzionale_EnteDaAssociare_Presente.getDipartimentoFunzionaleUnitaOrganizzative());
									dipartimentoFunzionale_EnteDaAssociare.setDipartimentoFunzionaleFunzioni(dipartimentoFunzionale_EnteDaAssociare_Presente.getDipartimentoFunzionaleFunzioni());
									dipartimentoFunzionale_EnteDaAssociare.setDataModifica(dipartimentoFunzionaleDto.getDataModifica());
									dipartimentoFunzionale_EnteDaAssociare.setUtenteModifica(dipartimentoFunzionaleDto.getUtenteModifica());
									dipartimentoFunzionale_EnteDaAssociare.setDataInserimento(dipartimentoFunzionaleDto.getDataModifica());
									dipartimentoFunzionale_EnteDaAssociare.setUtenteInserimento(dipartimentoFunzionaleDto.getUtenteModifica());
								}
								
								Set<DipartimentoFunzionaleEnte> dipartimentoFunzionaleEnti_EnteDaAssociare = new LinkedHashSet<>();
								if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleEnti)) {
									Iterator<DipartimentoFunzionaleEnte> itDipartimentoFunzionaleEnti_EnteDaAssociare = dipartimentoFunzionaleEnti.iterator();
									for (int countEnte_EnteDaAssociare=0; itDipartimentoFunzionaleEnti_EnteDaAssociare.hasNext(); countEnte_EnteDaAssociare++) {
										DipartimentoFunzionaleEnte dipartimentoFunzionaleEnte_EnteDaAssociare_Presente = itDipartimentoFunzionaleEnti_EnteDaAssociare.next();
										DipartimentoFunzionaleEnte dipartimentoFunzionaleEnte_Presente = dipartimentoFunzionaleEnteDao.getDipartimentoFunzionaleEnteByNaturalId(dipartimentoFunzionale_EnteDaAssociare.getKey(), dipartimentoFunzionaleEnte_EnteDaAssociare_Presente.getEnte().getKey());
										
										DipartimentoFunzionaleEnte dipartimentoFunzionaleEnte_EnteDaAssociare = new DipartimentoFunzionaleEnte();
										if (Objects.isNull(dipartimentoFunzionaleEnte_Presente)) dipartimentoFunzionaleEnte_EnteDaAssociare.setKey(UUID.randomUUID().toString());
										else dipartimentoFunzionaleEnte_EnteDaAssociare.setKey(dipartimentoFunzionaleEnte_Presente.getKey());
										dipartimentoFunzionaleEnte_EnteDaAssociare.setDipartimentoFunzionale(dipartimentoFunzionale_EnteDaAssociare);
										dipartimentoFunzionaleEnte_EnteDaAssociare.setEnte(dipartimentoFunzionaleEnte_EnteDaAssociare_Presente.getEnte());
										dipartimentoFunzionaleEnte_EnteDaAssociare.setFlagCapofila(dipartimentoFunzionaleEnte_EnteDaAssociare_Presente.getFlagCapofila());
										dipartimentoFunzionaleEnte_EnteDaAssociare.setFlagAccettazione(dipartimentoFunzionaleEnte_EnteDaAssociare_Presente.getFlagAccettazione());
										dipartimentoFunzionaleEnte_EnteDaAssociare.setOrdine(countEnte_EnteDaAssociare+1);
										dipartimentoFunzionaleEnte_EnteDaAssociare.setDataModifica(dipartimentoFunzionaleDto.getDataModifica());
										dipartimentoFunzionaleEnte_EnteDaAssociare.setUtenteModifica(dipartimentoFunzionaleDto.getUtenteModifica());
										dipartimentoFunzionaleEnte_EnteDaAssociare.setDataInserimento(dipartimentoFunzionaleDto.getDataModifica());
										dipartimentoFunzionaleEnte_EnteDaAssociare.setUtenteInserimento(dipartimentoFunzionaleDto.getUtenteModifica());
										
										dipartimentoFunzionaleEnti_EnteDaAssociare.add(dipartimentoFunzionaleEnte_EnteDaAssociare);
									}
								}
								
								dipartimentoFunzionale_EnteDaAssociare.setDipartimentoFunzionaleEnti(dipartimentoFunzionaleEnti_EnteDaAssociare);
								dipartimentoFunzionaleDao.modify(dipartimentoFunzionale_EnteDaAssociare);
							}
						}
					}
				}
			}
			
			Collection<DipartimentoFunzionaleUnitaOrganizzativa> dipartimentoFunzionaleUnitaOrganizzative = dipartimentoFunzionale.getDipartimentoFunzionaleUnitaOrganizzative();
			if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleUnitaOrganizzative)) {
				Iterator<DipartimentoFunzionaleUnitaOrganizzativa> itDipartimentoFunzionaleUnitaOrganizzative = dipartimentoFunzionaleUnitaOrganizzative.iterator();
				while (itDipartimentoFunzionaleUnitaOrganizzative.hasNext()) {
					DipartimentoFunzionaleUnitaOrganizzativa dipartimentoFunzionaleUnitaOrganizzativa = itDipartimentoFunzionaleUnitaOrganizzative.next();
					
					if (Objects.nonNull(dipartimentoFunzionaleUnitaOrganizzativa.getUnitaOrganizzativa()) && StringUtils.isNotEmpty(dipartimentoFunzionaleUnitaOrganizzativa.getUnitaOrganizzativa().getKey())) {
						UnitaOrganizzativa unitaOrganizzativa = unitaOrganizzativaDao.getUnitaOrganizzativaByKey(dipartimentoFunzionaleUnitaOrganizzativa.getUnitaOrganizzativa().getKey());
						
						if (StringUtils.isEmpty(dipartimentoFunzionaleUnitaOrganizzativa.getKey())) dipartimentoFunzionaleUnitaOrganizzativa.setKey(UUID.randomUUID().toString());
						dipartimentoFunzionaleUnitaOrganizzativa.setDipartimentoFunzionale(dipartimentoFunzionale);
						dipartimentoFunzionaleUnitaOrganizzativa.setUnitaOrganizzativa(unitaOrganizzativa);
						dipartimentoFunzionaleUnitaOrganizzativa.setDataModifica(dipartimentoFunzionaleDto.getDataModifica());
						dipartimentoFunzionaleUnitaOrganizzativa.setUtenteModifica(dipartimentoFunzionaleDto.getUtenteModifica());
						dipartimentoFunzionaleUnitaOrganizzativa.setDataInserimento(dipartimentoFunzionaleDto.getDataModifica());
						dipartimentoFunzionaleUnitaOrganizzativa.setUtenteInserimento(dipartimentoFunzionaleDto.getUtenteModifica());
					}
				}
			}

			Collection<DipartimentoFunzionaleFunzione> dipartimentoFunzionaleFunzioni = dipartimentoFunzionale.getDipartimentoFunzionaleFunzioni();
			if (CollectionUtils.isNotEmpty(dipartimentoFunzionaleFunzioni)) {
				Iterator<DipartimentoFunzionaleFunzione> itDipartimentoFunzionaleFunzioni = dipartimentoFunzionaleFunzioni.iterator();
				while (itDipartimentoFunzionaleFunzioni.hasNext()) {
					DipartimentoFunzionaleFunzione dipartimentoFunzionaleFunzione = itDipartimentoFunzionaleFunzioni.next();
					
					if (Objects.nonNull(dipartimentoFunzionaleFunzione.getFunzione()) && StringUtils.isNotEmpty(dipartimentoFunzionaleFunzione.getFunzione().getKey())) {
						Funzione funzione = funzioneDao.getFunzioneByKey(dipartimentoFunzionaleFunzione.getFunzione().getKey());
						
						if (StringUtils.isEmpty(dipartimentoFunzionaleFunzione.getKey())) dipartimentoFunzionaleFunzione.setKey(UUID.randomUUID().toString());
						dipartimentoFunzionaleFunzione.setDipartimentoFunzionale(dipartimentoFunzionale);
						dipartimentoFunzionaleFunzione.setFunzione(funzione);
						dipartimentoFunzionaleFunzione.setDataModifica(dipartimentoFunzionaleDto.getDataModifica());
						dipartimentoFunzionaleFunzione.setUtenteModifica(dipartimentoFunzionaleDto.getUtenteModifica());
						dipartimentoFunzionaleFunzione.setDataInserimento(dipartimentoFunzionaleDto.getDataModifica());
						dipartimentoFunzionaleFunzione.setUtenteInserimento(dipartimentoFunzionaleDto.getUtenteModifica());
					}
				}
			}
			
			dipartimentoFunzionaleDao.modify(dipartimentoFunzionale);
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
	public void delete(DipartimentoFunzionaleDto dipartimentoFunzionaleDto) throws ApplicationException, ServiceException, DaoException {
		try {
			DipartimentoFunzionale dipartimentoFunzionale = dipartimentoFunzionaleDao.getDipartimentoFunzionaleByKey(dipartimentoFunzionaleDto.getKey());			

			Set<String> keysEntiAssociati = dipartimentoFunzionaleEnteDao.getEntiNonCapofilaByDipartimentoFunzionaleKey(dipartimentoFunzionale.getKey());
			if (CollectionUtils.isNotEmpty(keysEntiAssociati)) {
				Iterator<String> itKeysEntiAssociati = keysEntiAssociati.iterator();
				while (itKeysEntiAssociati.hasNext()) {
					String keyEnteAssociato = itKeysEntiAssociati.next();
					
					PianoOrganizzativo pianoOrganizzativoEnteAssociato = pianoOrganizzativoDao.getLastPianoOrganizzativoByKeyEnte(keyEnteAssociato);						
					if (Objects.nonNull(pianoOrganizzativoEnteAssociato)) {
						DipartimentoFunzionale dipartimentoFunzionaleEnteAssociato = dipartimentoFunzionaleDao.getDipartimentoFunzionaleByNaturalId(pianoOrganizzativoEnteAssociato.getKey(), dipartimentoFunzionale.getCodice());
						if (Objects.nonNull(dipartimentoFunzionaleEnteAssociato)) dipartimentoFunzionaleDao.delete(dipartimentoFunzionaleEnteAssociato);
					}
				}
			}
			
			dipartimentoFunzionaleDao.delete(dipartimentoFunzionale);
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