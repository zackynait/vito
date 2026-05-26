package it.ariaspa.poas.model.dao.impl;

import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import javax.persistence.criteria.Subquery;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.dao.ITipologiaStrutturaDao;
import it.ariaspa.poas.model.entities.TipologiaStruttura;
import it.ariaspa.poas.model.entities.TipologiaStrutturaRel;
import it.ariaspa.poas.model.generals.fields.CategoriaField;
import it.ariaspa.poas.model.generals.fields.TipologiaEnteField;
import it.ariaspa.poas.model.generals.fields.TipologiaStrutturaField;
import it.ariaspa.poas.model.generals.fields.TipologiaStrutturaRelField;

@Repository
public class TipologiaStrutturaDao extends GenericDao implements ITipologiaStrutturaDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<TipologiaStruttura> getTipologieStrutture() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<TipologiaStruttura> criteriaQuery = criteriaBuilder.createQuery(TipologiaStruttura.class);

			Root<TipologiaStruttura> root_TipologiaStruttura = criteriaQuery.from(TipologiaStruttura.class);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_TipologiaStruttura.get(TipologiaStrutturaField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<TipologiaStruttura> getTipologieStruttureByCriteria(String keyCategoria, String keyTipologiaEnte) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<TipologiaStruttura> criteriaQuery = criteriaBuilder.createQuery(TipologiaStruttura.class);

			Subquery<String> subQuery_TipologiaStrutturaRel = criteriaQuery.subquery(String.class);
			Root<TipologiaStrutturaRel> root_TipologiaStrutturaRel = subQuery_TipologiaStrutturaRel.from(TipologiaStrutturaRel.class);

			subQuery_TipologiaStrutturaRel.select(root_TipologiaStrutturaRel.get(TipologiaStrutturaRelField.FIELD_TIPOLOGIA_STRUTTURA).get(TipologiaStrutturaField.FIELD_KEY));
			subQuery_TipologiaStrutturaRel.where(
				criteriaBuilder.equal(root_TipologiaStrutturaRel.get(TipologiaStrutturaRelField.FIELD_CATEGORIA).get(CategoriaField.FIELD_KEY), keyCategoria),
				criteriaBuilder.equal(root_TipologiaStrutturaRel.get(TipologiaStrutturaRelField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_KEY), keyTipologiaEnte)
			);

			Root<TipologiaStruttura> root_TipologiaStruttura = criteriaQuery.from(TipologiaStruttura.class);
			criteriaQuery.where(
				root_TipologiaStruttura.get(TipologiaStrutturaField.FIELD_KEY).in(subQuery_TipologiaStrutturaRel)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_TipologiaStruttura.get(TipologiaStrutturaField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<TipologiaStruttura> getTipologieStruttureByCriteria(String keyCategoria, String keyTipologiaEnte, String flagDistrettoAfferenza) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<TipologiaStruttura> criteriaQuery = criteriaBuilder.createQuery(TipologiaStruttura.class);

			Subquery<String> subQuery_TipologiaStrutturaRel = criteriaQuery.subquery(String.class);
			Root<TipologiaStrutturaRel> root_TipologiaStrutturaRel = subQuery_TipologiaStrutturaRel.from(TipologiaStrutturaRel.class);

			subQuery_TipologiaStrutturaRel.select(root_TipologiaStrutturaRel.get(TipologiaStrutturaRelField.FIELD_TIPOLOGIA_STRUTTURA).get(TipologiaStrutturaField.FIELD_KEY));
			subQuery_TipologiaStrutturaRel.where(
				criteriaBuilder.equal(root_TipologiaStrutturaRel.get(TipologiaStrutturaRelField.FIELD_CATEGORIA).get(CategoriaField.FIELD_KEY), keyCategoria),
				criteriaBuilder.equal(root_TipologiaStrutturaRel.get(TipologiaStrutturaRelField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_KEY), keyTipologiaEnte),
				criteriaBuilder.equal(root_TipologiaStrutturaRel.get(TipologiaStrutturaRelField.FIELD_FLAG_DISTRETTO_AFFERENZA), flagDistrettoAfferenza)
			);

			Root<TipologiaStruttura> root_TipologiaStruttura = criteriaQuery.from(TipologiaStruttura.class);
			criteriaQuery.where(
				root_TipologiaStruttura.get(TipologiaStrutturaField.FIELD_KEY).in(subQuery_TipologiaStrutturaRel)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_TipologiaStruttura.get(TipologiaStrutturaField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}