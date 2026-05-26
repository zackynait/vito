package it.ariaspa.poas.model.dao.impl;

import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.apache.commons.lang.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.model.dao.IAvvisoDao;
import it.ariaspa.poas.model.entities.Avviso;
import it.ariaspa.poas.model.generals.fields.AvvisoField;

@Repository
public class AvvisoDao extends GenericDao implements IAvvisoDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Avviso getAvvisoByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Avviso> criteriaQuery = criteriaBuilder.createQuery(Avviso.class);

			Root<Avviso> root_Avviso = criteriaQuery.from(Avviso.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Avviso.get(AvvisoField.FIELD_KEY), key)
			);

			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<Avviso> getAvvisi() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Avviso> criteriaQuery = criteriaBuilder.createQuery(Avviso.class);

			Root<Avviso> root_Avviso = criteriaQuery.from(Avviso.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Avviso.get(AvvisoField.FIELD_FLAG_ATTIVO), GenericConstants.FLAG_Y)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.desc(root_Avviso.get(AvvisoField.FIELD_DATA_INSERIMENTO))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public void insert(Avviso avviso) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.save(avviso);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}		
	}
	
	@Override
	public void modify(Avviso avviso) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			avviso = (Avviso) session.merge(avviso);
			
			session.saveOrUpdate(avviso);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}		
	}
	
	@Override
	public void delete(Avviso avviso) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.remove(avviso);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}		
	}
}