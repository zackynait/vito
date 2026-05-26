package it.ariaspa.poas.model.dao.impl;

import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.NoResultException;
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
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.model.dao.IMonitoraggioControlloViewDao;
import it.ariaspa.poas.model.entities.MonitoraggioControlloView;
import it.ariaspa.poas.model.generals.fields.MonitoraggioControlloViewField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;

@Repository
public class MonitoraggioControlloViewDao extends GenericDao implements IMonitoraggioControlloViewDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Long getMonitoraggioControlliCount(String keyPianoOrganizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<MonitoraggioControlloView> root_MonitoraggioControlloView = criteriaQuery.from(MonitoraggioControlloView.class);
			criteriaQuery.select(criteriaBuilder.count(root_MonitoraggioControlloView));
			criteriaQuery.where(
				criteriaBuilder.equal(root_MonitoraggioControlloView.get(MonitoraggioControlloViewField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo)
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
	public MonitoraggioControlloView getUltimoMonitoraggioControllo(String keyPianoOrganizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<MonitoraggioControlloView> criteriaQuery = criteriaBuilder.createQuery(MonitoraggioControlloView.class);

			Root<MonitoraggioControlloView> root_MonitoraggioControlloView = criteriaQuery.from(MonitoraggioControlloView.class);
			criteriaQuery.where(
				criteriaBuilder.and(
					criteriaBuilder.equal(root_MonitoraggioControlloView.get(MonitoraggioControlloViewField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo),
					criteriaBuilder.equal(root_MonitoraggioControlloView.get(MonitoraggioControlloViewField.FIELD_FLAG_ULTIMO_CONTROLLO), GenericConstants.FLAG_Y)
				)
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
	public Set<MonitoraggioControlloView> getMonitoraggioControlli(String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<MonitoraggioControlloView> criteriaQuery = criteriaBuilder.createQuery(MonitoraggioControlloView.class);

			Root<MonitoraggioControlloView> root_MonitoraggioControlloView = criteriaQuery.from(MonitoraggioControlloView.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_MonitoraggioControlloView.get(MonitoraggioControlloViewField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.desc(root_MonitoraggioControlloView.get(MonitoraggioControlloViewField.FIELD_DATA_ESECUZIONE))
			);

			TypedQuery<MonitoraggioControlloView> typedQuery = session.createQuery(criteriaQuery);
			typedQuery.setFirstResult((currentPage.intValue()-1)*Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)).intValue());
			typedQuery.setMaxResults(Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)));

			return new LinkedHashSet<>(typedQuery.getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}
