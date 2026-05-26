package it.ariaspa.poas.model.dao.impl;

import javax.persistence.NoResultException;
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
import it.ariaspa.poas.model.dao.IConfigDao;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.generals.fields.ConfigField;

@Repository
public class ConfigDao extends GenericDao implements IConfigDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Config getConfigByCodiceRiferimento(String codiceRiferimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Config> criteriaQuery = criteriaBuilder.createQuery(Config.class);

			Root<Config> root_Config = criteriaQuery.from(Config.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Config.get(ConfigField.FIELD_CODICE_RIFERIMENTO), codiceRiferimento)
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

	@Override
	public Config getConfigByCodice(String codice) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Config> criteriaQuery = criteriaBuilder.createQuery(Config.class);

			Root<Config> root_Config = criteriaQuery.from(Config.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Config.get(ConfigField.FIELD_CODICE), codice)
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