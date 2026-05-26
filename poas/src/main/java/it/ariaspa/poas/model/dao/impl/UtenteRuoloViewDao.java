package it.ariaspa.poas.model.dao.impl;

import java.util.LinkedHashSet;
import java.util.Set;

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
import it.ariaspa.poas.model.dao.IUtenteRuoloViewDao;
import it.ariaspa.poas.model.entities.UtenteRuoloView;
import it.ariaspa.poas.model.generals.fields.RuoloField;
import it.ariaspa.poas.model.generals.fields.TipologiaRuoloField;
import it.ariaspa.poas.model.generals.fields.UtenteRuoloViewField;

@Repository
public class UtenteRuoloViewDao extends GenericDao implements IUtenteRuoloViewDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public UtenteRuoloView getUtenteRuoloByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<UtenteRuoloView> criteriaQuery = criteriaBuilder.createQuery(UtenteRuoloView.class);

			Root<UtenteRuoloView> root_UtenteRuoloView = criteriaQuery.from(UtenteRuoloView.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_UtenteRuoloView.get(UtenteRuoloViewField.FIELD_KEY), key)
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
	public Set<UtenteRuoloView> getUtentiRuoliByCodiceFiscale(String codiceFiscale) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<UtenteRuoloView> criteriaQuery = criteriaBuilder.createQuery(UtenteRuoloView.class);

			Root<UtenteRuoloView> root_UtenteRuoloView = criteriaQuery.from(UtenteRuoloView.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_UtenteRuoloView.get(UtenteRuoloViewField.FIELD_CODICE_FISCALE), codiceFiscale)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_UtenteRuoloView.get(UtenteRuoloViewField.FIELD_RUOLO).get(RuoloField.FIELD_TIPOLOGIA_RUOLO).get(TipologiaRuoloField.FIELD_PRIORITA))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}