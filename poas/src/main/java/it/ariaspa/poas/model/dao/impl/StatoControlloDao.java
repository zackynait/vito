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
import it.ariaspa.poas.model.dao.IStatoControlloDao;
import it.ariaspa.poas.model.entities.StatoControllo;
import it.ariaspa.poas.model.generals.fields.StatoControlloField;

@Repository
public class StatoControlloDao extends GenericDao implements IStatoControlloDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<StatoControllo> getStati() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<StatoControllo> criteriaQuery = criteriaBuilder.createQuery(StatoControllo.class);

			Root<StatoControllo> root_StatoControllo = criteriaQuery.from(StatoControllo.class);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_StatoControllo.get(StatoControlloField.FIELD_DESCRIZIONE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public StatoControllo getStatoByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			return session.load(StatoControllo.class, key);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}