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
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.IConfigDao;
import it.ariaspa.poas.model.dao.IDipartimentoGestionaleDao;
import it.ariaspa.poas.model.dao.IFunzioneSourceDao;
import it.ariaspa.poas.model.dao.IPresidioSourceDao;
import it.ariaspa.poas.model.dao.IStaffSourceDao;
import it.ariaspa.poas.model.dao.IUnitaOrganizzativaDao;
import it.ariaspa.poas.model.dao.IUnitaOrganizzativaFunzioneDao;
import it.ariaspa.poas.model.dao.IUnitaOrganizzativaRelDao;
import it.ariaspa.poas.model.dao.IUnitaOrganizzativaSourceDao;
import it.ariaspa.poas.model.entities.Azione;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.entities.DipartimentoGestionale;
import it.ariaspa.poas.model.entities.FunzioneSource;
import it.ariaspa.poas.model.entities.PresidioSource;
import it.ariaspa.poas.model.entities.StaffSource;
import it.ariaspa.poas.model.entities.UnitaOrganizzativa;
import it.ariaspa.poas.model.entities.UnitaOrganizzativaFunzione;
import it.ariaspa.poas.model.entities.UnitaOrganizzativaRel;
import it.ariaspa.poas.model.entities.UnitaOrganizzativaSource;
import it.ariaspa.poas.spring.dto.DipartimentoGestionaleDto;
import it.ariaspa.poas.spring.dto.UnitaOrganizzativaDto;
import it.ariaspa.poas.spring.dto.UnitaOrganizzativaFunzioneDto;
import it.ariaspa.poas.spring.services.IUnitaOrganizzativaService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class UnitaOrganizzativaService implements IUnitaOrganizzativaService {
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
    private IStaffSourceDao staffSourceDao;
	@Autowired
    private IDipartimentoGestionaleDao dipartimentoGestionaleDao;
	@Autowired
    private IPresidioSourceDao presidioSourceDao;
	@Autowired
    private IUnitaOrganizzativaSourceDao unitaOrganizzativaSourceDao;
	@Autowired
    private IFunzioneSourceDao funzioneSourceDao;
	@Autowired
    private IUnitaOrganizzativaDao unitaOrganizzativaDao;
	@Autowired
    private IUnitaOrganizzativaRelDao unitaOrganizzativaRelDao;
	@Autowired
	private IUnitaOrganizzativaFunzioneDao unitaOrganizzativaFunzioneDao;
	
	@Override
	public Set<UnitaOrganizzativaDto> getUnitaOrganizzativeByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<UnitaOrganizzativaDto> unitaOrganizzativeDto = new LinkedHashSet<>();
			
			Set<UnitaOrganizzativa> unitaOrganizzative = unitaOrganizzativaDao.getUnitaOrganizzativeByKeyPianoOrganizzativo(keyPianoOrganizzativo);
			if (Objects.nonNull(unitaOrganizzative)) {
				Iterator<UnitaOrganizzativa> itUnitaOrganizzative = unitaOrganizzative.iterator();
				while (itUnitaOrganizzative.hasNext()) {
					UnitaOrganizzativa unitaOrganizzativa = itUnitaOrganizzative.next();
					
					String codiceTipologiaEnte = unitaOrganizzativa.getPianoOrganizzativo().getEnte().getTipologiaEnte().getCodice();
					String codiceCategoriaStruttura = unitaOrganizzativa.getCategoria().getCodice();
					String codiceCategoriaStrutturaTrascodificato = unitaOrganizzativa.getCategoria().getConfig().getCodice();
					String codiceDipartimentoGestionale = unitaOrganizzativa.getCodiceDipartimentoGestionale();
					String codicePresidioSource = unitaOrganizzativa.getPresidioSource().getCodice();
					String codiceUnitaOrganizzativa = unitaOrganizzativa.getCodice();
					String descrizioneUnitaOrganizzativa = unitaOrganizzativa.getDescrizione();
					Timestamp dataInserimento = unitaOrganizzativa.getDataInserimento();
					
					UnitaOrganizzativaDto unitaOrganizzativaDto = mapper.map(unitaOrganizzativa, UnitaOrganizzativaDto.class);
					unitaOrganizzativaDto.setDescrizioneEstesa(StringUtils.join(GenericConstants.FLAG_SQUARE_BRACKET_OPEN, "Presidio: ", codicePresidioSource, GenericConstants.FLAG_SQUARE_BRACKET_CLOSE, GenericConstants.FLAG_CONCATENE_MINUS, codiceUnitaOrganizzativa, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneUnitaOrganizzativa));
					unitaOrganizzativaDto.setDescrizioneAbbreviata(StringUtils.abbreviate(StringUtils.join(GenericConstants.FLAG_SQUARE_BRACKET_OPEN, "Presidio: ", codicePresidioSource, GenericConstants.FLAG_SQUARE_BRACKET_CLOSE, GenericConstants.FLAG_CONCATENE_MINUS, codiceUnitaOrganizzativa, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneUnitaOrganizzativa), 120));
					
					if (StringUtils.isNotEmpty(codiceCategoriaStrutturaTrascodificato) && StringUtils.equals(codiceCategoriaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_STRUTTURA_DIPARTIMENTALE)) {
						DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByNaturalId(keyPianoOrganizzativo, codiceDipartimentoGestionale);
						String descrizioneDipartimentoGestionale = dipartimentoGestionale.getDescrizione();
						
						DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(dipartimentoGestionale, DipartimentoGestionaleDto.class);
						dipartimentoGestionaleDto.setDescrizioneEstesa(StringUtils.join(codiceDipartimentoGestionale, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoGestionale));
						
						unitaOrganizzativaDto.setDipartimentoGestionale(dipartimentoGestionaleDto);
					} else if (StringUtils.isNotEmpty(codiceCategoriaStrutturaTrascodificato) && StringUtils.equals(codiceCategoriaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_STRUTTURA_DIREZIONALE)) {
						StaffSource staffSource = staffSourceDao.getStaff(codiceDipartimentoGestionale, codiceTipologiaEnte, codiceCategoriaStruttura, dataInserimento);
						String descrizioneStaff = staffSource.getDescrizione();
						
						DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(staffSource, DipartimentoGestionaleDto.class);
						dipartimentoGestionaleDto.setDescrizioneEstesa(StringUtils.join(codiceDipartimentoGestionale, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneStaff));
						
						unitaOrganizzativaDto.setDipartimentoGestionale(dipartimentoGestionaleDto);
					}
					
					unitaOrganizzativeDto.add(unitaOrganizzativaDto);
				}
			}
			
			return unitaOrganizzativeDto;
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
	public Set<UnitaOrganizzativaDto> getUnitaOrganizzativeAfferenti(String keyPianoOrganizzativo, String codiceDipartimentoGestionale) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<UnitaOrganizzativaDto> unitaOrganizzativeAfferentiDto = new LinkedHashSet<>();
			
			Set<UnitaOrganizzativa> unitaOrganizzativeAfferenti = unitaOrganizzativaDao.getUnitaOrganizzativeAfferenti(keyPianoOrganizzativo, codiceDipartimentoGestionale);
			if (Objects.nonNull(unitaOrganizzativeAfferenti)) {
				Iterator<UnitaOrganizzativa> itUnitaOrganizzativeAfferenti = unitaOrganizzativeAfferenti.iterator();
				while (itUnitaOrganizzativeAfferenti.hasNext()) {
					UnitaOrganizzativa unitaOrganizzativaAfferente = itUnitaOrganizzativeAfferenti.next();
					
					String codicePresidioSource = unitaOrganizzativaAfferente.getPresidioSource().getCodice();
					String codiceUnitaOrganizzativaAfferente = unitaOrganizzativaAfferente.getCodice();
					String descrizioneUnitaOrganizzativaAfferente = unitaOrganizzativaAfferente.getDescrizione();
					
					UnitaOrganizzativaDto unitaOrganizzativaAfferenteDto = mapper.map(unitaOrganizzativaAfferente, UnitaOrganizzativaDto.class);
					unitaOrganizzativaAfferenteDto.setDescrizioneEstesa(StringUtils.join(GenericConstants.FLAG_SQUARE_BRACKET_OPEN, "Presidio: ", codicePresidioSource, GenericConstants.FLAG_SQUARE_BRACKET_CLOSE, GenericConstants.FLAG_CONCATENE_MINUS, codiceUnitaOrganizzativaAfferente, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneUnitaOrganizzativaAfferente));
					
					unitaOrganizzativeAfferentiDto.add(unitaOrganizzativaAfferenteDto);
				}
			}
			
			return unitaOrganizzativeAfferentiDto;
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
	public Set<UnitaOrganizzativaDto> getUnitaOrganizzativeAfferenti(String keyPianoOrganizzativo, String codiceDipartimentoGestionale, String codiceTipologiaStruttura, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<UnitaOrganizzativaDto> unitaOrganizzativeAfferentiDto = new LinkedHashSet<>();
			
			Set<UnitaOrganizzativa> unitaOrganizzativeAfferenti = unitaOrganizzativaDao.getUnitaOrganizzativeAfferenti(keyPianoOrganizzativo, codiceDipartimentoGestionale, codiceTipologiaStruttura, dataInserimento);
			if (Objects.nonNull(unitaOrganizzativeAfferenti)) {
				Iterator<UnitaOrganizzativa> itUnitaOrganizzativeAfferenti = unitaOrganizzativeAfferenti.iterator();
				while (itUnitaOrganizzativeAfferenti.hasNext()) {
					UnitaOrganizzativa unitaOrganizzativaAfferente = itUnitaOrganizzativeAfferenti.next();

					String codicePresidioSource = unitaOrganizzativaAfferente.getPresidioSource().getCodice();
					String codiceUnitaOrganizzativaAfferente = unitaOrganizzativaAfferente.getCodice();
					String descrizioneUnitaOrganizzativaAfferente = unitaOrganizzativaAfferente.getDescrizione();
					
					UnitaOrganizzativaDto unitaOrganizzativaAfferenteDto = mapper.map(unitaOrganizzativaAfferente, UnitaOrganizzativaDto.class);
					unitaOrganizzativaAfferenteDto.setDescrizioneEstesa(StringUtils.join(GenericConstants.FLAG_SQUARE_BRACKET_OPEN, "Presidio: ", codicePresidioSource, GenericConstants.FLAG_SQUARE_BRACKET_CLOSE, GenericConstants.FLAG_CONCATENE_MINUS, codiceUnitaOrganizzativaAfferente, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneUnitaOrganizzativaAfferente));
					
					unitaOrganizzativeAfferentiDto.add(unitaOrganizzativaAfferenteDto);
				}
			}
			
			return unitaOrganizzativeAfferentiDto;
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
	public UnitaOrganizzativaDto getUnitaOrganizzativaByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			UnitaOrganizzativa unitaOrganizzativa = unitaOrganizzativaDao.getUnitaOrganizzativaByKey(key);
			
			String codiceTipologiaEnte = unitaOrganizzativa.getPianoOrganizzativo().getEnte().getTipologiaEnte().getCodice();
			String codiceCategoriaStruttura = unitaOrganizzativa.getCategoria().getCodice();
			String codiceCategoriaStrutturaTrascodificato = unitaOrganizzativa.getCategoria().getConfig().getCodice();
			String keyPianoOrganizzativo = unitaOrganizzativa.getPianoOrganizzativo().getKey();
			String codiceDipartimentoGestionale = unitaOrganizzativa.getCodiceDipartimentoGestionale();
			Integer progressivo = unitaOrganizzativa.getProgressivo();
			String flagFunzione = unitaOrganizzativa.getFlagFunzione();
			Timestamp dataInserimento = unitaOrganizzativa.getDataInserimento();
			
			UnitaOrganizzativaDto unitaOrganizzativaDto = mapper.map(unitaOrganizzativa, UnitaOrganizzativaDto.class);
			unitaOrganizzativaDto.setProgressivo(StringUtils.leftPad(Integer.toString(progressivo), 2, Integer.toString(0)));
			
			if (StringUtils.isNotEmpty(codiceCategoriaStrutturaTrascodificato) && StringUtils.equals(codiceCategoriaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_STRUTTURA_DIPARTIMENTALE)) {
				DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByNaturalId(keyPianoOrganizzativo, codiceDipartimentoGestionale);
				
				DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(dipartimentoGestionale, DipartimentoGestionaleDto.class);
				dipartimentoGestionaleDto.setDescrizioneEstesa(dipartimentoGestionale.getCodice() + GenericConstants.FLAG_CONCATENE_MINUS + dipartimentoGestionale.getDescrizione());
				
				unitaOrganizzativaDto.setDipartimentoGestionale(dipartimentoGestionaleDto);
			} else if (StringUtils.isNotEmpty(codiceCategoriaStrutturaTrascodificato) && StringUtils.equals(codiceCategoriaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_STRUTTURA_DIREZIONALE)) {
				StaffSource staffSource = staffSourceDao.getStaff(codiceDipartimentoGestionale, codiceTipologiaEnte, codiceCategoriaStruttura, dataInserimento);
				
				DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(staffSource, DipartimentoGestionaleDto.class);
				dipartimentoGestionaleDto.setDescrizioneEstesa(staffSource.getCodice() + GenericConstants.FLAG_CONCATENE_MINUS + staffSource.getDescrizione());
				
				unitaOrganizzativaDto.setDipartimentoGestionale(dipartimentoGestionaleDto);
			}
			
			if (StringUtils.isNotEmpty(flagFunzione) && StringUtils.equals(flagFunzione, GenericConstants.FLAG_Y)) {
				Collection<UnitaOrganizzativaFunzione> unitaOrganizzativaFunzioni = unitaOrganizzativa.getUnitaOrganizzativaFunzioni();
				
				if (Objects.nonNull(unitaOrganizzativaFunzioni)) {
					List<UnitaOrganizzativaFunzioneDto> unitaOrganizzativaFunzioniDto = new LinkedList<>();
					
					Iterator<UnitaOrganizzativaFunzione> itUnitaOrganizzativaFunzioni = unitaOrganizzativaFunzioni.iterator();
					while (itUnitaOrganizzativaFunzioni.hasNext()) {
						UnitaOrganizzativaFunzione unitaOrganizzativaFunzione = itUnitaOrganizzativaFunzioni.next();
						
						UnitaOrganizzativaFunzioneDto unitaOrganizzativaFunzioneDto = mapper.map(unitaOrganizzativaFunzione, UnitaOrganizzativaFunzioneDto.class);
						unitaOrganizzativaFunzioniDto.add(unitaOrganizzativaFunzioneDto);
					}
					
					unitaOrganizzativaDto.setUnitaOrganizzativaFunzioni(unitaOrganizzativaFunzioniDto);
				}
			}
			
			return unitaOrganizzativaDto;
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
	public UnitaOrganizzativaDto getUnitaOrganizzativaByNaturalId(String keyPianoOrganizzativo, String codiceUnitaOrganizzativa, String codicePresidio) throws ApplicationException, ServiceException, DaoException {
		try {
			UnitaOrganizzativa unitaOrganizzativa = unitaOrganizzativaDao.getUnitaOrganizzativaByNaturalId(keyPianoOrganizzativo, codiceUnitaOrganizzativa, codicePresidio);
			
			UnitaOrganizzativaDto unitaOrganizzativaDto = null;
			if (Objects.nonNull(unitaOrganizzativa)) {
				String codiceTipologiaEnte = unitaOrganizzativa.getPianoOrganizzativo().getEnte().getTipologiaEnte().getCodice();
				String codiceCategoriaStruttura = unitaOrganizzativa.getCategoria().getCodice();
				String codiceCategoriaStrutturaTrascodificato = unitaOrganizzativa.getCategoria().getConfig().getCodice();
				String codiceDipartimentoGestionale = unitaOrganizzativa.getCodiceDipartimentoGestionale();
				Integer progressivo = unitaOrganizzativa.getProgressivo();
				String flagFunzione = unitaOrganizzativa.getFlagFunzione();
				Timestamp dataInserimento = unitaOrganizzativa.getDataInserimento();
				
				unitaOrganizzativaDto = mapper.map(unitaOrganizzativa, UnitaOrganizzativaDto.class);
				unitaOrganizzativaDto.setProgressivo(StringUtils.leftPad(Integer.toString(progressivo), 2, Integer.toString(0)));
				
				if (StringUtils.isNotEmpty(codiceCategoriaStrutturaTrascodificato) && StringUtils.equals(codiceCategoriaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_STRUTTURA_DIPARTIMENTALE)) {
					DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByNaturalId(keyPianoOrganizzativo, codiceDipartimentoGestionale);
					
					DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(dipartimentoGestionale, DipartimentoGestionaleDto.class);
					dipartimentoGestionaleDto.setDescrizioneEstesa(dipartimentoGestionale.getCodice() + GenericConstants.FLAG_CONCATENE_MINUS + dipartimentoGestionale.getDescrizione());
					
					unitaOrganizzativaDto.setDipartimentoGestionale(dipartimentoGestionaleDto);
				} else if (StringUtils.isNotEmpty(codiceCategoriaStrutturaTrascodificato) && StringUtils.equals(codiceCategoriaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_STRUTTURA_DIREZIONALE)) {
					StaffSource staffSource = staffSourceDao.getStaff(codiceDipartimentoGestionale, codiceTipologiaEnte, codiceCategoriaStruttura, dataInserimento);
					
					DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(staffSource, DipartimentoGestionaleDto.class);
					dipartimentoGestionaleDto.setDescrizioneEstesa(staffSource.getCodice() + GenericConstants.FLAG_CONCATENE_MINUS + staffSource.getDescrizione());
					
					unitaOrganizzativaDto.setDipartimentoGestionale(dipartimentoGestionaleDto);
				}
				
				if (StringUtils.isNotEmpty(flagFunzione) && StringUtils.equals(flagFunzione, GenericConstants.FLAG_Y)) {
					Collection<UnitaOrganizzativaFunzione> unitaOrganizzativaFunzioni = unitaOrganizzativa.getUnitaOrganizzativaFunzioni();
					
					if (Objects.nonNull(unitaOrganizzativaFunzioni)) {
						List<UnitaOrganizzativaFunzioneDto> unitaOrganizzativaFunzioniDto = new LinkedList<>();
						
						Iterator<UnitaOrganizzativaFunzione> itUnitaOrganizzativaFunzioni = unitaOrganizzativaFunzioni.iterator();
						while (itUnitaOrganizzativaFunzioni.hasNext()) {
							UnitaOrganizzativaFunzione unitaOrganizzativaFunzione = itUnitaOrganizzativaFunzioni.next();
							
							UnitaOrganizzativaFunzioneDto unitaOrganizzativaFunzioneDto = mapper.map(unitaOrganizzativaFunzione, UnitaOrganizzativaFunzioneDto.class);
							unitaOrganizzativaFunzioniDto.add(unitaOrganizzativaFunzioneDto);
						}
						
						unitaOrganizzativaDto.setUnitaOrganizzativaFunzioni(unitaOrganizzativaFunzioniDto);
					}
				}
			}
			
			return unitaOrganizzativaDto;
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
	public UnitaOrganizzativaDto getUnitaOrganizzativaPreviousByNaturalId(String keyPianoOrganizzativo, String codiceUnitaOrganizzativa, String codicePresidio) throws ApplicationException, ServiceException, DaoException {
		try {
			UnitaOrganizzativa unitaOrganizzativaPrevious = unitaOrganizzativaDao.getUnitaOrganizzativaPreviousByNaturalId(keyPianoOrganizzativo, codiceUnitaOrganizzativa, codicePresidio);
			
			UnitaOrganizzativaDto unitaOrganizzativaPreviousDto = null;
			if (Objects.nonNull(unitaOrganizzativaPrevious)) {
				String codiceTipologiaEnte = unitaOrganizzativaPrevious.getPianoOrganizzativo().getEnte().getTipologiaEnte().getCodice();
				String codiceCategoriaStruttura = unitaOrganizzativaPrevious.getCategoria().getCodice();
				String codiceCategoriaStrutturaTrascodificato = unitaOrganizzativaPrevious.getCategoria().getConfig().getCodice();
				String codiceDipartimentoGestionale = unitaOrganizzativaPrevious.getCodiceDipartimentoGestionale();
				Integer progressivo = unitaOrganizzativaPrevious.getProgressivo();
				String flagFunzione = unitaOrganizzativaPrevious.getFlagFunzione();
				Timestamp dataInserimento = unitaOrganizzativaPrevious.getDataInserimento();
				
				unitaOrganizzativaPreviousDto = mapper.map(unitaOrganizzativaPrevious, UnitaOrganizzativaDto.class);
				unitaOrganizzativaPreviousDto.setProgressivo(StringUtils.leftPad(Integer.toString(progressivo), 2, Integer.toString(0)));
				
				if (StringUtils.isNotEmpty(codiceCategoriaStrutturaTrascodificato) && StringUtils.equals(codiceCategoriaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_STRUTTURA_DIPARTIMENTALE)) {
					DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByNaturalId(keyPianoOrganizzativo, codiceDipartimentoGestionale);
					
					DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(dipartimentoGestionale, DipartimentoGestionaleDto.class);
					dipartimentoGestionaleDto.setDescrizioneEstesa(dipartimentoGestionale.getCodice() + GenericConstants.FLAG_CONCATENE_MINUS + dipartimentoGestionale.getDescrizione());
					
					unitaOrganizzativaPreviousDto.setDipartimentoGestionale(dipartimentoGestionaleDto);
				} else if (StringUtils.isNotEmpty(codiceCategoriaStrutturaTrascodificato) && StringUtils.equals(codiceCategoriaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_STRUTTURA_DIREZIONALE)) {
					StaffSource staffSource = staffSourceDao.getStaff(codiceDipartimentoGestionale, codiceTipologiaEnte, codiceCategoriaStruttura, dataInserimento);
					
					DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(staffSource, DipartimentoGestionaleDto.class);
					dipartimentoGestionaleDto.setDescrizioneEstesa(staffSource.getCodice() + GenericConstants.FLAG_CONCATENE_MINUS + staffSource.getDescrizione());
					
					unitaOrganizzativaPreviousDto.setDipartimentoGestionale(dipartimentoGestionaleDto);
				}
				
				if (StringUtils.isNotEmpty(flagFunzione) && StringUtils.equals(flagFunzione, GenericConstants.FLAG_Y)) {
					Collection<UnitaOrganizzativaFunzione> unitaOrganizzativaFunzioni = unitaOrganizzativaPrevious.getUnitaOrganizzativaFunzioni();
					
					if (Objects.nonNull(unitaOrganizzativaFunzioni)) {
						List<UnitaOrganizzativaFunzioneDto> unitaOrganizzativaFunzioniDto = new LinkedList<>();
						
						Iterator<UnitaOrganizzativaFunzione> itUnitaOrganizzativaFunzioni = unitaOrganizzativaFunzioni.iterator();
						while (itUnitaOrganizzativaFunzioni.hasNext()) {
							UnitaOrganizzativaFunzione unitaOrganizzativaFunzione = itUnitaOrganizzativaFunzioni.next();
							
							UnitaOrganizzativaFunzioneDto unitaOrganizzativaFunzioneDto = mapper.map(unitaOrganizzativaFunzione, UnitaOrganizzativaFunzioneDto.class);
							unitaOrganizzativaFunzioniDto.add(unitaOrganizzativaFunzioneDto);
						}
						
						unitaOrganizzativaPreviousDto.setUnitaOrganizzativaFunzioni(unitaOrganizzativaFunzioniDto);
					}
				}
			}
			
			return unitaOrganizzativaPreviousDto;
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
	public String generateProgressivo(String codicePianoOrganizzativo, String codicePresidio, String codiceUnitaOrganizzativa) throws ApplicationException, ServiceException, DaoException {
		try {
			return unitaOrganizzativaDao.generateProgressivo(codicePianoOrganizzativo, codicePresidio, codiceUnitaOrganizzativa);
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
	public void undo(UnitaOrganizzativaDto unitaOrganizzativaDto) throws ApplicationException, ServiceException, DaoException {
		try {
			UnitaOrganizzativa unitaOrganizzativa = unitaOrganizzativaDao.getUnitaOrganizzativaByKey(unitaOrganizzativaDto.getKey());
			
			UnitaOrganizzativa unitaOrganizzativaPrevious = unitaOrganizzativaDao.getUnitaOrganizzativaPreviousByNaturalId(unitaOrganizzativa.getPianoOrganizzativo().getKey(), unitaOrganizzativa.getCodice(), unitaOrganizzativa.getPresidioSource().getCodice());
			if (Objects.isNull(unitaOrganizzativaPrevious)) throw new ApplicationException(messageSource.getMessage(PropertyConstants.PROPERTY_MESSAGE_ERROR_OCCURRENCE_VERSION_PREVIOUS, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_STRUTTURA_SELEZIONATA)}, null));
			
			UnitaOrganizzativa unitaOrganizzativaUndo = mapper.map(unitaOrganizzativaPrevious, UnitaOrganizzativa.class);
			unitaOrganizzativaUndo.setKey(unitaOrganizzativa.getKey());
			unitaOrganizzativaUndo.setPianoOrganizzativo(unitaOrganizzativa.getPianoOrganizzativo());
			
			if (Arrays.asList(new String[] {ConfigConstants.CONFIG_CODICE_STATO_APPROVATO, ConfigConstants.CONFIG_CODICE_STATO_APPROVATO_CON_PRESCRIZIONE, ConfigConstants.CONFIG_CODICE_STATO_MODIFICATO}).contains(unitaOrganizzativaPrevious.getPianoOrganizzativo().getStato().getConfig().getCodice()) && (unitaOrganizzativaPrevious.getDataAttuazione().equals(unitaOrganizzativaPrevious.getPianoOrganizzativo().getDataInizioValidita()) || unitaOrganizzativaPrevious.getDataAttuazione().after(unitaOrganizzativaPrevious.getPianoOrganizzativo().getDataInizioValidita())) && (unitaOrganizzativaPrevious.getDataAttuazione().equals(unitaOrganizzativaPrevious.getPianoOrganizzativo().getDataFineValidita()) || unitaOrganizzativaPrevious.getDataAttuazione().before(unitaOrganizzativaPrevious.getPianoOrganizzativo().getDataFineValidita()))) {
				Config configAzioneDaMantenere = configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_AZIONE_MANTENERE);
				
				Azione azioneDaMantenere = new Azione(); 
				azioneDaMantenere.setKey(configAzioneDaMantenere.getCodiceRiferimento());
				azioneDaMantenere.setConfig(configAzioneDaMantenere);
				
				unitaOrganizzativaUndo.setAzione(azioneDaMantenere);				
			}
			
			if (StringUtils.equals(unitaOrganizzativa.getAzione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_AFFERENZA) && StringUtils.equals(unitaOrganizzativa.getTipologiaStruttura().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_COMPLESSA)) {
				Set<UnitaOrganizzativaRel> unitaOrganizzativeRelLivello2 = unitaOrganizzativa.getUnitaOrganizzativeLivello2();
				
				if (CollectionUtils.isNotEmpty(unitaOrganizzativeRelLivello2)) {
					Set<UnitaOrganizzativaRel> unitaOrganizzativeRelUndo = new LinkedHashSet<>();
					
					Iterator<UnitaOrganizzativaRel> itUnitaOrganizzativeRelLivello2 = unitaOrganizzativeRelLivello2.iterator();
					while (itUnitaOrganizzativeRelLivello2.hasNext()) {
						UnitaOrganizzativaRel unitaOrganizzativaRelLivello2 = itUnitaOrganizzativeRelLivello2.next();

						UnitaOrganizzativa unitaOrganizzativaLivello2 = unitaOrganizzativaRelLivello2.getUnitaOrganizzativaLivello2();
						unitaOrganizzativaLivello2.setCodiceDipartimentoGestionale(unitaOrganizzativaPrevious.getCodiceDipartimentoGestionale());
						
						UnitaOrganizzativaRel unitaOrganizzativaRelUndo = new UnitaOrganizzativaRel();
						unitaOrganizzativaRelUndo.setKey(unitaOrganizzativaRelLivello2.getKey());
						unitaOrganizzativaRelUndo.setUnitaOrganizzativaLivello1(unitaOrganizzativaUndo);
						unitaOrganizzativaRelUndo.setUnitaOrganizzativaLivello2(unitaOrganizzativaLivello2);
						unitaOrganizzativaRelUndo.setDataModifica(unitaOrganizzativaPrevious.getDataModifica());
						unitaOrganizzativaRelUndo.setUtenteModifica(unitaOrganizzativaPrevious.getUtenteModifica());
						unitaOrganizzativaRelUndo.setDataInserimento(unitaOrganizzativaPrevious.getDataModifica());
						unitaOrganizzativaRelUndo.setUtenteInserimento(unitaOrganizzativaPrevious.getUtenteModifica());
						
						unitaOrganizzativeRelUndo.add(unitaOrganizzativaRelUndo);
					}
					
					unitaOrganizzativaUndo.setUnitaOrganizzativeLivello2(unitaOrganizzativeRelUndo);
				}
				
				unitaOrganizzativaUndo.setUnitaOrganizzativaRel(null);
			} else if (!StringUtils.equals(unitaOrganizzativa.getTipologiaStruttura().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_COMPLESSA)) {
				UnitaOrganizzativaRel unitaOrganizzativaRelPrevious = unitaOrganizzativaPrevious.getUnitaOrganizzativaRel();
				if (Objects.nonNull(unitaOrganizzativaRelPrevious)) {
					String codiceUnitaOrganizzativaPrevious = unitaOrganizzativaRelPrevious.getUnitaOrganizzativaLivello1().getCodice();
					String codicePresidioSourcePrevious = unitaOrganizzativaRelPrevious.getUnitaOrganizzativaLivello1().getPresidioSource().getCodice();
					
					UnitaOrganizzativa unitaOrganizzativaLivello1 = unitaOrganizzativaDao.getUnitaOrganizzativaByNaturalId(unitaOrganizzativa.getPianoOrganizzativo().getKey(), codiceUnitaOrganizzativaPrevious, codicePresidioSourcePrevious);
					
					UnitaOrganizzativaRel unitaOrganizzativaRelUndo = new UnitaOrganizzativaRel();
					unitaOrganizzativaRelUndo.setKey(unitaOrganizzativa.getUnitaOrganizzativaRel().getKey());
					unitaOrganizzativaRelUndo.setUnitaOrganizzativaLivello1(unitaOrganizzativaLivello1);
					unitaOrganizzativaRelUndo.setUnitaOrganizzativaLivello2(unitaOrganizzativaUndo);
					unitaOrganizzativaRelUndo.setDataModifica(unitaOrganizzativaPrevious.getDataModifica());
					unitaOrganizzativaRelUndo.setUtenteModifica(unitaOrganizzativaPrevious.getUtenteModifica());
					unitaOrganizzativaRelUndo.setDataInserimento(unitaOrganizzativaPrevious.getDataModifica());
					unitaOrganizzativaRelUndo.setUtenteInserimento(unitaOrganizzativaPrevious.getUtenteModifica());
					
					unitaOrganizzativaUndo.setUnitaOrganizzativaRel(unitaOrganizzativaRelUndo);
					unitaOrganizzativaUndo.setUnitaOrganizzativeLivello2(new LinkedHashSet<>());
				}
			} 
			
			Set<UnitaOrganizzativaFunzione> unitaOrganizzativaFunzioniPrevious = unitaOrganizzativaPrevious.getUnitaOrganizzativaFunzioni();
			if (CollectionUtils.isNotEmpty(unitaOrganizzativaFunzioniPrevious)) {
				Set<UnitaOrganizzativaFunzione> unitaOrganizzativaFunzioniUndo = new LinkedHashSet<>();
				
				Iterator<UnitaOrganizzativaFunzione> itUnitaOrganizzativaFunzioniPrevious = unitaOrganizzativaFunzioniPrevious.iterator();
				while (itUnitaOrganizzativaFunzioniPrevious.hasNext()) {
					UnitaOrganizzativaFunzione unitaOrganizzativaFunzionePrevious = itUnitaOrganizzativaFunzioniPrevious.next();
					FunzioneSource funzioneSourcePrevious = unitaOrganizzativaFunzionePrevious.getFunzioneSource();
					
					UnitaOrganizzativaFunzione unitaOrganizzativaFunzione = unitaOrganizzativaFunzioneDao.getUnitaOrganizzativaFunzioneByNaturalId(unitaOrganizzativa.getKey(), funzioneSourcePrevious.getCodice());
					
					UnitaOrganizzativaFunzione unitaOrganizzativaFunzioneUndo = new UnitaOrganizzativaFunzione();
					if (Objects.isNull(unitaOrganizzativaFunzione)) unitaOrganizzativaFunzioneUndo.setKey(UUID.randomUUID().toString());
					else unitaOrganizzativaFunzioneUndo.setKey(unitaOrganizzativaFunzione.getKey());
					unitaOrganizzativaFunzioneUndo.setUnitaOrganizzativa(unitaOrganizzativaUndo);
					unitaOrganizzativaFunzioneUndo.setFunzioneSource(funzioneSourcePrevious);
					unitaOrganizzativaFunzioneUndo.setDataModifica(unitaOrganizzativaPrevious.getDataModifica());
					unitaOrganizzativaFunzioneUndo.setUtenteModifica(unitaOrganizzativaPrevious.getUtenteModifica());
					unitaOrganizzativaFunzioneUndo.setDataInserimento(unitaOrganizzativaPrevious.getDataModifica());
					unitaOrganizzativaFunzioneUndo.setUtenteInserimento(unitaOrganizzativaPrevious.getUtenteModifica());
					
					unitaOrganizzativaFunzioniUndo.add(unitaOrganizzativaFunzioneUndo);
				}
				
				unitaOrganizzativaUndo.setUnitaOrganizzativaFunzioni(unitaOrganizzativaFunzioniUndo);
			}
			
			unitaOrganizzativaDao.modify(unitaOrganizzativaUndo);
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
	public void copy(UnitaOrganizzativaDto unitaOrganizzativaDto) throws ApplicationException, ServiceException, DaoException {
		try {
			String key = unitaOrganizzativaDto.getKey();
			
			UnitaOrganizzativa unitaOrganizzativa = unitaOrganizzativaDao.getUnitaOrganizzativaByKey(key);
			String keyPianoOrganizzativo = unitaOrganizzativa.getPianoOrganizzativo().getKey();
			PresidioSource presidioSource = unitaOrganizzativa.getPresidioSource();
			UnitaOrganizzativaSource unitaOrganizzativaSource = unitaOrganizzativa.getUnitaOrganizzativaSource();
			
			String progressivo = unitaOrganizzativaDao.generateProgressivo(keyPianoOrganizzativo, unitaOrganizzativa.getPresidioSource().getCodice(), unitaOrganizzativaSource.getCodice());
			String codice = StringUtils.join(unitaOrganizzativaSource.getCodice(), progressivo);
			
			Config configAzioneDaAttivare = configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE);
			
			Azione azione = new Azione();
			azione.setKey(configAzioneDaAttivare.getCodiceRiferimento());
			azione.setConfig(configAzioneDaAttivare);
			
			UnitaOrganizzativa unitaOrganizzativaUndo = new UnitaOrganizzativa();
			unitaOrganizzativaUndo.setKey(UUID.randomUUID().toString());
			unitaOrganizzativaUndo.setPianoOrganizzativo(unitaOrganizzativa.getPianoOrganizzativo());
			unitaOrganizzativaUndo.setCodiceDipartimentoGestionale(unitaOrganizzativa.getCodiceDipartimentoGestionale());
			unitaOrganizzativaUndo.setPresidioSource(presidioSource);
			unitaOrganizzativaUndo.setUnitaOrganizzativaSource(unitaOrganizzativaSource);
			unitaOrganizzativaUndo.setCodice(codice);
			unitaOrganizzativaUndo.setDescrizione(unitaOrganizzativa.getDescrizione());
			unitaOrganizzativaUndo.setProgressivo(Integer.valueOf(progressivo));
			unitaOrganizzativaUndo.setTipologiaStruttura(unitaOrganizzativa.getTipologiaStruttura());
			unitaOrganizzativaUndo.setIncarico(unitaOrganizzativa.getIncarico());
			unitaOrganizzativaUndo.setFlagStaff(unitaOrganizzativa.getFlagStaff());
			unitaOrganizzativaUndo.setArea(unitaOrganizzativa.getArea());
			unitaOrganizzativaUndo.setFlagFunzione(unitaOrganizzativa.getFlagFunzione());
			unitaOrganizzativaUndo.setAzione(azione);
			unitaOrganizzativaUndo.setCompetenza(unitaOrganizzativa.getCompetenza());
			unitaOrganizzativaUndo.setNota(unitaOrganizzativa.getNota());
			unitaOrganizzativaUndo.setDataAttuazione(null);
			unitaOrganizzativaUndo.setFlagApprovazioneDataAttuazione(GenericConstants.FLAG_Y);
			unitaOrganizzativaUndo.setDataTermine(null);
			unitaOrganizzativaUndo.setFlagApprovazioneDataTermine(null);
			unitaOrganizzativaUndo.setCategoria(unitaOrganizzativa.getCategoria());
			unitaOrganizzativaUndo.setDataInserimento(unitaOrganizzativa.getDataInserimento());
			unitaOrganizzativaUndo.setUtenteInserimento(unitaOrganizzativa.getUtenteInserimento());
			
			String codiceTipologiaStrutturaTrascodificato = unitaOrganizzativa.getTipologiaStruttura().getConfig().getCodice();
			if (StringUtils.equals(codiceTipologiaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_SEMPLICE) || StringUtils.equals(codiceTipologiaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_SEMPLICE_DISTRETTUALE) || StringUtils.equals(codiceTipologiaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_ARTICOLAZIONI)) {
				UnitaOrganizzativa unitaOrganizzativaLivello1 = unitaOrganizzativa.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1();
				if (Objects.nonNull(unitaOrganizzativaLivello1) && StringUtils.isNotEmpty(unitaOrganizzativaLivello1.getKey())) {
					UnitaOrganizzativaRel unitaOrganizzativaRelDuplicate = new UnitaOrganizzativaRel();
					unitaOrganizzativaRelDuplicate.setKey(UUID.randomUUID().toString());
					unitaOrganizzativaRelDuplicate.setUnitaOrganizzativaLivello1(unitaOrganizzativaLivello1);
					unitaOrganizzativaRelDuplicate.setUnitaOrganizzativaLivello2(unitaOrganizzativaUndo);
					unitaOrganizzativaRelDuplicate.setDataInserimento(unitaOrganizzativa.getDataInserimento());
					unitaOrganizzativaRelDuplicate.setUtenteInserimento(unitaOrganizzativa.getUtenteInserimento());
					
					unitaOrganizzativaUndo.setUnitaOrganizzativaRel(unitaOrganizzativaRelDuplicate);
				}
			}
			
			if (CollectionUtils.isNotEmpty(unitaOrganizzativa.getUnitaOrganizzativaFunzioni())) {
				Set<UnitaOrganizzativaFunzione> unitaOrganizzativaFunzioniDuplicate = new LinkedHashSet<>();
				
				Iterator<UnitaOrganizzativaFunzione> itUnitaOrganizzativaFunzioni = unitaOrganizzativa.getUnitaOrganizzativaFunzioni().iterator();
				while (itUnitaOrganizzativaFunzioni.hasNext()) {
					UnitaOrganizzativaFunzione unitaOrganizzativaFunzione = itUnitaOrganizzativaFunzioni.next();
					
					UnitaOrganizzativaFunzione unitaOrganizzativaFunzioneDuplicate = new UnitaOrganizzativaFunzione();
					unitaOrganizzativaFunzioneDuplicate.setKey(UUID.randomUUID().toString());
					unitaOrganizzativaFunzioneDuplicate.setUnitaOrganizzativa(unitaOrganizzativaUndo);
					unitaOrganizzativaFunzioneDuplicate.setFunzioneSource(unitaOrganizzativaFunzione.getFunzioneSource());
					unitaOrganizzativaFunzioneDuplicate.setDataInserimento(unitaOrganizzativa.getDataInserimento());
					unitaOrganizzativaFunzioneDuplicate.setUtenteInserimento(unitaOrganizzativaDto.getUtenteInserimento());
					
					unitaOrganizzativaFunzioniDuplicate.add(unitaOrganizzativaFunzioneDuplicate);
				}
				
				unitaOrganizzativaUndo.setUnitaOrganizzativaFunzioni(unitaOrganizzativaFunzioniDuplicate);
			}
			
			unitaOrganizzativaDao.insert(unitaOrganizzativaUndo);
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
	public void insert(UnitaOrganizzativaDto unitaOrganizzativaDto) throws ApplicationException, ServiceException, DaoException {
		try {
			UnitaOrganizzativa unitaOrganizzativa = mapper.map(unitaOrganizzativaDto, UnitaOrganizzativa.class);
			unitaOrganizzativa.setCodiceDipartimentoGestionale(unitaOrganizzativaDto.getDipartimentoGestionale().getCodice());
			
			PresidioSource presidioSource = presidioSourceDao.getPresidioByNaturalId(unitaOrganizzativaDto.getPresidioSource().getCodice(), unitaOrganizzativaDto.getPianoOrganizzativo().getEnte().getCodice(), new Timestamp(System.currentTimeMillis()));
			unitaOrganizzativa.setPresidioSource(presidioSource);
			
			UnitaOrganizzativaSource unitaOrganizzativaSource = unitaOrganizzativaSourceDao.getUnitaOrganizzativaByNaturalId(unitaOrganizzativaDto.getUnitaOrganizzativaSource().getCodice(), unitaOrganizzativaDto.getPianoOrganizzativo().getEnte().getTipologiaEnte().getCodice(), new Timestamp(System.currentTimeMillis()));
			unitaOrganizzativa.setUnitaOrganizzativaSource(unitaOrganizzativaSource);
			
			String codiceTipologiaStrutturaTrascodificato = unitaOrganizzativaDto.getTipologiaStruttura().getConfig().getCodice();
			if (ConfigConstants.CONFIG_STRUTTURE_SEMPLICI.contains(codiceTipologiaStrutturaTrascodificato) && Objects.nonNull(unitaOrganizzativaDto.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1()) && StringUtils.isNotEmpty(unitaOrganizzativaDto.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1().getKey())) {
				UnitaOrganizzativa unitaOrganizzativaLivello1 = unitaOrganizzativaDao.getUnitaOrganizzativaByKey(unitaOrganizzativaDto.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1().getKey());
				
				UnitaOrganizzativaRel unitaOrganizzativaRel = new UnitaOrganizzativaRel();
				unitaOrganizzativaRel.setKey(UUID.randomUUID().toString());
				unitaOrganizzativaRel.setUnitaOrganizzativaLivello1(unitaOrganizzativaLivello1);
				unitaOrganizzativaRel.setUnitaOrganizzativaLivello2(unitaOrganizzativa);
				unitaOrganizzativaRel.setDataInserimento(unitaOrganizzativaDto.getDataInserimento());
				unitaOrganizzativaRel.setUtenteInserimento(unitaOrganizzativaDto.getUtenteInserimento());
				
				unitaOrganizzativa.setUnitaOrganizzativaRel(unitaOrganizzativaRel);
			} else {
				unitaOrganizzativa.setUnitaOrganizzativaRel(null);
			}
			
			if (CollectionUtils.isNotEmpty(unitaOrganizzativa.getUnitaOrganizzativaFunzioni())) {
				Iterator<UnitaOrganizzativaFunzione> itUnitaOrganizzativaFunzioni = unitaOrganizzativa.getUnitaOrganizzativaFunzioni().iterator();
				while (itUnitaOrganizzativaFunzioni.hasNext()) {
					UnitaOrganizzativaFunzione unitaOrganizzativaFunzione = itUnitaOrganizzativaFunzioni.next();
					unitaOrganizzativaFunzione.setKey(UUID.randomUUID().toString());
					unitaOrganizzativaFunzione.setUnitaOrganizzativa(unitaOrganizzativa);
					
					FunzioneSource funzioneSource = funzioneSourceDao.getFunzioneByNaturalId(unitaOrganizzativaFunzione.getFunzioneSource().getCodice(), new Timestamp(System.currentTimeMillis()));
					unitaOrganizzativaFunzione.setFunzioneSource(funzioneSource);
					unitaOrganizzativaFunzione.setDataInserimento(unitaOrganizzativaDto.getDataInserimento());
					unitaOrganizzativaFunzione.setUtenteInserimento(unitaOrganizzativaDto.getUtenteInserimento());
				}
			}
			
			unitaOrganizzativaDao.insert(unitaOrganizzativa);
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
	public void modify(UnitaOrganizzativaDto unitaOrganizzativaDto) throws ApplicationException, ServiceException, DaoException {
		try {
			UnitaOrganizzativa unitaOrganizzativa = mapper.map(unitaOrganizzativaDto, UnitaOrganizzativa.class);
			unitaOrganizzativa.setCodiceDipartimentoGestionale(unitaOrganizzativaDto.getDipartimentoGestionale().getCodice());
			
			UnitaOrganizzativa _unitaOrganizzativa = unitaOrganizzativaDao.getUnitaOrganizzativaByKey(unitaOrganizzativaDto.getKey());
			unitaOrganizzativa.setPresidioSource(_unitaOrganizzativa.getPresidioSource());
			unitaOrganizzativa.setUnitaOrganizzativaSource(_unitaOrganizzativa.getUnitaOrganizzativaSource());
			
			String codiceTipologiaStrutturaTrascodificato = unitaOrganizzativaDto.getTipologiaStruttura().getConfig().getCodice();
			if (ConfigConstants.CONFIG_STRUTTURE_SEMPLICI.contains(codiceTipologiaStrutturaTrascodificato) && Objects.nonNull(unitaOrganizzativaDto.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1()) && StringUtils.isNotEmpty(unitaOrganizzativaDto.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1().getKey())) {
				UnitaOrganizzativa unitaOrganizzativaLivello1 = unitaOrganizzativaDao.getUnitaOrganizzativaByKey(unitaOrganizzativaDto.getUnitaOrganizzativaRel().getUnitaOrganizzativaLivello1().getKey());
				
				UnitaOrganizzativaRel unitaOrganizzativaRel = new UnitaOrganizzativaRel();
				unitaOrganizzativaRel.setKey(UUID.randomUUID().toString());
				unitaOrganizzativaRel.setUnitaOrganizzativaLivello1(unitaOrganizzativaLivello1);
				unitaOrganizzativaRel.setUnitaOrganizzativaLivello2(unitaOrganizzativa);
				unitaOrganizzativaRel.setDataModifica(unitaOrganizzativaDto.getDataModifica());
				unitaOrganizzativaRel.setUtenteModifica(unitaOrganizzativaDto.getUtenteModifica());
				unitaOrganizzativaRel.setDataInserimento(unitaOrganizzativaDto.getDataModifica());
				unitaOrganizzativaRel.setUtenteInserimento(unitaOrganizzativaDto.getUtenteModifica());
				
				unitaOrganizzativa.setUnitaOrganizzativaRel(unitaOrganizzativaRel);
			} else {
				Set<UnitaOrganizzativaRel> unitaOrganizzativeLivello2 = unitaOrganizzativaRelDao.getUnitaOrganizzativeLivello2ByUnitaOrganizzativaLivello1(unitaOrganizzativaDto.getKey());
				unitaOrganizzativa.setUnitaOrganizzativeLivello2(unitaOrganizzativeLivello2);
				unitaOrganizzativa.setUnitaOrganizzativaRel(null);
			}
			
			if (CollectionUtils.isNotEmpty(unitaOrganizzativa.getUnitaOrganizzativaFunzioni())) {
				Iterator<UnitaOrganizzativaFunzione> itUnitaOrganizzativaFunzioni = unitaOrganizzativa.getUnitaOrganizzativaFunzioni().iterator();
				while (itUnitaOrganizzativaFunzioni.hasNext()) {
					UnitaOrganizzativaFunzione unitaOrganizzativaFunzione = itUnitaOrganizzativaFunzioni.next();
					
					if (Objects.nonNull(unitaOrganizzativaFunzione)) {
						UnitaOrganizzativaFunzione unitaOrganizzativaFunzionePresente = unitaOrganizzativaFunzioneDao.getUnitaOrganizzativaFunzioneByNaturalId(unitaOrganizzativa.getKey(), unitaOrganizzativaFunzione.getFunzioneSource().getCodice());
						if (Objects.nonNull(unitaOrganizzativaFunzionePresente)) unitaOrganizzativaFunzione.setKey(unitaOrganizzativaFunzionePresente.getKey());
						else unitaOrganizzativaFunzione.setKey(UUID.randomUUID().toString());
						unitaOrganizzativaFunzione.setUnitaOrganizzativa(unitaOrganizzativa);
						
						FunzioneSource funzioneSource = funzioneSourceDao.getFunzioneByNaturalId(unitaOrganizzativaFunzione.getFunzioneSource().getCodice(), _unitaOrganizzativa.getDataInserimento());
						unitaOrganizzativaFunzione.setFunzioneSource(funzioneSource);
						unitaOrganizzativaFunzione.setDataModifica(unitaOrganizzativaDto.getDataModifica());
						unitaOrganizzativaFunzione.setUtenteModifica(unitaOrganizzativaDto.getUtenteModifica());
						unitaOrganizzativaFunzione.setDataInserimento(unitaOrganizzativaDto.getDataModifica());
						unitaOrganizzativaFunzione.setUtenteInserimento(unitaOrganizzativaDto.getUtenteModifica());
					} else {
						unitaOrganizzativa.getUnitaOrganizzativaFunzioni().remove(unitaOrganizzativaFunzione);
					}
				}
			}

			String codiceAzioneTrascodificato = configDao.getConfigByCodiceRiferimento(unitaOrganizzativa.getAzione().getKey()).getCodice();
			if ((StringUtils.equals(codiceAzioneTrascodificato, ConfigConstants.CONFIG_CODICE_AZIONE_MANTENERE) || StringUtils.equals(codiceAzioneTrascodificato, ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_AFFERENZA)) && StringUtils.equals(codiceTipologiaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_COMPLESSA)) {
				unitaOrganizzativaDao.changeUnitaOrganizzativaLivello2ByUnitaOrganizzativaLivello1(unitaOrganizzativaDto.getKey(), unitaOrganizzativaDto.getDipartimentoGestionale().getCodice(), unitaOrganizzativaDto.getUtenteModifica());
			}
			
			unitaOrganizzativaDao.modify(unitaOrganizzativa);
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
	public void delete(UnitaOrganizzativaDto unitaOrganizzativaDto) throws ApplicationException, ServiceException, DaoException {
		try {
			UnitaOrganizzativa unitaOrganizzativa = unitaOrganizzativaDao.getUnitaOrganizzativaByKey(unitaOrganizzativaDto.getKey());
			unitaOrganizzativaDao.delete(unitaOrganizzativa);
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