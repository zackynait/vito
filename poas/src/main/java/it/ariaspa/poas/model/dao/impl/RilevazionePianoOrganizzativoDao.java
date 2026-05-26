package it.ariaspa.poas.model.dao.impl;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.model.dao.IRilevazionePianoOrganizzativoDao;
import it.ariaspa.poas.model.entities.RilevazionePianoOrganizzativo;
import it.ariaspa.poas.model.generals.fields.EnteField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.RilevazioneField;
import it.ariaspa.poas.model.generals.fields.RilevazionePianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.StatoRilevazioneField;
import it.ariaspa.poas.model.generals.fields.TempoField;
import it.ariaspa.poas.model.generals.queries.RilevazionePianoOrganizzativoSql;
import it.ariaspa.poas.model.generals.queries.parameters.RilevazionePianoOrganizzativoParameter;

@Repository
public class RilevazionePianoOrganizzativoDao extends GenericDao implements IRilevazionePianoOrganizzativoDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Long getRilevazioniCopertureEmptyByKeyCount(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			
			Query query = session.createNativeQuery(RilevazionePianoOrganizzativoSql.SQL_QUERY_NUMERO_TIPOLOGIE_COPERTURE_EMPTY);
			query.setParameter(RilevazionePianoOrganizzativoParameter.PARAMETER_RILEVAZIONE_PIANO_ORGANIZZATIVO_KEY, key);
			
			return ((Number) query.getSingleResult()).longValue();
		} catch (NoResultException exception) {
			logger.warn(exception.getMessage());
			return null;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Long getRilevazioniPianiOrganizzativiByFiltriCount(String keyTempoFilter, String keyEnteFilter, String keyRilevazioneFilter, String keyStatoRilevazioneFilter) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<RilevazionePianoOrganizzativo> root_RilevazionePianoOrganizzativo = criteriaQuery.from(RilevazionePianoOrganizzativo.class);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(keyTempoFilter))
				predicates.add(criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_TEMPO).get(TempoField.FIELD_KEY), keyTempoFilter));
			if (StringUtils.isNotEmpty(keyEnteFilter))
				predicates.add(criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnteFilter));
			if (StringUtils.isNotEmpty(keyRilevazioneFilter))
				predicates.add(criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_RILEVAZIONE).get(RilevazioneField.FIELD_KEY), keyRilevazioneFilter));
			if (StringUtils.isNotEmpty(keyStatoRilevazioneFilter))
				predicates.add(criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_STATO_RILEVAZIONE).get(StatoRilevazioneField.FIELD_KEY), keyStatoRilevazioneFilter));

			criteriaQuery.select(criteriaBuilder.count(root_RilevazionePianoOrganizzativo));
			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));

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
	public Set<RilevazionePianoOrganizzativo> getRilevazioniPianiOrganizzativiByFiltri(String keyTempoFilter, String keyEnteFilter, String keyRilevazioneFilter, String keyStatoRilevazioneFilter, Long currentPage) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<RilevazionePianoOrganizzativo> criteriaQuery = criteriaBuilder.createQuery(RilevazionePianoOrganizzativo.class);

			Root<RilevazionePianoOrganizzativo> root_RilevazionePianoOrganizzativo = criteriaQuery.from(RilevazionePianoOrganizzativo.class);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(keyTempoFilter))
				predicates.add(criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_TEMPO).get(TempoField.FIELD_KEY), keyTempoFilter));
			if (StringUtils.isNotEmpty(keyEnteFilter))
				predicates.add(criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnteFilter));
			if (StringUtils.isNotEmpty(keyRilevazioneFilter))
				predicates.add(criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_RILEVAZIONE).get(RilevazioneField.FIELD_KEY), keyRilevazioneFilter));
			if (StringUtils.isNotEmpty(keyStatoRilevazioneFilter))
				predicates.add(criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_STATO_RILEVAZIONE).get(StatoRilevazioneField.FIELD_KEY), keyStatoRilevazioneFilter));

			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.desc(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_RILEVAZIONE).get(RilevazioneField.FIELD_DATA_SCADENZA)),
				criteriaBuilder.asc(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_CODICE))
			);

			TypedQuery<RilevazionePianoOrganizzativo> typedQuery = session.createQuery(criteriaQuery);
			typedQuery.setFirstResult((currentPage.intValue()-1)*Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)).intValue());
			typedQuery.setMaxResults(Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)));

			return new LinkedHashSet<>(typedQuery.getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<RilevazionePianoOrganizzativo> getRilevazioniPianoOrganizzativoByKeyRilevazione(String keyRilevazione) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<RilevazionePianoOrganizzativo> criteriaQuery = criteriaBuilder.createQuery(RilevazionePianoOrganizzativo.class);

			Root<RilevazionePianoOrganizzativo> root_RilevazionePianoOrganizzativo = criteriaQuery.from(RilevazionePianoOrganizzativo.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_RILEVAZIONE).get(RilevazioneField.FIELD_KEY), keyRilevazione)
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<RilevazionePianoOrganizzativo> getRilevazioniPianoOrganizzativoByKeyEnte(String keyEnte) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<RilevazionePianoOrganizzativo> criteriaQuery = criteriaBuilder.createQuery(RilevazionePianoOrganizzativo.class);

			Root<RilevazionePianoOrganizzativo> root_RilevazionePianoOrganizzativo = criteriaQuery.from(RilevazionePianoOrganizzativo.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnte)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.desc(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_RILEVAZIONE).get(RilevazioneField.FIELD_DATA_RILEVAZIONE))
			);
			
			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public RilevazionePianoOrganizzativo getRilevazionePianoOrganizzativoByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<RilevazionePianoOrganizzativo> criteriaQuery = criteriaBuilder.createQuery(RilevazionePianoOrganizzativo.class);

			Root<RilevazionePianoOrganizzativo> root_RilevazionePianoOrganizzativo = criteriaQuery.from(RilevazionePianoOrganizzativo.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_KEY), key)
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
	public void modify(RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			rilevazionePianoOrganizzativo = (RilevazionePianoOrganizzativo) session.merge(rilevazionePianoOrganizzativo);

			session.saveOrUpdate(rilevazionePianoOrganizzativo);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void delete(RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.remove(rilevazionePianoOrganizzativo);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}