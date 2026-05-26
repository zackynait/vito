package it.ariaspa.poas.app.configs;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.session.SessionInformation;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.ISessionDao;
import it.ariaspa.poas.model.dao.IUtenteViewDao;
import it.ariaspa.poas.model.entities.Session;
import it.ariaspa.poas.spring.dto.UtenteViewDto;

@Component
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class ApplicationSessionRegistry implements SessionRegistry {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private ISessionDao sessionDao;
	@Autowired
	private IUtenteViewDao utenteViewDao;
	
	@Override
	public List<Object> getAllPrincipals() {
		try {
			return new ArrayList<>(utenteViewDao.getUtenti());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			return null;
		}
	}

	@Override
	public List<SessionInformation> getAllSessions(Object principal, boolean includeExpiredSessions) {
		List<SessionInformation> sessionsInformation = new ArrayList<>();
		
		try {
			Set<Session> sessions = sessionDao.getSessionsByUsername(((UtenteViewDto) principal).getUsername());
			if (Objects.nonNull(sessions)) {
				Iterator<Session> itSessions = sessions.iterator();
				while (itSessions.hasNext()) {
					Session session = itSessions.next();
					
					if (StringUtils.equals(session.getFlagExpired(), GenericConstants.FLAG_Y)) {
						sessionDao.delete(session);
					} else {
						sessionsInformation.add(new SessionInformation(session.getUsername(), session.getCodice(), session.getDataCreazione()));
					}
				}
			}			
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
		}
		
		return sessionsInformation;
	}

	@Override
	public SessionInformation getSessionInformation(String sessionId) {
		try {
			SessionInformation sessionInformation = null;
			
			Session session = sessionDao.getSessionByNaturalId(sessionId);
			if (session != null) {
				sessionInformation = new SessionInformation(session.getUsername(), session.getCodice(), session.getDataCreazione());
				if (StringUtils.equals(session.getFlagExpired(), GenericConstants.FLAG_Y)) sessionInformation.expireNow();
			}
			
			return sessionInformation;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			return null;
		}
	}
	
	@Override
	public void refreshLastRequest(String sessionId) {
		try {
			Session session = sessionDao.getSessionByNaturalId(sessionId);
			session.setDataCreazione(new Timestamp(System.currentTimeMillis()));
			
			sessionDao.update(session);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
		}
	}
	
	@Override
	public void registerNewSession(String sessionId, Object principal) {
		try {
			Session session = new Session();
			session.setKey(UUID.randomUUID().toString());
			session.setCodice(sessionId);
			session.setUsername(((UtenteViewDto) principal).getUsername());
			session.setDataCreazione(new Timestamp(System.currentTimeMillis()));
			session.setFlagExpired(GenericConstants.FLAG_N);
			
			sessionDao.insert(session);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
		}
	}

	@Override
	public void removeSessionInformation(String sessionId) {
		try {
			Session session = sessionDao.getSessionByNaturalId(sessionId);
			if (Objects.nonNull(session)) {
				session.setDataCreazione(new Timestamp(System.currentTimeMillis()));
				session.setFlagExpired(GenericConstants.FLAG_Y);
				
				sessionDao.update(session);
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
		}
	}
}