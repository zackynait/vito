package it.ariaspa.poas.spring.services.impl;

import java.sql.Timestamp;
import java.util.Objects;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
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
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.IConfigDao;
import it.ariaspa.poas.model.dao.ICoperturaUnitaOrganizzativaDao;
import it.ariaspa.poas.model.dao.ITipologiaCoperturaRelDao;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.entities.CoperturaUnitaOrganizzativa;
import it.ariaspa.poas.model.entities.PresidioSource;
import it.ariaspa.poas.model.entities.TipologiaCopertura;
import it.ariaspa.poas.model.entities.TipologiaCoperturaRel;
import it.ariaspa.poas.model.entities.TipologiaStruttura;
import it.ariaspa.poas.spring.dto.CoperturaUnitaOrganizzativaDto;
import it.ariaspa.poas.spring.dto.PresidioSourceDto;
import it.ariaspa.poas.spring.dto.TipologiaCoperturaDto;
import it.ariaspa.poas.spring.dto.TipologiaStrutturaDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.ICoperturaUnitaOrganizzativaService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class CoperturaUnitaOrganizzativaService implements ICoperturaUnitaOrganizzativaService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IConfigDao configDao;
	@Autowired
	private ITipologiaCoperturaRelDao tipologiaCoperturaRelDao;
	@Autowired
	private ICoperturaUnitaOrganizzativaDao coperturaUnitaOrganizzativaDao;
	
	@Override
	public CoperturaUnitaOrganizzativaDto getCoperturaUnitaOrganizzativaByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			CoperturaUnitaOrganizzativa coperturaUnitaOrganizzativa = coperturaUnitaOrganizzativaDao.getCoperturaByKey(key);
			
			CoperturaUnitaOrganizzativaDto coperturaUnitaOrganizzativaDto = null;
			if (Objects.nonNull(coperturaUnitaOrganizzativa)) {
				coperturaUnitaOrganizzativaDto = mapper.map(coperturaUnitaOrganizzativa, CoperturaUnitaOrganizzativaDto.class);
				coperturaUnitaOrganizzativaDto.setCodiceDipartimentoGestionale(coperturaUnitaOrganizzativa.getUnitaOrganizzativa().getCodiceDipartimentoGestionale());
				coperturaUnitaOrganizzativaDto.setCodice(coperturaUnitaOrganizzativa.getUnitaOrganizzativa().getCodice());
				coperturaUnitaOrganizzativaDto.setDescrizione(coperturaUnitaOrganizzativa.getUnitaOrganizzativa().getDescrizione());
				
				if (Objects.nonNull(coperturaUnitaOrganizzativa.getTipologiaCopertura())) {
					String keyTipologiaCopertura = coperturaUnitaOrganizzativa.getTipologiaCopertura().getKey();
					Config configCategoriaMonitoraggioDipartimenti = configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_CATEGORIA_MONITORAGGIO_STRUTTURE);
					String dataRilevazione = coperturaUnitaOrganizzativaDto.getRilevazionePianoOrganizzativo().getRilevazione().getDataRilevazione();
					
					TipologiaCoperturaRel tipologiaCoperturaRel = tipologiaCoperturaRelDao.getTipologiaCoperturaByNaturalId(keyTipologiaCopertura, configCategoriaMonitoraggioDipartimenti.getCodiceRiferimento(), dataRilevazione);
					coperturaUnitaOrganizzativaDto.getTipologiaCopertura().setFlagTitolareAttivo(tipologiaCoperturaRel.getFlagTitolareAttivo());
				}
				
				PresidioSource presidioSource = coperturaUnitaOrganizzativa.getUnitaOrganizzativa().getPresidioSource();
				if (Objects.nonNull(presidioSource)) {
					PresidioSourceDto presidioSourceDto = mapper.map(presidioSource, PresidioSourceDto.class);
					coperturaUnitaOrganizzativaDto.setPresidioSource(presidioSourceDto);
				}
				
				TipologiaStruttura tipologiaStruttura = coperturaUnitaOrganizzativa.getUnitaOrganizzativa().getTipologiaStruttura();
				if (Objects.nonNull(tipologiaStruttura)) {
					TipologiaStrutturaDto tipologiaStrutturaDto = mapper.map(tipologiaStruttura, TipologiaStrutturaDto.class);
					coperturaUnitaOrganizzativaDto.setTipologiaStruttura(tipologiaStrutturaDto);
				}
				
				if (Objects.nonNull(coperturaUnitaOrganizzativa.getUnitaOrganizzativa().getDataAttuazione()))
					coperturaUnitaOrganizzativaDto.setDataAttuazione(DateFormatUtils.format(coperturaUnitaOrganizzativa.getUnitaOrganizzativa().getDataAttuazione(), GenericConstants.FORMAT_DATE_DEFAULT));
				if (Objects.nonNull(coperturaUnitaOrganizzativa.getUnitaOrganizzativa().getDataTermine()))
					coperturaUnitaOrganizzativaDto.setDataTermine(DateFormatUtils.format(coperturaUnitaOrganizzativa.getUnitaOrganizzativa().getDataTermine(), GenericConstants.FORMAT_DATE_DEFAULT));
			}
			
			return coperturaUnitaOrganizzativaDto;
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
	public void modify(CoperturaUnitaOrganizzativaDto coperturaUnitaOrganizzativaDto) throws ApplicationException, ServiceException, DaoException {
		try {
			UtenteViewDto utenteViewDto = (UtenteViewDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			TipologiaCoperturaDto tipologiaCoperturaDto = coperturaUnitaOrganizzativaDto.getTipologiaCopertura();
			TipologiaCopertura tipologiaCopertura = mapper.map(tipologiaCoperturaDto, TipologiaCopertura.class);
			
			CoperturaUnitaOrganizzativa coperturaUnitaOrganizzativa = coperturaUnitaOrganizzativaDao.getCoperturaByKey(coperturaUnitaOrganizzativaDto.getKey());
			coperturaUnitaOrganizzativa.setTipologiaCopertura(tipologiaCopertura);
			coperturaUnitaOrganizzativa.setNominativoTitolare(coperturaUnitaOrganizzativaDto.getNominativoTitolare());
			coperturaUnitaOrganizzativa.setCodiceFiscaleTitolare(coperturaUnitaOrganizzativaDto.getCodiceFiscaleTitolare());
			coperturaUnitaOrganizzativa.setDataModifica(new Timestamp(System.currentTimeMillis()));
			coperturaUnitaOrganizzativa.setUtenteModifica(utenteViewDto.getUsername());

			coperturaUnitaOrganizzativaDao.modify(coperturaUnitaOrganizzativa);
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