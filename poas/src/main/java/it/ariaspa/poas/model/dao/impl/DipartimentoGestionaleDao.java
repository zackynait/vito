package it.ariaspa.poas.model.dao.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.CriteriaUpdate;
import javax.persistence.criteria.Expression;
import javax.persistence.criteria.Path;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import org.springframework.util.CollectionUtils;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.model.dao.IDipartimentoGestionaleDao;
import it.ariaspa.poas.model.entities.DipartimentoGestionale;
import it.ariaspa.poas.model.generals.fields.AzioneField;
import it.ariaspa.poas.model.generals.fields.DipartimentoGestionaleField;
import it.ariaspa.poas.model.generals.fields.DirezioneField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.queries.PianoOrganizzativoSql;
import it.ariaspa.poas.model.generals.queries.parameters.PianoOrganizzativoParameter;
import oracle.jdbc.OracleTypes;

@Repository
public class DipartimentoGestionaleDao extends GenericDao implements IDipartimentoGestionaleDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
	private DataSource dataSource;

	@Override
	public Long getDipartimentiGestionaliCountByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyPianoOrganizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<DipartimentoGestionale> root_DipartimentoGestionale = criteriaQuery.from(DipartimentoGestionale.class);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(codiceFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_CODICE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(codiceFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(descrizioneFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DESCRIZIONE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(descrizioneFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(keyDirezioneFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DIREZIONE).get(DirezioneField.FIELD_KEY), keyDirezioneFilter));
			if (StringUtils.isNotEmpty(keyAzioneFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_AZIONE).get(AzioneField.FIELD_KEY), keyAzioneFilter));
			if (StringUtils.isNotEmpty(dataModificaDaFilter))
				predicates.add(criteriaBuilder.greaterThanOrEqualTo(criteriaBuilder.function("TRUNC", Date.class, criteriaBuilder.coalesce(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DATA_MODIFICA), root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DATA_INSERIMENTO))), DateUtils.parseDate(dataModificaDaFilter, GenericConstants.FORMAT_DATE_DEFAULT)));
			if (StringUtils.isNotEmpty(dataModificaAFilter))
				predicates.add(criteriaBuilder.lessThanOrEqualTo(criteriaBuilder.function("TRUNC", Date.class, criteriaBuilder.coalesce(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DATA_MODIFICA), root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DATA_INSERIMENTO))), DateUtils.parseDate(dataModificaAFilter, GenericConstants.FORMAT_DATE_DEFAULT)));
			predicates.add(criteriaBuilder.equal(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo));

			criteriaQuery.select(criteriaBuilder.count(root_DipartimentoGestionale));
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
	public Set<DipartimentoGestionale> getDipartimentiGestionaliByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoGestionale> criteriaQuery = criteriaBuilder.createQuery(DipartimentoGestionale.class);

			Root<DipartimentoGestionale> root_DipartimentoGestionale = criteriaQuery.from(DipartimentoGestionale.class);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(codiceFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_CODICE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(codiceFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(descrizioneFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DESCRIZIONE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(descrizioneFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(keyDirezioneFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DIREZIONE).get(DirezioneField.FIELD_KEY), keyDirezioneFilter));
			if (StringUtils.isNotEmpty(keyAzioneFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_AZIONE).get(AzioneField.FIELD_KEY), keyAzioneFilter));
			if (StringUtils.isNotEmpty(dataModificaDaFilter))
				predicates.add(criteriaBuilder.greaterThanOrEqualTo(criteriaBuilder.function("TRUNC", Date.class, criteriaBuilder.coalesce(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DATA_MODIFICA), root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DATA_INSERIMENTO))), DateUtils.parseDate(dataModificaDaFilter, GenericConstants.FORMAT_DATE_DEFAULT)));
			if (StringUtils.isNotEmpty(dataModificaAFilter))
				predicates.add(criteriaBuilder.lessThanOrEqualTo(criteriaBuilder.function("TRUNC", Date.class, criteriaBuilder.coalesce(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DATA_MODIFICA), root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DATA_INSERIMENTO))), DateUtils.parseDate(dataModificaAFilter, GenericConstants.FORMAT_DATE_DEFAULT)));
			predicates.add(criteriaBuilder.equal(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo));

			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_CODICE))
			);

			TypedQuery<DipartimentoGestionale> typedQuery = session.createQuery(criteriaQuery);
			typedQuery.setFirstResult((currentPage.intValue()-1)*Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)).intValue());
			typedQuery.setMaxResults(Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)));

			return new LinkedHashSet<>(typedQuery.getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<DipartimentoGestionale> getDipartimentiGestionaliByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoGestionale> criteriaQuery = criteriaBuilder.createQuery(DipartimentoGestionale.class);

			Root<DipartimentoGestionale> root_DipartimentoGestionale = criteriaQuery.from(DipartimentoGestionale.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public DipartimentoGestionale getDipartimentoGestionaleByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoGestionale> criteriaQuery = criteriaBuilder.createQuery(DipartimentoGestionale.class);

			Root<DipartimentoGestionale> root_DipartimentoGestionale = criteriaQuery.from(DipartimentoGestionale.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_KEY), key)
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

	@Override
	public DipartimentoGestionale getDipartimentoGestionaleByNaturalId(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoGestionale> criteriaQuery = criteriaBuilder.createQuery(DipartimentoGestionale.class);

			Root<DipartimentoGestionale> root_DipartimentoGestionale = criteriaQuery.from(DipartimentoGestionale.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo),
				criteriaBuilder.equal(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_CODICE), codiceDipartimento)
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
	
	@Override
	public DipartimentoGestionale getDipartimentoGestionalePreviousByNaturalId(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoGestionale> criteriaQuery = criteriaBuilder.createQuery(DipartimentoGestionale.class);

			Query query = session.createNativeQuery(PianoOrganizzativoSql.SQL_QUERY_PIANO_ORGANIZZATIVO_PREVIOUS_BY_KEY_PIANO_ORGANIZZATIVO);
			query.setParameter(PianoOrganizzativoParameter.PARAMETER_KEY_PIANO_ORGANIZZATIVO, keyPianoOrganizzativo);
			
			Root<DipartimentoGestionale> root_DipartimentoGestionale = criteriaQuery.from(DipartimentoGestionale.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), (String) query.getSingleResult()),
				criteriaBuilder.equal(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_CODICE), codiceDipartimento)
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
	public String generateProgressivo(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, DaoException {
		try {
			SimpleJdbcCall simpleJdbcCall = new SimpleJdbcCall(dataSource);
			simpleJdbcCall
				.withFunctionName("PS_PROGRESSIVO_DIPGEST_F")
				.declareParameters(
					new SqlOutParameter("RETURN", OracleTypes.VARCHAR),
					new SqlParameter("PARAM_POAS_KEY", OracleTypes.VARCHAR),
					new SqlParameter("PARAM_DIPARTIMENTO_COD", OracleTypes.VARCHAR)
				)
				.withoutProcedureColumnMetaDataAccess();

			MapSqlParameterSource sqlParameterSource = new MapSqlParameterSource();
			sqlParameterSource
				.addValue("PARAM_POAS_KEY", keyPianoOrganizzativo)
				.addValue("PARAM_DIPARTIMENTO_COD", codiceDipartimento);

			return simpleJdbcCall.executeFunction(String.class, sqlParameterSource);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void changeDataApprovazione(String keyPianoOrganizzativo, String dataApprovazione) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaUpdate<DipartimentoGestionale> criteriaUpdate = criteriaBuilder.createCriteriaUpdate(DipartimentoGestionale.class);

			Root<DipartimentoGestionale> root_DipartimentoGestionale = criteriaUpdate.from(DipartimentoGestionale.class);

			CriteriaBuilder.SimpleCase<String, String> flagApprovazioneDataAttuazioneCase = criteriaBuilder.selectCase(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_FLAG_APPROVAZIONE_DATA_ATTUAZIONE));
			CriteriaBuilder.SimpleCase<String, Date> dataAttuazioneCase = criteriaBuilder.selectCase(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_FLAG_APPROVAZIONE_DATA_ATTUAZIONE));
			CriteriaBuilder.SimpleCase<String, String> flagApprovazioneDataTermineCase = criteriaBuilder.selectCase(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_FLAG_APPROVAZIONE_DATA_TERMINE));
			CriteriaBuilder.SimpleCase<String, Date> dataTermineCase = criteriaBuilder.selectCase(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_FLAG_APPROVAZIONE_DATA_TERMINE));

			Expression<String> flagApprovazioneDataAttuazioneExpression = flagApprovazioneDataAttuazioneCase.when(GenericConstants.FLAG_Y, criteriaBuilder.nullLiteral(String.class)).otherwise(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_FLAG_APPROVAZIONE_DATA_ATTUAZIONE));
			Expression<Date> dataAttuazioneExpression =
					dataAttuazioneCase.when(GenericConstants.FLAG_Y, DateUtils.parseDate(dataApprovazione, GenericConstants.FORMAT_DATE_DEFAULT))
					.otherwise(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DATA_ATTUAZIONE));
			Expression<String> flagApprovazioneDataTermineExpression = flagApprovazioneDataTermineCase.when(GenericConstants.FLAG_Y, criteriaBuilder.nullLiteral(String.class)).otherwise(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_FLAG_APPROVAZIONE_DATA_TERMINE));
			Expression<Date> dataTermineExpression =
					dataTermineCase.when(GenericConstants.FLAG_Y, DateUtils.parseDate(dataApprovazione, GenericConstants.FORMAT_DATE_DEFAULT))
					.otherwise(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DATA_TERMINE));

			Path<String> flagApprovazioneDataAttuazionePath = root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_FLAG_APPROVAZIONE_DATA_ATTUAZIONE);
			Path<Date> dataAttuazionePath = root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DATA_ATTUAZIONE);
			Path<String> flagApprovazioneDataTerminePath = root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_FLAG_APPROVAZIONE_DATA_TERMINE);
			Path<Date> dataTerminePath = root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DATA_TERMINE);

			criteriaUpdate.set(flagApprovazioneDataAttuazionePath , flagApprovazioneDataAttuazioneExpression);
			criteriaUpdate.set(dataAttuazionePath, dataAttuazioneExpression);
			criteriaUpdate.set(flagApprovazioneDataTerminePath , flagApprovazioneDataTermineExpression);
			criteriaUpdate.set(dataTerminePath, dataTermineExpression);
			criteriaUpdate.where(
				criteriaBuilder.equal(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo)
			);

			session.createQuery(criteriaUpdate).executeUpdate();
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void insert(DipartimentoGestionale dipartimentoGestionale) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.save(dipartimentoGestionale);
			session.flush();
			session.clear();
		} catch (PersistenceException exception) {
			if (exception.getCause() instanceof ConstraintViolationException) {
				throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_ERROR_ENTITY_MALE_FOUND, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DIPARTIMENTO_GESTIONALE)}));
			}
			throw new DaoException(exception.getMessage(), exception.getCause());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void modify(DipartimentoGestionale dipartimentoGestionale) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			dipartimentoGestionale = (DipartimentoGestionale) session.merge(dipartimentoGestionale);
			
			session.saveOrUpdate(dipartimentoGestionale);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void delete(DipartimentoGestionale dipartimentoGestionale) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.remove(dipartimentoGestionale);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void deleteByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoGestionale> criteriaQuery = criteriaBuilder.createQuery(DipartimentoGestionale.class);

			Root<DipartimentoGestionale> root_DipartimentoGestionale = criteriaQuery.from(DipartimentoGestionale.class);
			criteriaQuery.select(root_DipartimentoGestionale);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo)
			);

			List<DipartimentoGestionale> dipartimentiGestionali = session.createQuery(criteriaQuery).getResultList();
	        if (!CollectionUtils.isEmpty(dipartimentiGestionali)) {
	        	for (DipartimentoGestionale dipartimentoGestionale : dipartimentiGestionali) {
	        		session.delete(dipartimentoGestionale);
	        	}
	        }

			session.flush();
	        session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}