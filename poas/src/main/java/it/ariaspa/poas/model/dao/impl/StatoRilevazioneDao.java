package it.ariaspa.poas.model.dao.impl;

import java.util.LinkedHashSet;
import java.util.Set;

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
import it.ariaspa.poas.model.dao.IStatoRilevazioneDao;
import it.ariaspa.poas.model.entities.StatoRilevazione;
import it.ariaspa.poas.model.generals.fields.StatoRilevazioneField;

@Repository
public class StatoRilevazioneDao extends GenericDao implements IStatoRilevazioneDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<StatoRilevazione> getStati() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<StatoRilevazione> criteriaQuery = criteriaBuilder.createQuery(StatoRilevazione.class);

			Root<StatoRilevazione> root_StatoRilevazione = criteriaQuery.from(StatoRilevazione.class);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_StatoRilevazione.get(StatoRilevazioneField.FIELD_DESCRIZIONE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public StatoRilevazione getStatoByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<StatoRilevazione> criteriaQuery = criteriaBuilder.createQuery(StatoRilevazione.class);

			Root<StatoRilevazione> root_StatoRilevazione = criteriaQuery.from(StatoRilevazione.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_StatoRilevazione.get(StatoRilevazioneField.FIELD_KEY), key)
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