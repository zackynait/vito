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
import it.ariaspa.poas.model.dao.IComuneDao;
import it.ariaspa.poas.model.entities.Comune;
import it.ariaspa.poas.model.generals.fields.ComuneField;
import it.ariaspa.poas.model.generals.fields.ProvinciaField;

@Repository
public class ComuneDao extends GenericDao implements IComuneDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<Comune> getComuni(String keyProvincia) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Comune> criteriaQuery = criteriaBuilder.createQuery(Comune.class);

			Root<Comune> root_Comune = criteriaQuery.from(Comune.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Comune.get(ComuneField.FIELD_PROVINCIA).get(ProvinciaField.FIELD_KEY), keyProvincia)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_Comune.get(ComuneField.FIELD_DESCRIZIONE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}