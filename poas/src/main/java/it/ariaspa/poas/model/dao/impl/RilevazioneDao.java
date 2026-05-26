package it.ariaspa.poas.model.dao.impl;

import java.util.Date;
import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.EntityNotFoundException;
import javax.persistence.NoResultException;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.persistence.StoredProcedureQuery;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Root;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.model.dao.IRilevazioneDao;
import it.ariaspa.poas.model.entities.Rilevazione;
import it.ariaspa.poas.model.entities.RilevazionePianoOrganizzativo;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.RilevazioneField;
import it.ariaspa.poas.model.generals.fields.RilevazionePianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.TempoField;
import it.ariaspa.poas.model.generals.queries.RilevazioneSql;

@Repository
public class RilevazioneDao extends GenericDao implements IRilevazioneDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public String getLastRilevazione() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			
			Query query = session.createNativeQuery(RilevazioneSql.SQL_QUERY_FLAG_ULTIMA_RILEVAZIONE);
			return (String) query.getSingleResult();
		} catch (NoResultException exception) {
			logger.warn(exception.getMessage());
			return null;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Long getRilevazioniByFilterCount() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<Rilevazione> root_Rilevazione = criteriaQuery.from(Rilevazione.class);
			criteriaQuery.select(criteriaBuilder.count(root_Rilevazione));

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
	public Set<Rilevazione> getRilevazioniByFilter(Long currentPage) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Rilevazione> criteriaQuery = criteriaBuilder.createQuery(Rilevazione.class);

			Root<Rilevazione> root_Rilevazione = criteriaQuery.from(Rilevazione.class);
			criteriaQuery.orderBy(
				criteriaBuilder.desc(root_Rilevazione.get(RilevazioneField.FIELD_DATA_RILEVAZIONE))
			);

			TypedQuery<Rilevazione> typedQuery = session.createQuery(criteriaQuery);
			typedQuery.setFirstResult((currentPage.intValue()-1)*Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)).intValue());
			typedQuery.setMaxResults(Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)));

			return new LinkedHashSet<>(typedQuery.getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<Rilevazione> getRilevazioni() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Rilevazione> criteriaQuery = criteriaBuilder.createQuery(Rilevazione.class);

			Root<Rilevazione> root_Rilevazione = criteriaQuery.from(Rilevazione.class);
			criteriaQuery.orderBy(
				criteriaBuilder.desc(root_Rilevazione.get(RilevazioneField.FIELD_DATA_RILEVAZIONE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<Rilevazione> getRilevazioniByKeyTempo(String keyTempo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Rilevazione> criteriaQuery = criteriaBuilder.createQuery(Rilevazione.class);

			Root<RilevazionePianoOrganizzativo> root_RilevazionePianoOrganizzativo = criteriaQuery.from(RilevazionePianoOrganizzativo.class);
			Join<RilevazionePianoOrganizzativo, Rilevazione> join_RilevazionePianoOrganizzativo_Rilevazione = root_RilevazionePianoOrganizzativo.join(RilevazionePianoOrganizzativoField.FIELD_RILEVAZIONE, JoinType.INNER);
			
			criteriaQuery.select(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_RILEVAZIONE));
			criteriaQuery.where(
				criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_TEMPO).get(TempoField.FIELD_KEY), keyTempo)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.desc(join_RilevazionePianoOrganizzativo_Rilevazione.get(RilevazioneField.FIELD_DATA_RILEVAZIONE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Rilevazione getRilevazioneByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Rilevazione> criteriaQuery = criteriaBuilder.createQuery(Rilevazione.class);

			Root<Rilevazione> root_Rilevazione = criteriaQuery.from(Rilevazione.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Rilevazione.get(RilevazioneField.FIELD_KEY), key)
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
	public Rilevazione getRilevazioneByDataRilevazione(String dataRilevazione) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Rilevazione> criteriaQuery = criteriaBuilder.createQuery(Rilevazione.class);

			Root<Rilevazione> root_Rilevazione = criteriaQuery.from(Rilevazione.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Rilevazione.get(RilevazioneField.FIELD_DATA_RILEVAZIONE), DateUtils.parseDate(dataRilevazione, GenericConstants.FORMAT_DATE_DEFAULT))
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
	public Long create(Rilevazione rilevazione) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			StoredProcedureQuery storedProcedureQuery = session.createStoredProcedureQuery("PS_CREA_RILEVAZIONE_P");
			storedProcedureQuery.registerStoredProcedureParameter(1, String.class, ParameterMode.IN);
			storedProcedureQuery.registerStoredProcedureParameter(2, Date.class, ParameterMode.IN);
			storedProcedureQuery.registerStoredProcedureParameter(3, Date.class, ParameterMode.IN);
			storedProcedureQuery.registerStoredProcedureParameter(4, String.class, ParameterMode.IN);
			storedProcedureQuery.registerStoredProcedureParameter(5, Long.class, ParameterMode.OUT);

			storedProcedureQuery.setParameter(1, rilevazione.getDescrizione());
			storedProcedureQuery.setParameter(2, rilevazione.getDataRilevazione());
			storedProcedureQuery.setParameter(3, rilevazione.getDataScadenza());
			storedProcedureQuery.setParameter(4, rilevazione.getUtenteInserimento());
			storedProcedureQuery.execute();

			Long result = (Long) storedProcedureQuery.getOutputParameterValue(5);
			logger.info("La procedura di creazione della rilevazione ha restituito il codice: " + result);

			return result;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void modify(Rilevazione rilevazione) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			rilevazione = (Rilevazione) session.merge(rilevazione);

			session.saveOrUpdate(rilevazione);
			session.flush();
			session.clear();
		} catch (PersistenceException exception) {
			logger.warn(exception.getMessage());
			if (exception.getCause() instanceof EntityNotFoundException) {
				throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_ERROR_ENTITY_FEMALE_UNFOUND, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_RILEVAZIONE)}));
			} else {
				throw new DaoException(exception.getMessage(), exception.getCause());
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void delete(Rilevazione rilevazione) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.delete(rilevazione);
			session.flush();
			session.clear();
		} catch (PersistenceException exception) {
			logger.warn(exception.getMessage());
			if (exception.getCause() instanceof EntityNotFoundException) {
				throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_ERROR_ENTITY_FEMALE_UNFOUND, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_RILEVAZIONE)}));
			} else {
				throw new DaoException(exception.getMessage(), exception.getCause());
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}