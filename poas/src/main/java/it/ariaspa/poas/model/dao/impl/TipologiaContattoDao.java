package it.ariaspa.poas.model.dao.impl;

import javax.persistence.NoResultException;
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
import it.ariaspa.poas.model.dao.ITipologiaContattoDao;
import it.ariaspa.poas.model.entities.TipologiaContatto;
import it.ariaspa.poas.model.generals.fields.TipologiaContattoField;

@Repository
public class TipologiaContattoDao extends GenericDao implements ITipologiaContattoDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public TipologiaContatto getTipologiaContattoByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<TipologiaContatto> criteriaQuery = criteriaBuilder.createQuery(TipologiaContatto.class);

			Root<TipologiaContatto> root_TipologiaContatto = criteriaQuery.from(TipologiaContatto.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_TipologiaContatto.get(TipologiaContattoField.FIELD_KEY), key)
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
}