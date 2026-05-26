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
import it.ariaspa.poas.model.dao.ICoperturaDipartimentoViewDao;
import it.ariaspa.poas.model.entities.CoperturaDipartimentoView;
import it.ariaspa.poas.spring.dto.CoperturaDipartimentoViewDto;
import it.ariaspa.poas.spring.services.ICoperturaDipartimentoViewService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class CoperturaDipartimentoViewService implements ICoperturaDipartimentoViewService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private ICoperturaDipartimentoViewDao coperturaDipartimentoViewDao;
	
	@Override
	public Long getCopertureCountByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyTipologiaCoperturaFilter, String flagTipologiaCoperturaFilter, String keyCopertura) throws ApplicationException, ServiceException, DaoException {
		try {
			return coperturaDipartimentoViewDao.getCopertureCountByFiltri(codiceFilter, descrizioneFilter, keyDirezioneFilter, keyTipologiaCoperturaFilter, flagTipologiaCoperturaFilter, keyCopertura);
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
	public Set<CoperturaDipartimentoViewDto> getCopertureByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyTipologiaCoperturaFilter, String flagTipologiaCoperturaFilter, String keyCopertura, Long currentPage) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<CoperturaDipartimentoViewDto> copertureDipartimentiViewDto = new LinkedHashSet<>();
			
			Set<CoperturaDipartimentoView> copertureDipartimentiView = coperturaDipartimentoViewDao.getCopertureByFiltri(codiceFilter, descrizioneFilter, keyDirezioneFilter, keyTipologiaCoperturaFilter, flagTipologiaCoperturaFilter, keyCopertura, currentPage);
			if (Objects.nonNull(copertureDipartimentiView)) {
				Iterator<CoperturaDipartimentoView> itCopertureDipartimentiView = copertureDipartimentiView.iterator();
				while (itCopertureDipartimentiView.hasNext()) {
					CoperturaDipartimentoView coperturaDipartimentoView = itCopertureDipartimentiView.next();
					
					CoperturaDipartimentoViewDto coperturaDipartimentoViewDto = mapper.map(coperturaDipartimentoView, CoperturaDipartimentoViewDto.class);
					coperturaDipartimentoViewDto.setFlagTipologiaCoperturaAttiva((DateUtils.truncate(coperturaDipartimentoView.getRilevazionePianoOrganizzativo().getDataScadenza(), Calendar.DATE).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(coperturaDipartimentoView.getRilevazionePianoOrganizzativo().getDataScadenza(), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) && StringUtils.equals(coperturaDipartimentoView.getRilevazionePianoOrganizzativo().getStatoRilevazione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_STATO_RILEVAZIONE_NON_COMPLETO) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
					
					copertureDipartimentiViewDto.add(coperturaDipartimentoViewDto);
				}
			}
			
			return copertureDipartimentiViewDto;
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