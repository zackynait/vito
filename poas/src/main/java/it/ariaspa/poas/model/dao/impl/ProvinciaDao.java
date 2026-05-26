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
import it.ariaspa.poas.model.dao.IProvinciaDao;
import it.ariaspa.poas.model.entities.Provincia;
import it.ariaspa.poas.model.generals.fields.ProvinciaField;

@Repository
public class ProvinciaDao extends GenericDao implements IProvinciaDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<Provincia> getProvince() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Provincia> criteriaQuery = criteriaBuilder.createQuery(Provincia.class);

			Root<Provincia> root_Provincia = criteriaQuery.from(Provincia.class);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_Provincia.get(ProvinciaField.FIELD_DESCRIZIONE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}