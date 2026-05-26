package it.ariaspa.poas.model.dao.impl;

import java.sql.Date;
import java.sql.Timestamp;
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
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.model.dao.IPresidioSourceDao;
import it.ariaspa.poas.model.entities.PresidioSource;
import it.ariaspa.poas.model.generals.fields.EnteField;
import it.ariaspa.poas.model.generals.fields.PresidioSourceField;
import it.ariaspa.poas.model.generals.fields.PresidioSourcePKField;

@Repository
public class PresidioSourceDao extends GenericDao implements IPresidioSourceDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<PresidioSource> getPresidi(String codiceEnte, Timestamp dataInserimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<PresidioSource> criteriaQuery = criteriaBuilder.createQuery(PresidioSource.class);

			Root<PresidioSource> root_PresidioSource = criteriaQuery.from(PresidioSource.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_PresidioSource.get(PresidioSourceField.FIELD_PRESIDIO_SOURCE_PK).get(PresidioSourcePKField.FIELD_ENTE).get(EnteField.FIELD_CODICE), codiceEnte),
				criteriaBuilder.between(
					criteriaBuilder.literal(new Date(dataInserimento.getTime())),
					root_PresidioSource.get(PresidioSourceField.FIELD_PRESIDIO_SOURCE_PK).get(PresidioSourcePKField.FIELD_DATA_INIZIO_VALIDITA),
					root_PresidioSource.get(PresidioSourceField.FIELD_PRESIDIO_SOURCE_PK).get(PresidioSourcePKField.FIELD_DATA_FINE_VALIDITA)
				)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_PresidioSource.get(PresidioSourceField.FIELD_PRESIDIO_SOURCE_PK).get(PresidioSourcePKField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public PresidioSource getPresidioByNaturalId(String codicePresidio, String codiceEnte, Timestamp dataInserimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<PresidioSource> criteriaQuery = criteriaBuilder.createQuery(PresidioSource.class);

			Root<PresidioSource> root_PresidioSource = criteriaQuery.from(PresidioSource.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_PresidioSource.get(PresidioSourceField.FIELD_PRESIDIO_SOURCE_PK).get(PresidioSourcePKField.FIELD_CODICE), codicePresidio),
				criteriaBuilder.equal(root_PresidioSource.get(PresidioSourceField.FIELD_PRESIDIO_SOURCE_PK).get(PresidioSourcePKField.FIELD_ENTE).get(EnteField.FIELD_CODICE), codiceEnte),
				criteriaBuilder.between(
					criteriaBuilder.literal(new Date(dataInserimento.getTime())),
					root_PresidioSource.get(PresidioSourceField.FIELD_PRESIDIO_SOURCE_PK).get(PresidioSourcePKField.FIELD_DATA_INIZIO_VALIDITA),
					root_PresidioSource.get(PresidioSourceField.FIELD_PRESIDIO_SOURCE_PK).get(PresidioSourcePKField.FIELD_DATA_FINE_VALIDITA)
				)
			);

			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (NoResultException exception) {
			logger.warn(exception.getMessage());
			throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_INFO_RESULT_UNFOUND));
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}