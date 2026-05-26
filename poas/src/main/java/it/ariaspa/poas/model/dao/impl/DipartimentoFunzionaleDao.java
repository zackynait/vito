package it.ariaspa.poas.model.dao.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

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
import javax.persistence.criteria.Subquery;
import javax.sql.DataSource;

import org.apache.commons.collections4.CollectionUtils;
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

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.model.dao.IDipartimentoFunzionaleDao;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.entities.DipartimentoFunzionale;
import it.ariaspa.poas.model.generals.fields.AzioneField;
import it.ariaspa.poas.model.generals.fields.CategoriaField;
import it.ariaspa.poas.model.generals.fields.ConfigField;
import it.ariaspa.poas.model.generals.fields.DipartimentoFunzionaleField;
import it.ariaspa.poas.model.generals.fields.DirezioneField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.queries.PianoOrganizzativoSql;
import it.ariaspa.poas.model.generals.queries.parameters.PianoOrganizzativoParameter;
import oracle.jdbc.OracleTypes;

@Repository
public class DipartimentoFunzionaleDao extends GenericDao implements IDipartimentoFunzionaleDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
	private DataSource dataSource;

	@Override
	public Long getDipartimentiFunzionaliCountByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<DipartimentoFunzionale> root_DipartimentoFunzionale = criteriaQuery.from(DipartimentoFunzionale.class);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(codiceFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_CODICE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(codiceFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(descrizioneFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DESCRIZIONE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(descrizioneFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(keyDirezioneFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DIREZIONE).get(DirezioneField.FIELD_KEY), keyDirezioneFilter));
			if (StringUtils.isNotEmpty(keyAzioneFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_AZIONE).get(AzioneField.FIELD_KEY), keyAzioneFilter));
			if (StringUtils.isNotEmpty(dataModificaDaFilter))
				predicates.add(criteriaBuilder.greaterThanOrEqualTo(criteriaBuilder.function("TRUNC", Date.class, criteriaBuilder.coalesce(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DATA_MODIFICA), root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DATA_INSERIMENTO))), DateUtils.parseDate(dataModificaDaFilter, GenericConstants.FORMAT_DATE_DEFAULT)));
			if (StringUtils.isNotEmpty(dataModificaAFilter))
				predicates.add(criteriaBuilder.lessThanOrEqualTo(criteriaBuilder.function("TRUNC", Date.class, criteriaBuilder.coalesce(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DATA_MODIFICA), root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DATA_INSERIMENTO))), DateUtils.parseDate(dataModificaAFilter, GenericConstants.FORMAT_DATE_DEFAULT)));
			predicates.add(criteriaBuilder.equal(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_CATEGORIA).get(CategoriaField.FIELD_KEY), keyCategoria));
			predicates.add(criteriaBuilder.equal(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo));

			criteriaQuery.select(criteriaBuilder.count(root_DipartimentoFunzionale));
			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));

			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Long getDipartimentoFunzionaleByNaturalIdCount(String keyPianoOrganizzativo, String codice) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<DipartimentoFunzionale> root_DipartimentoFunzionale = criteriaQuery.from(DipartimentoFunzionale.class);
			criteriaQuery.select(criteriaBuilder.count(root_DipartimentoFunzionale));
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo),
				criteriaBuilder.equal(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_CODICE), codice)
			);

			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Collection<DipartimentoFunzionale> getDipartimentiFunzionaliByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoFunzionale> criteriaQuery = criteriaBuilder.createQuery(DipartimentoFunzionale.class);

			Root<DipartimentoFunzionale> root_DipartimentoFunzionale = criteriaQuery.from(DipartimentoFunzionale.class);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(codiceFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_CODICE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(codiceFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(descrizioneFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DESCRIZIONE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(descrizioneFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(keyDirezioneFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DIREZIONE).get(DirezioneField.FIELD_KEY), keyDirezioneFilter));
			if (StringUtils.isNotEmpty(keyAzioneFilter))
				predicates.add(criteriaBuilder.like(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_AZIONE).get(AzioneField.FIELD_KEY), keyAzioneFilter));
			if (StringUtils.isNotEmpty(dataModificaDaFilter))
				predicates.add(criteriaBuilder.greaterThanOrEqualTo(criteriaBuilder.function("TRUNC", Date.class, criteriaBuilder.coalesce(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DATA_MODIFICA), root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DATA_INSERIMENTO))), DateUtils.parseDate(dataModificaDaFilter, GenericConstants.FORMAT_DATE_DEFAULT)));
			if (StringUtils.isNotEmpty(dataModificaAFilter))
				predicates.add(criteriaBuilder.lessThanOrEqualTo(criteriaBuilder.function("TRUNC", Date.class, criteriaBuilder.coalesce(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DATA_MODIFICA), root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DATA_INSERIMENTO))), DateUtils.parseDate(dataModificaAFilter, GenericConstants.FORMAT_DATE_DEFAULT)));
			predicates.add(criteriaBuilder.equal(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_CATEGORIA).get(CategoriaField.FIELD_KEY), keyCategoria));
			predicates.add(criteriaBuilder.equal(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo));

			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_CODICE))
			);

			TypedQuery<DipartimentoFunzionale> typedQuery = session.createQuery(criteriaQuery);
			typedQuery.setFirstResult((currentPage.intValue()-1)*Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)).intValue());
			typedQuery.setMaxResults(Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)));

			return new LinkedList<>(typedQuery.getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public DipartimentoFunzionale getDipartimentoFunzionaleByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoFunzionale> criteriaQuery = criteriaBuilder.createQuery(DipartimentoFunzionale.class);

			Root<DipartimentoFunzionale> root_DipartimentoFunzionale = criteriaQuery.from(DipartimentoFunzionale.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_KEY), key)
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
	public DipartimentoFunzionale getDipartimentoFunzionaleByNaturalId(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoFunzionale> criteriaQuery = criteriaBuilder.createQuery(DipartimentoFunzionale.class);

			Root<DipartimentoFunzionale> root_DipartimentoFunzionale = criteriaQuery.from(DipartimentoFunzionale.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo),
				criteriaBuilder.equal(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_CODICE), codiceDipartimento)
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
	public DipartimentoFunzionale getDipartimentoFunzionalePreviousByNaturalId(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoFunzionale> criteriaQuery = criteriaBuilder.createQuery(DipartimentoFunzionale.class);

			Query query = session.createNativeQuery(PianoOrganizzativoSql.SQL_QUERY_PIANO_ORGANIZZATIVO_PREVIOUS_BY_KEY_PIANO_ORGANIZZATIVO);
			query.setParameter(PianoOrganizzativoParameter.PARAMETER_KEY_PIANO_ORGANIZZATIVO, keyPianoOrganizzativo);
			
			Root<DipartimentoFunzionale> root_DipartimentoFunzionale = criteriaQuery.from(DipartimentoFunzionale.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), (String) query.getSingleResult()),
				criteriaBuilder.equal(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_CODICE), codiceDipartimento)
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
	public String generateProgressivo(String keyPianoOrganizzativo, String codiceDipartimento, String keyCategoria) throws ApplicationException, DaoException {
		try {
			SimpleJdbcCall simpleJdbcCall = new SimpleJdbcCall(dataSource);
			simpleJdbcCall
				.withFunctionName("PS_PROGRESSIVO_DIPFUNZ_F")
				.declareParameters(
					new SqlOutParameter("RETURN", OracleTypes.VARCHAR),
					new SqlParameter("PARAM_POAS_KEY", OracleTypes.VARCHAR),
					new SqlParameter("PARAM_DIPARTIMENTO_COD", OracleTypes.VARCHAR),
					new SqlParameter("PARAM_CATEGORIA_KEY", OracleTypes.VARCHAR)
				)
				.withoutProcedureColumnMetaDataAccess();

			MapSqlParameterSource sqlParameterSource = new MapSqlParameterSource();
			sqlParameterSource
				.addValue("PARAM_POAS_KEY", keyPianoOrganizzativo)
				.addValue("PARAM_DIPARTIMENTO_COD", codiceDipartimento)
				.addValue("PARAM_CATEGORIA_KEY", keyCategoria);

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
			CriteriaUpdate<DipartimentoFunzionale> criteriaUpdate = criteriaBuilder.createCriteriaUpdate(DipartimentoFunzionale.class);

			Root<DipartimentoFunzionale> root_DipartimentoFunzionale = criteriaUpdate.from(DipartimentoFunzionale.class);

			CriteriaBuilder.SimpleCase<String, String> flagApprovazioneDataAttuazioneCase = criteriaBuilder.selectCase(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_FLAG_APPROVAZIONE_DATA_ATTUAZIONE));
			CriteriaBuilder.SimpleCase<String, Date> dataAttuazioneCase = criteriaBuilder.selectCase(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_FLAG_APPROVAZIONE_DATA_ATTUAZIONE));
			CriteriaBuilder.SimpleCase<String, String> flagApprovazioneDataTermineCase = criteriaBuilder.selectCase(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_FLAG_APPROVAZIONE_DATA_TERMINE));
			CriteriaBuilder.SimpleCase<String, Date> dataTermineCase = criteriaBuilder.selectCase(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_FLAG_APPROVAZIONE_DATA_TERMINE));

			Expression<String> flagApprovazioneDataAttuazioneExpression = flagApprovazioneDataAttuazioneCase.when(GenericConstants.FLAG_Y, criteriaBuilder.nullLiteral(String.class)).otherwise(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_FLAG_APPROVAZIONE_DATA_ATTUAZIONE));
			Expression<Date> dataAttuazioneExpression =
					dataAttuazioneCase.when(GenericConstants.FLAG_Y, DateUtils.parseDate(dataApprovazione, GenericConstants.FORMAT_DATE_DEFAULT))
					.otherwise(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DATA_ATTUAZIONE));
			Expression<String> flagApprovazioneDataTermineExpression = flagApprovazioneDataTermineCase.when(GenericConstants.FLAG_Y, criteriaBuilder.nullLiteral(String.class)).otherwise(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_FLAG_APPROVAZIONE_DATA_TERMINE));
			Expression<Date> dataTermineExpression =
					dataTermineCase.when(GenericConstants.FLAG_Y, DateUtils.parseDate(dataApprovazione, GenericConstants.FORMAT_DATE_DEFAULT))
					.otherwise(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DATA_TERMINE));

			Path<String> flagApprovazioneDataAttuazionePath = root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_FLAG_APPROVAZIONE_DATA_ATTUAZIONE);
			Path<Date> dataAttuazionePath = root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DATA_ATTUAZIONE);
			Path<String> flagApprovazioneDataTerminePath = root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_FLAG_APPROVAZIONE_DATA_TERMINE);
			Path<Date> dataTerminePath = root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_DATA_TERMINE);

			criteriaUpdate.set(flagApprovazioneDataAttuazionePath , flagApprovazioneDataAttuazioneExpression);
			criteriaUpdate.set(dataAttuazionePath, dataAttuazioneExpression);
			criteriaUpdate.set(flagApprovazioneDataTerminePath , flagApprovazioneDataTermineExpression);
			criteriaUpdate.set(dataTerminePath, dataTermineExpression);
			criteriaUpdate.where(
				criteriaBuilder.equal(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo)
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
	public void insert(DipartimentoFunzionale dipartimentoFunzionale) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.save(dipartimentoFunzionale);
			session.flush();
			session.clear();
		} catch (PersistenceException exception) {
			if (exception.getCause() instanceof ConstraintViolationException) {
				throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_ERROR_ENTITY_MALE_FOUND, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DIPARTIMENTO_FUNZIONALE)}));
			}
			throw new DaoException(exception.getMessage(), exception.getCause());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void modify(DipartimentoFunzionale dipartimentoFunzionale) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			dipartimentoFunzionale = (DipartimentoFunzionale) session.merge(dipartimentoFunzionale);

			session.saveOrUpdate(dipartimentoFunzionale);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void delete(DipartimentoFunzionale dipartimentoFunzionale) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.remove(dipartimentoFunzionale);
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
			CriteriaQuery<DipartimentoFunzionale> criteriaQuery = criteriaBuilder.createQuery(DipartimentoFunzionale.class);

			Subquery<String> subQuery_Config = criteriaQuery.subquery(String.class);
			Root<Config> root_Config = subQuery_Config.from(Config.class);

			subQuery_Config.select(root_Config.get(ConfigField.FIELD_CODICE_RIFERIMENTO));
			subQuery_Config.where(
				criteriaBuilder.equal(root_Config.get(ConfigField.FIELD_CODICE), ConfigConstants.CONFIG_CODICE_CATEGORIA_DIP_FUNZIONALE_AZIENDALE)
			);

			Root<DipartimentoFunzionale> root_DipartimentoFunzionale = criteriaQuery.from(DipartimentoFunzionale.class);
			criteriaQuery.select(root_DipartimentoFunzionale);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo),
				criteriaBuilder.equal(root_DipartimentoFunzionale.get(DipartimentoFunzionaleField.FIELD_CATEGORIA).get(CategoriaField.FIELD_KEY), subQuery_Config)
			);

			List<DipartimentoFunzionale> dipartimentiFunzionali = session.createQuery(criteriaQuery).getResultList();
	        if (!CollectionUtils.isEmpty(dipartimentiFunzionali)) {
	        	for (DipartimentoFunzionale dipartimentoFunzionale : dipartimentiFunzionali) {
	        		session.delete(dipartimentoFunzionale);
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