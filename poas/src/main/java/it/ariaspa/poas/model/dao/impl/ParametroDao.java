package it.ariaspa.poas.model.dao.impl;

import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.EntityNotFoundException;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceException;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.model.dao.IParametroDao;
import it.ariaspa.poas.model.entities.Parametro;
import it.ariaspa.poas.model.generals.fields.ParametroField;

@Repository
public class ParametroDao extends GenericDao implements IParametroDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Long getParametriCount() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<Parametro> root_Parametro = criteriaQuery.from(Parametro.class);
			criteriaQuery.select(criteriaBuilder.count(root_Parametro));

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
	public Set<Parametro> getParametri(Long currentPage) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Parametro> criteriaQuery = criteriaBuilder.createQuery(Parametro.class);

			Root<Parametro> root_Parametro = criteriaQuery.from(Parametro.class);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_Parametro.get(ParametroField.FIELD_DESCRIZIONE))
			);

			TypedQuery<Parametro> typedQuery = session.createQuery(criteriaQuery);
			typedQuery.setFirstResult((currentPage.intValue()-1)*Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)).intValue());
			typedQuery.setMaxResults(Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)));

			return new LinkedHashSet<>(typedQuery.getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Parametro getParametroByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Parametro> criteriaQuery = criteriaBuilder.createQuery(Parametro.class);

			Root<Parametro> root_Parametro = criteriaQuery.from(Parametro.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Parametro.get(ParametroField.FIELD_KEY), key)
			);

			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (NoResultException exception) {
			logger.warn(exception.getMessage());
			throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_INFO_RESULT_UNFOUND));
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Parametro getParametroByNaturalId(String codice) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Parametro> criteriaQuery = criteriaBuilder.createQuery(Parametro.class);

			Root<Parametro> root_Parametro = criteriaQuery.from(Parametro.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Parametro.get(ParametroField.FIELD_CODICE), codice)
			);

			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (NoResultException exception) {
			logger.warn(exception.getMessage());
			throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_INFO_RESULT_UNFOUND));
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void modify(Parametro parametro) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.update(parametro);
			session.flush();
			session.clear();
		} catch (PersistenceException exception) {
			logger.warn(exception.getMessage());
			if (exception.getCause() instanceof EntityNotFoundException) {
				throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_ERROR_ENTITY_MALE_UNFOUND, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_PARAMETRO)}));
			} else {
				throw new DaoException(exception.getMessage(), exception.getCause());
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}