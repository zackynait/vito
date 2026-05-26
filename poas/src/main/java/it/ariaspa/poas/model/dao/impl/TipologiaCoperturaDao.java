package it.ariaspa.poas.model.dao.impl;

import java.util.Date;
import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.Tuple;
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
import it.ariaspa.poas.model.dao.ITipologiaCoperturaDao;
import it.ariaspa.poas.model.entities.TipologiaCoperturaRel;
import it.ariaspa.poas.model.generals.fields.CategoriaField;
import it.ariaspa.poas.model.generals.fields.TipologiaCoperturaField;
import it.ariaspa.poas.model.generals.fields.TipologiaCoperturaRelField;

@Repository
public class TipologiaCoperturaDao extends GenericDao implements ITipologiaCoperturaDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<Tuple> getTipologieCopertureValide(String keyCategoria, String dataRilevazione) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Tuple> criteriaQuery = criteriaBuilder.createQuery(Tuple.class);
			
			Root<TipologiaCoperturaRel> root_TipologiaCoperturaRel = criteriaQuery.from(TipologiaCoperturaRel.class);
			criteriaQuery.select(
				criteriaBuilder.tuple(
					root_TipologiaCoperturaRel.get(TipologiaCoperturaRelField.FIELD_TIPOLOGIA_COPERTURA),
					root_TipologiaCoperturaRel.get(TipologiaCoperturaRelField.FIELD_FLAG_TITOLARE_ATTTIVO)
				)
			);
			criteriaQuery.where(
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
			
			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}