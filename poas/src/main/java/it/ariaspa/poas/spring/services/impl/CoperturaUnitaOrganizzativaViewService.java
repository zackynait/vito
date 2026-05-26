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
import it.ariaspa.poas.model.dao.ICoperturaUnitaOrganizzativaViewDao;
import it.ariaspa.poas.model.entities.CoperturaUnitaOrganizzativaView;
import it.ariaspa.poas.spring.dto.CoperturaUnitaOrganizzativaViewDto;
import it.ariaspa.poas.spring.services.ICoperturaUnitaOrganizzativaViewService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class CoperturaUnitaOrganizzativaViewService implements ICoperturaUnitaOrganizzativaViewService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private ICoperturaUnitaOrganizzativaViewDao coperturaUnitaOrganizzativaViewDao;
	
	@Override
	public Long getCopertureCountByFiltri(String codiceDipartimentoGestionaleFilter, String codiceFilter, String descrizioneFilter, String keyTipologiaStrutturaFilter, String keyTipologiaCoperturaFilter, String flagTipologiaCoperturaFilter, String keyCopertura) throws ApplicationException, ServiceException, DaoException {
		try {
			return coperturaUnitaOrganizzativaViewDao.getCopertureCountByFiltri(codiceDipartimentoGestionaleFilter, codiceFilter, descrizioneFilter, keyTipologiaStrutturaFilter, keyTipologiaCoperturaFilter, flagTipologiaCoperturaFilter, keyCopertura);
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
	public Set<CoperturaUnitaOrganizzativaViewDto> getCopertureByFiltri(String codiceDipartimentoGestionaleFilter, String codiceFilter, String descrizioneFilter, String keyTipologiaStrutturaFilter, String keyTipologiaCoperturaFilter, String flagTipologiaCoperturaFilter, String keyCopertura, Long currentPage) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<CoperturaUnitaOrganizzativaViewDto> copertureUnitaOrganizzativeViewDto = new LinkedHashSet<>();
			
			Set<CoperturaUnitaOrganizzativaView> copertureUnitaOrganizzativeView = coperturaUnitaOrganizzativaViewDao.getCopertureByFiltri(codiceDipartimentoGestionaleFilter, codiceFilter, descrizioneFilter, keyTipologiaStrutturaFilter, keyTipologiaCoperturaFilter, flagTipologiaCoperturaFilter, keyCopertura, currentPage);
			if (Objects.nonNull(copertureUnitaOrganizzativeView)) {
				Iterator<CoperturaUnitaOrganizzativaView> itCopertureUnitaOrganizzativeView = copertureUnitaOrganizzativeView.iterator();
				while (itCopertureUnitaOrganizzativeView.hasNext()) {
					CoperturaUnitaOrganizzativaView coperturaUnitaOrganizzativaView = itCopertureUnitaOrganizzativeView.next();
					
					CoperturaUnitaOrganizzativaViewDto coperturaUnitaOrganizzativaViewDto = mapper.map(coperturaUnitaOrganizzativaView, CoperturaUnitaOrganizzativaViewDto.class);
					coperturaUnitaOrganizzativaViewDto.setFlagTipologiaCoperturaAttiva((DateUtils.truncate(coperturaUnitaOrganizzativaView.getRilevazionePianoOrganizzativo().getDataScadenza(), Calendar.DATE).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(coperturaUnitaOrganizzativaView.getRilevazionePianoOrganizzativo().getDataScadenza(), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) && StringUtils.equals(coperturaUnitaOrganizzativaView.getRilevazionePianoOrganizzativo().getStatoRilevazione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_STATO_RILEVAZIONE_NON_COMPLETO) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
					
					copertureUnitaOrganizzativeViewDto.add(coperturaUnitaOrganizzativaViewDto);
				}
			}
			
			return copertureUnitaOrganizzativeViewDto;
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