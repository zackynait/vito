package it.ariaspa.poas.model.dao.impl;

import java.util.LinkedHashSet;
import java.util.Set;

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
import it.ariaspa.poas.model.dao.ITipologiaCaricamentoDao;
import it.ariaspa.poas.model.entities.TipologiaCaricamento;
import it.ariaspa.poas.model.generals.fields.TipologiaCaricamentoField;

@Repository
public class TipologiaCaricamentoDao extends GenericDao implements ITipologiaCaricamentoDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<TipologiaCaricamento> getTipologieCaricamenti() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<TipologiaCaricamento> criteriaQuery = criteriaBuilder.createQuery(TipologiaCaricamento.class);

			Root<TipologiaCaricamento> root_TipologiaCaricamento = criteriaQuery.from(TipologiaCaricamento.class);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_TipologiaCaricamento.get(TipologiaCaricamentoField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}