package it.ariaspa.poas.model.dao.impl;

import java.util.Date;

import javax.persistence.NoResultException;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.model.dao.ITipologiaCoperturaRelDao;
import it.ariaspa.poas.model.entities.TipologiaCoperturaRel;
import it.ariaspa.poas.model.generals.fields.CategoriaField;
import it.ariaspa.poas.model.generals.fields.TipologiaCoperturaField;
import it.ariaspa.poas.model.generals.fields.TipologiaCoperturaRelField;

@Repository
public class TipologiaCoperturaRelDao extends GenericDao implements ITipologiaCoperturaRelDao {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Override
	public TipologiaCoperturaRel getTipologiaCoperturaByNaturalId(String keyTipologiaCopertura, String keyCategoria, String dataRilevazione) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<TipologiaCoperturaRel> criteriaQuery = criteriaBuilder.createQuery(TipologiaCoperturaRel.class);
			
			Root<TipologiaCoperturaRel> root_TipologiaCoperturaRel = criteriaQuery.from(TipologiaCoperturaRel.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_TipologiaCoperturaRel.get(TipologiaCoperturaRelField.FIELD_TIPOLOGIA_COPERTURA).get(TipologiaCoperturaField.FIELD_KEY), keyTipologiaCopertura),
				criteriaBuilder.equal(root_TipologiaCoperturaRel.get(TipologiaCoperturaRelField.FIELD_CATEGORIA).get(CategoriaField.FIELD_KEY), keyCategoria),
				criteriaBuilder.between(
					criteriaBuilder.literal(DateUtils.parseDate(dataRilevazione, GenericConstants.FORMAT_DATE_DEFAULT)),
					criteriaBuilder.function("TRUNC", Date.class, root_TipologiaCoperturaRel.get(TipologiaCoperturaRelField.FIELD_DATA_INIZIO_VALIDITA)),
					criteriaBuilder.function("TRUNC", Date.class, root_TipologiaCoperturaRel.get(TipologiaCoperturaRelField.FIELD_DATA_FINE_VALIDITA))
				)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_TipologiaCoperturaRel.get(TipologiaCoperturaRelField.FIELD_TIPOLOGIA_COPERTURA).get(TipologiaCoperturaField.FIELD_DESCRIZIONE))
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