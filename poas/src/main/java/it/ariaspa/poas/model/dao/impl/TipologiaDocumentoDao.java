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
import it.ariaspa.poas.model.dao.ITipologiaDocumentoDao;
import it.ariaspa.poas.model.entities.TipologiaDocumento;
import it.ariaspa.poas.model.generals.fields.TipologiaDocumentoField;

@Repository
public class TipologiaDocumentoDao extends GenericDao implements ITipologiaDocumentoDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<TipologiaDocumento> getTipologieDocumenti() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<TipologiaDocumento> criteriaQuery = criteriaBuilder.createQuery(TipologiaDocumento.class);

			Root<TipologiaDocumento> root_TipologiaDocumento = criteriaQuery.from(TipologiaDocumento.class);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_TipologiaDocumento.get(TipologiaDocumentoField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}