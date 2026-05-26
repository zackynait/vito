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
import it.ariaspa.poas.model.dao.IStatoDao;
import it.ariaspa.poas.model.entities.Stato;
import it.ariaspa.poas.model.entities.StatoRel;
import it.ariaspa.poas.model.generals.fields.StatoField;
import it.ariaspa.poas.model.generals.fields.StatoRelField;
import it.ariaspa.poas.model.generals.fields.TipologiaEnteField;

@Repository
public class StatoDao extends GenericDao implements IStatoDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<Stato> getStati() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Stato> criteriaQuery = criteriaBuilder.createQuery(Stato.class);

			Root<Stato> root_Stato = criteriaQuery.from(Stato.class);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_Stato.get(StatoField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<Stato> getStatiIniziali() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Stato> criteriaQuery = criteriaBuilder.createQuery(Stato.class);

			Root<StatoRel> root_StatoRel = criteriaQuery.from(StatoRel.class);
			criteriaQuery.select(root_StatoRel.get(StatoRelField.FIELD_STATO_LIVELLO_1)).distinct(true);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_StatoRel.get(StatoRelField.FIELD_STATO_LIVELLO_1).get(StatoField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<Stato> getStatiFinaliByCriteria(String keyStatoIniziale, String keyTipologiaEnte) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Stato> criteriaQuery = criteriaBuilder.createQuery(Stato.class);

			Root<StatoRel> root_StatoRel = criteriaQuery.from(StatoRel.class);
			criteriaQuery.select(root_StatoRel.get(StatoRelField.FIELD_STATO_LIVELLO_2));
			criteriaQuery.where(
				criteriaBuilder.equal(root_StatoRel.get(StatoRelField.FIELD_STATO_LIVELLO_1).get(StatoField.FIELD_KEY), keyStatoIniziale),
				criteriaBuilder.equal(root_StatoRel.get(StatoRelField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_KEY), keyTipologiaEnte)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_StatoRel.get(StatoRelField.FIELD_STATO_LIVELLO_2).get(StatoField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Stato getStatoByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Stato> criteriaQuery = criteriaBuilder.createQuery(Stato.class);

			Root<Stato> root_Stato = criteriaQuery.from(Stato.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Stato.get(StatoField.FIELD_KEY), key)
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