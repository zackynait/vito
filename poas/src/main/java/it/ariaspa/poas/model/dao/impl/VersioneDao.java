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
import it.ariaspa.poas.model.dao.IVersioneDao;
import it.ariaspa.poas.model.entities.PianoOrganizzativo;
import it.ariaspa.poas.model.entities.Versione;
import it.ariaspa.poas.model.generals.fields.EnteField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.TempoField;
import it.ariaspa.poas.model.generals.fields.VersioneField;

@Repository
public class VersioneDao extends GenericDao implements IVersioneDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<Versione> getVersioni() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Versione> criteriaQuery = criteriaBuilder.createQuery(Versione.class);

			Root<Versione> root_Versione = criteriaQuery.from(Versione.class);
			criteriaQuery.select(root_Versione);
			criteriaQuery.orderBy(
				criteriaBuilder.desc(root_Versione.get(VersioneField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<Versione> getVersioniByCriteria(String keyEnte, String keyTempo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Versione> criteriaQuery = criteriaBuilder.createQuery(Versione.class);

			Root<PianoOrganizzativo> root_PianoOrganizzativo = criteriaQuery.from(PianoOrganizzativo.class);
			criteriaQuery.select(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_VERSIONE));
			criteriaQuery.where(
				criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnte),
				criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_TEMPO).get(TempoField.FIELD_KEY), keyTempo)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.desc(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_VERSIONE).get(VersioneField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Versione getVersioneByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			return session.load(Versione.class, key);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}