package it.ariaspa.poas.model.dao.impl;

import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.CriteriaUpdate;
import javax.persistence.criteria.Path;
import javax.persistence.criteria.Root;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.model.dao.IDipartimentoFunzionaleEnteDao;
import it.ariaspa.poas.model.entities.DipartimentoFunzionaleEnte;
import it.ariaspa.poas.model.generals.fields.DipartimentoFunzionaleEnteField;
import it.ariaspa.poas.model.generals.fields.DipartimentoFunzionaleField;
import it.ariaspa.poas.model.generals.fields.EnteField;
import it.ariaspa.poas.model.generals.queries.DipartimentoFunzionaleEnteSql;
import it.ariaspa.poas.model.generals.queries.parameters.DipartimentoFunzionaleEnteParameter;
import it.ariaspa.poas.model.generals.queries.parameters.DipartimentoFunzionaleParameter;

@Repository
public class DipartimentoFunzionaleEnteDao extends GenericDao implements IDipartimentoFunzionaleEnteDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Character getFlagRiepilogoPianoOrganizzativoProposto(String keyDipartimentoFunzionale) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			Query query = session.createNativeQuery(DipartimentoFunzionaleEnteSql.SQL_QUERY_RIEPILOGO_FLAG_PIANO_ORGANIZZATIVO_PROPOSTO);
			query.setParameter(DipartimentoFunzionaleParameter.PARAMETER_KEY_DIPARTIMENTO_FUNZIONALE, keyDipartimentoFunzionale);
			
			return (Character) query.getSingleResult();
		} catch (NoResultException exception) {
			logger.warn(exception.getMessage());
			return null;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<String> getEntiNonCapofilaByDipartimentoFunzionaleKey(String keyDipartimentoFunzionale) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<String> criteriaQuery = criteriaBuilder.createQuery(String.class);

			Root<DipartimentoFunzionaleEnte> root_DipartimentoFunzionaleEnte = criteriaQuery.from(DipartimentoFunzionaleEnte.class);
			criteriaQuery.select(root_DipartimentoFunzionaleEnte.get(DipartimentoFunzionaleEnteField.FIELD_ENTE).get(EnteField.FIELD_KEY));
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoFunzionaleEnte.get(DipartimentoFunzionaleEnteField.FIELD_DIPARTIMENTO_FUNZIONALE).get(DipartimentoFunzionaleField.FIELD_KEY), keyDipartimentoFunzionale),
				criteriaBuilder.equal(root_DipartimentoFunzionaleEnte.get(DipartimentoFunzionaleEnteField.FIELD_FLAG_CAPOFILA), GenericConstants.FLAG_N)
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public DipartimentoFunzionaleEnte getDipartimentoFunzionaleEnteByNaturalId(String keyDipartimentoFunzionale, String keyEnte) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoFunzionaleEnte> criteriaQuery = criteriaBuilder.createQuery(DipartimentoFunzionaleEnte.class);

			Root<DipartimentoFunzionaleEnte> root_DipartimentoFunzionaleEnte = criteriaQuery.from(DipartimentoFunzionaleEnte.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoFunzionaleEnte.get(DipartimentoFunzionaleEnteField.FIELD_DIPARTIMENTO_FUNZIONALE).get(DipartimentoFunzionaleField.FIELD_KEY), keyDipartimentoFunzionale),
				criteriaBuilder.equal(root_DipartimentoFunzionaleEnte.get(DipartimentoFunzionaleEnteField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnte)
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
	public String getFlagRiepilogoAccettazioneByNaturalId(String keyDipartimentoFunzionale, String keyEnte) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoFunzionaleEnte> criteriaQuery = criteriaBuilder.createQuery(DipartimentoFunzionaleEnte.class);

			Root<DipartimentoFunzionaleEnte> root_DipartimentoFunzionaleEnte = criteriaQuery.from(DipartimentoFunzionaleEnte.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoFunzionaleEnte.get(DipartimentoFunzionaleEnteField.FIELD_DIPARTIMENTO_FUNZIONALE).get(DipartimentoFunzionaleField.FIELD_KEY), keyDipartimentoFunzionale),
				criteriaBuilder.equal(root_DipartimentoFunzionaleEnte.get(DipartimentoFunzionaleEnteField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnte)
			);
			
			DipartimentoFunzionaleEnte dipartimentoFunzionaleEnte = (DipartimentoFunzionaleEnte) session.createQuery(criteriaQuery).getSingleResult();
			
			if (StringUtils.equals(dipartimentoFunzionaleEnte.getFlagCapofila(), GenericConstants.FLAG_Y)) {
				Query query = session.createNativeQuery(DipartimentoFunzionaleEnteSql.SQL_QUERY_RIEPILOGO_FLAG_ACCETTAZIONE);
				query.setParameter(DipartimentoFunzionaleEnteParameter.PARAMETER_KEY_DIPARTIMENTO_FUNZIONALE, keyDipartimentoFunzionale);
				
				return (String) query.getSingleResult();
			} else {
				return dipartimentoFunzionaleEnte.getFlagAccettazione();
			}
		} catch (NoResultException exception) {
			logger.warn(exception.getMessage());
			return null;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public void changeFlagAccettazioneByNaturalId(String keyDipartimentoFunzionale, String keyEnte, String flagAccettazione) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaUpdate<DipartimentoFunzionaleEnte> criteriaUpdate = criteriaBuilder.createCriteriaUpdate(DipartimentoFunzionaleEnte.class);

			Root<DipartimentoFunzionaleEnte> root_DipartimentoFunzionaleEnte = criteriaUpdate.from(DipartimentoFunzionaleEnte.class);
			Path<String> flagAccettazionePath = root_DipartimentoFunzionaleEnte.get(DipartimentoFunzionaleEnteField.FIELD_FLAG_ACCETTAZIONE);

			criteriaUpdate.set(flagAccettazionePath , flagAccettazione);
			criteriaUpdate.where(
				criteriaBuilder.equal(root_DipartimentoFunzionaleEnte.get(DipartimentoFunzionaleEnteField.FIELD_DIPARTIMENTO_FUNZIONALE).get(DipartimentoFunzionaleField.FIELD_KEY), keyDipartimentoFunzionale),
				criteriaBuilder.equal(root_DipartimentoFunzionaleEnte.get(DipartimentoFunzionaleEnteField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnte)
			);

			session.createQuery(criteriaUpdate).executeUpdate();
	        session.flush();
	        session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}