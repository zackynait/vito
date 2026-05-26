package it.ariaspa.poas.model.dao.impl;

import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.PersistenceException;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaDelete;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.dao.ISessionDao;
import it.ariaspa.poas.model.generals.fields.SessionField;

@Repository
public class SessionDao extends GenericDao implements ISessionDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<String> getUsernames() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<String> criteriaQuery = criteriaBuilder.createQuery(String.class);

			Root<it.ariaspa.poas.model.entities.Session> root_Session = criteriaQuery.from(it.ariaspa.poas.model.entities.Session.class);
			criteriaQuery.select(root_Session.get(SessionField.FIELD_USERNAME));

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<it.ariaspa.poas.model.entities.Session> getSessions() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<it.ariaspa.poas.model.entities.Session> criteriaQuery = criteriaBuilder.createQuery(it.ariaspa.poas.model.entities.Session.class);

			Root<it.ariaspa.poas.model.entities.Session> root_Session = criteriaQuery.from(it.ariaspa.poas.model.entities.Session.class);
			criteriaQuery.select(root_Session);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<it.ariaspa.poas.model.entities.Session> getSessionsByUsername(String username) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<it.ariaspa.poas.model.entities.Session> criteriaQuery = criteriaBuilder.createQuery(it.ariaspa.poas.model.entities.Session.class);

			Root<it.ariaspa.poas.model.entities.Session> root_Session = criteriaQuery.from(it.ariaspa.poas.model.entities.Session.class);
			criteriaQuery.where(
				criteriaBuilder.and(criteriaBuilder.equal(root_Session.get(SessionField.FIELD_USERNAME), username))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public it.ariaspa.poas.model.entities.Session getSessionByNaturalId(String codice) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<it.ariaspa.poas.model.entities.Session> criteriaQuery = criteriaBuilder.createQuery(it.ariaspa.poas.model.entities.Session.class);

			Root<it.ariaspa.poas.model.entities.Session> root_Session = criteriaQuery.from(it.ariaspa.poas.model.entities.Session.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Session.get(SessionField.FIELD_CODICE), codice)
			);

			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (NoResultException exception) {
			logger.warn(exception.getMessage());
			return null;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void deleteByNaturalId(String codice) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaDelete<it.ariaspa.poas.model.entities.Session> criteriaDelete = criteriaBuilder.createCriteriaDelete(it.ariaspa.poas.model.entities.Session.class);

			Root<it.ariaspa.poas.model.entities.Session> root_Session = criteriaDelete.from(it.ariaspa.poas.model.entities.Session.class);
			criteriaDelete.where(
				criteriaBuilder.equal(root_Session.get(SessionField.FIELD_CODICE), codice)
			);

			session.createQuery(criteriaDelete).executeUpdate();
		} catch (PersistenceException exception) {
			logger.warn(exception.getMessage());
			throw new ApplicationException(exception.getMessage());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void insert(it.ariaspa.poas.model.entities.Session _session) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.save(_session);
			session.flush();
			session.clear();
		} catch (PersistenceException exception) {
			logger.warn(exception.getMessage());
			throw new ApplicationException(exception.getMessage());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void update(it.ariaspa.poas.model.entities.Session _session) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.merge(_session);
			session.flush();
			session.clear();
		} catch (PersistenceException exception) {
			logger.warn(exception.getMessage());
			throw new ApplicationException(exception.getMessage());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void delete(it.ariaspa.poas.model.entities.Session _session) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.remove(_session);
			session.flush();
			session.clear();
		} catch (PersistenceException exception) {
			logger.warn(exception.getMessage());
			throw new ApplicationException(exception.getMessage());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}