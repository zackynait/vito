package it.ariaspa.poas.model.dao.impl;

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
import it.ariaspa.poas.model.dao.IProceduraDao;
import it.ariaspa.poas.model.entities.Procedura;
import it.ariaspa.poas.model.generals.fields.ProceduraField;

@Repository
public class ProceduraDao extends GenericDao implements IProceduraDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Procedura getProceduraByCodiceProcedura(String codiceProcedura) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Procedura> criteriaQuery = criteriaBuilder.createQuery(Procedura.class);

			Root<Procedura> root_Procedura = criteriaQuery.from(Procedura.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Procedura.get(ProceduraField.FIELD_CODICE), codiceProcedura)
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