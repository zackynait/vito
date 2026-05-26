package it.ariaspa.poas.model.dao.impl;

import javax.persistence.NoResultException;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import javax.persistence.criteria.Subquery;

import org.apache.commons.lang.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.dao.INotificaDao;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.entities.Notifica;
import it.ariaspa.poas.model.generals.fields.ConfigField;
import it.ariaspa.poas.model.generals.fields.NotificaField;

@Repository
public class NotificaDao extends GenericDao implements INotificaDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Notifica getNotificaByCodiceTrascodificato(String codiceTrascodificato) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Notifica> criteriaQuery = criteriaBuilder.createQuery(Notifica.class);

			Subquery<String> subQuery_Config = criteriaQuery.subquery(String.class);
			Root<Config> root_Config = subQuery_Config.from(Config.class);

			subQuery_Config.select(root_Config.get(ConfigField.FIELD_CODICE_RIFERIMENTO));
			subQuery_Config.where(
				criteriaBuilder.equal(root_Config.get(ConfigField.FIELD_CODICE), codiceTrascodificato)
			);

			Root<Notifica> root_Notifica = criteriaQuery.from(Notifica.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Notifica.get(NotificaField.FIELD_KEY), subQuery_Config)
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