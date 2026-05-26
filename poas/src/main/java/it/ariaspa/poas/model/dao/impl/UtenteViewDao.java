package it.ariaspa.poas.model.dao.impl;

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
import it.ariaspa.poas.model.dao.IUtenteViewDao;
import it.ariaspa.poas.model.entities.UtenteView;
import it.ariaspa.poas.model.generals.fields.UtenteViewField;

@Repository
public class UtenteViewDao extends GenericDao implements IUtenteViewDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<UtenteView> getUtenti() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<UtenteView> criteriaQuery = criteriaBuilder.createQuery(UtenteView.class);
			
			Root<UtenteView> root_UtenteView = criteriaQuery.from(UtenteView.class);
			criteriaQuery.select(root_UtenteView);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public UtenteView getUtenteByCriteria(String codiceFiscale) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<UtenteView> criteriaQuery = criteriaBuilder.createQuery(UtenteView.class);

			Root<UtenteView> root_UtenteView = criteriaQuery.from(UtenteView.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_UtenteView.get(UtenteViewField.FIELD_CODICE_FISCALE), codiceFiscale)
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
	public UtenteView getUtenteByCriteria(String codiceFiscale, String username) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<UtenteView> criteriaQuery = criteriaBuilder.createQuery(UtenteView.class);

			Root<UtenteView> root_UtenteView = criteriaQuery.from(UtenteView.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_UtenteView.get(UtenteViewField.FIELD_CODICE_FISCALE), codiceFiscale),
				criteriaBuilder.equal(root_UtenteView.get(UtenteViewField.FIELD_USERNAME), username)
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