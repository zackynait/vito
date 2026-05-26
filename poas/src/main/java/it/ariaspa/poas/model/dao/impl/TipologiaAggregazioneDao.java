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
import it.ariaspa.poas.model.dao.ITipologiaAggregazioneDao;
import it.ariaspa.poas.model.entities.TipologiaAggregazione;
import it.ariaspa.poas.model.entities.TipologiaAggregazioneRel;
import it.ariaspa.poas.model.generals.fields.RuoloField;
import it.ariaspa.poas.model.generals.fields.TipologiaAggregazioneField;
import it.ariaspa.poas.model.generals.fields.TipologiaAggregazioneRelField;

@Repository
public class TipologiaAggregazioneDao extends GenericDao implements ITipologiaAggregazioneDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<TipologiaAggregazione> getTipologieAggregazioneByCriteria(String keyRuolo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<TipologiaAggregazione> criteriaQuery = criteriaBuilder.createQuery(TipologiaAggregazione.class);

			Root<TipologiaAggregazioneRel> root_TipologiaAggregazioneRel = criteriaQuery.from(TipologiaAggregazioneRel.class);
			criteriaQuery.select(root_TipologiaAggregazioneRel.get(TipologiaAggregazioneRelField.FIELD_TIPOLOGIA_AGGREGAZIONE));
			criteriaQuery.where(
				criteriaBuilder.equal(root_TipologiaAggregazioneRel.get(TipologiaAggregazioneRelField.FIELD_RUOLO).get(RuoloField.FIELD_KEY), keyRuolo)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_TipologiaAggregazioneRel.get(TipologiaAggregazioneRelField.FIELD_TIPOLOGIA_AGGREGAZIONE).get(TipologiaAggregazioneField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public TipologiaAggregazione getTipologiaAggregazioneByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<TipologiaAggregazione> criteriaQuery = criteriaBuilder.createQuery(TipologiaAggregazione.class);

			Root<TipologiaAggregazione> root_TipologiaAggregazione = criteriaQuery.from(TipologiaAggregazione.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_TipologiaAggregazione.get(TipologiaAggregazioneField.FIELD_KEY), key)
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