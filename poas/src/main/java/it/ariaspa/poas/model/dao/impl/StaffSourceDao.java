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
import it.ariaspa.poas.model.dao.IStaffSourceDao;
import it.ariaspa.poas.model.entities.StaffSource;
import it.ariaspa.poas.model.generals.fields.CategoriaField;
import it.ariaspa.poas.model.generals.fields.StaffSourceField;
import it.ariaspa.poas.model.generals.fields.StaffSourcePKField;
import it.ariaspa.poas.model.generals.fields.TipologiaEnteField;

@Repository
public class StaffSourceDao extends GenericDao implements IStaffSourceDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<StaffSource> getStaffs(String codiceTipologiaEnte, String codiceCategoria, Timestamp dataInserimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<StaffSource> criteriaQuery = criteriaBuilder.createQuery(StaffSource.class);

			Root<StaffSource> root_StaffSource = criteriaQuery.from(StaffSource.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_StaffSource.get(StaffSourceField.FIELD_STAFF_SOURCE_PK).get(StaffSourcePKField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_CODICE), codiceTipologiaEnte),
				criteriaBuilder.equal(root_StaffSource.get(StaffSourceField.FIELD_STAFF_SOURCE_PK).get(StaffSourcePKField.FIELD_CATEGORIA).get(CategoriaField.FIELD_CODICE), codiceCategoria),
				criteriaBuilder.between(
					criteriaBuilder.literal(new Date(dataInserimento.getTime())),
					root_StaffSource.get(StaffSourceField.FIELD_STAFF_SOURCE_PK).get(StaffSourcePKField.FIELD_DATA_INIZIO_VALIDITA),
					root_StaffSource.get(StaffSourceField.FIELD_STAFF_SOURCE_PK).get(StaffSourcePKField.FIELD_DATA_FINE_VALIDITA)
				)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_StaffSource.get(StaffSourceField.FIELD_DESCRIZIONE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public StaffSource getStaff(String codice, String codiceTipologiaEnte, String codiceCategoria, Timestamp dataInserimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<StaffSource> criteriaQuery = criteriaBuilder.createQuery(StaffSource.class);

			Root<StaffSource> root_StaffSource = criteriaQuery.from(StaffSource.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_StaffSource.get(StaffSourceField.FIELD_STAFF_SOURCE_PK).get(StaffSourcePKField.FIELD_CODICE), codice),
				criteriaBuilder.equal(root_StaffSource.get(StaffSourceField.FIELD_STAFF_SOURCE_PK).get(StaffSourcePKField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_CODICE), codiceTipologiaEnte),
				criteriaBuilder.equal(root_StaffSource.get(StaffSourceField.FIELD_STAFF_SOURCE_PK).get(StaffSourcePKField.FIELD_CATEGORIA).get(CategoriaField.FIELD_CODICE), codiceCategoria),
				criteriaBuilder.between(
					criteriaBuilder.literal(new Date(dataInserimento.getTime())),
					root_StaffSource.get(StaffSourceField.FIELD_STAFF_SOURCE_PK).get(StaffSourcePKField.FIELD_DATA_INIZIO_VALIDITA),
					root_StaffSource.get(StaffSourceField.FIELD_STAFF_SOURCE_PK).get(StaffSourcePKField.FIELD_DATA_FINE_VALIDITA)
				)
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