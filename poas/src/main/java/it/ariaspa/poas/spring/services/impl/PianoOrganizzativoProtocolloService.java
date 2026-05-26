package it.ariaspa.poas.spring.services.impl;

import org.apache.commons.lang3.exception.ExceptionUtils;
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
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.IPianoOrganizzativoDao;
import it.ariaspa.poas.model.dao.IPianoOrganizzativoProtocolloDao;
import it.ariaspa.poas.model.dao.impl.ConfigDao;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.entities.PianoOrganizzativoProtocollo;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoProtocolloDto;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoProtocolloService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class PianoOrganizzativoProtocolloService implements IPianoOrganizzativoProtocolloService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private ConfigDao configDao;
	@Autowired
	private IPianoOrganizzativoProtocolloDao pianoOrganizzativoProtocolloDao;
	@Autowired
	private IPianoOrganizzativoDao pianoOrganizzativoDao;
	
	@Override
	public Long getProtocolliByKeyPianoOrgnanizzativoCount(String keyPianoOrgnanizzativo) throws ApplicationException, ServiceException, DaoException {
		try {
			return pianoOrganizzativoProtocolloDao.getProtocolliByKeyPianoOrgnanizzativoCount(keyPianoOrgnanizzativo);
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
	public void insert(PianoOrganizzativoProtocolloDto pianoOrganizzativoProtocolloDto) throws ApplicationException, ServiceException, DaoException {
		try {
			PianoOrganizzativoProtocollo pianoOrganizzativoProtocollo = mapper.map(pianoOrganizzativoProtocolloDto, PianoOrganizzativoProtocollo.class);
			pianoOrganizzativoProtocolloDao.insert(pianoOrganizzativoProtocollo);
			
			String keyPianoOrganizzativo = pianoOrganizzativoProtocollo.getPianoOrganizzativo().getKey();
			String username = pianoOrganizzativoProtocollo.getUtenteEsecutore();
			
			Config configStatoDaApprovare = configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_STATO_DA_APPROVARE);
			pianoOrganizzativoDao.changeStatusPianiOrganizzativi(keyPianoOrganizzativo, configStatoDaApprovare.getCodiceRiferimento(), username);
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