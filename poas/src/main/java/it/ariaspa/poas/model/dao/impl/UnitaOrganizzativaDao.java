package it.ariaspa.poas.model.dao.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.CriteriaUpdate;
import javax.persistence.criteria.Expression;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Path;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.persistence.criteria.Subquery;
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
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.model.dao.IUnitaOrganizzativaDao;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.entities.Ente;
import it.ariaspa.poas.model.entities.PianoOrganizzativo;
import it.ariaspa.poas.model.entities.UnitaOrganizzativa;
import it.ariaspa.poas.model.entities.UnitaOrganizzativaRel;
import it.ariaspa.poas.model.entities.UnitaOrganizzativaSource;
import it.ariaspa.poas.model.generals.fields.ConfigField;
import it.ariaspa.poas.model.generals.fields.EnteField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.PresidioSourceField;
import it.ariaspa.poas.model.generals.fields.PresidioSourcePKField;
import it.ariaspa.poas.model.generals.fields.TipologiaEnteField;
import it.ariaspa.poas.model.generals.fields.TipologiaStrutturaField;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaField;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaRelField;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaSourceField;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaSourcePKField;
import it.ariaspa.poas.model.generals.queries.PianoOrganizzativoSql;
import it.ariaspa.poas.model.generals.queries.parameters.PianoOrganizzativoParameter;
import oracle.jdbc.OracleTypes;

@Repository
public class UnitaOrganizzativaDao extends GenericDao implements IUnitaOrganizzativaDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
	private DataSource dataSource;

	@Override
	public Set<UnitaOrganizzativa> getUnitaOrganizzativeByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<UnitaOrganizzativa> criteriaQuery = criteriaBuilder.createQuery(UnitaOrganizzativa.class);

			Root<UnitaOrganizzativa> root_UnitaOrganizzativa = criteriaQuery.from(UnitaOrganizzativa.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<UnitaOrganizzativa> getUnitaOrganizzativeAfferenti(String keyPianoOrganizzativo, String codiceDipartimentoGestionale) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<UnitaOrganizzativa> criteriaQuery = criteriaBuilder.createQuery(UnitaOrganizzativa.class);

			Subquery<String> subQuery_Config = criteriaQuery.subquery(String.class);
			Root<Config> root_Config = subQuery_Config.from(Config.class);

			subQuery_Config.select(root_Config.get(ConfigField.FIELD_CODICE_RIFERIMENTO));
			subQuery_Config.where(
				criteriaBuilder.equal(root_Config.get(ConfigField.FIELD_CODICE), ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_COMPLESSA)
			);

			Root<UnitaOrganizzativa> root_UnitaOrganizzativa = criteriaQuery.from(UnitaOrganizzativa.class);

			List<Predicate> predicates = new ArrayList<>();
			predicates.add(criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo));
			predicates.add(criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_CODICE_DIPARTIMENTO_GESTIONALE), codiceDipartimentoGestionale));
			predicates.add(criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_TIPOLOGIA_STRUTTURA).get(TipologiaStrutturaField.FIELD_KEY), subQuery_Config));

			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_CODICE_DIPARTIMENTO_GESTIONALE)),
				criteriaBuilder.asc(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<UnitaOrganizzativa> getUnitaOrganizzativeAfferenti(String keyPianoOrganizzativo, String codiceDipartimentoGestionale, String codiceTipologiaStruttura, Timestamp dataInserimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<UnitaOrganizzativa> criteriaQuery = criteriaBuilder.createQuery(UnitaOrganizzativa.class);

			Subquery<String> subQuery_Config = criteriaQuery.subquery(String.class);
			Root<Config> root_Config = subQuery_Config.from(Config.class);

			subQuery_Config.select(root_Config.get(ConfigField.FIELD_CODICE_RIFERIMENTO));
			subQuery_Config.where(
				criteriaBuilder.equal(root_Config.get(ConfigField.FIELD_CODICE), ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_COMPLESSA)
			);

			Root<UnitaOrganizzativa> root_UnitaOrganizzativa = criteriaQuery.from(UnitaOrganizzativa.class);

			List<Predicate> predicates = new ArrayList<>();
			predicates.add(criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo));
			predicates.add(criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_CODICE_DIPARTIMENTO_GESTIONALE), codiceDipartimentoGestionale));
			predicates.add(criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_TIPOLOGIA_STRUTTURA).get(TipologiaStrutturaField.FIELD_KEY), subQuery_Config));
			if (StringUtils.isNotEmpty(codiceTipologiaStruttura) && (StringUtils.equals(codiceTipologiaStruttura, ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_SEMPLICE_DISTRETTUALE) || StringUtils.equals(codiceTipologiaStruttura, ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_ARTICOLAZIONI))) {
				CriteriaQuery<String> criteriaQuery_CodiceTipologiaEnte = criteriaBuilder.createQuery(String.class);

				Root<PianoOrganizzativo> root_PianoOrganizzativo = criteriaQuery_CodiceTipologiaEnte.from(PianoOrganizzativo.class);
				Join<PianoOrganizzativo, Ente> join_PianoOrganizzativo_Ente = root_PianoOrganizzativo.join(PianoOrganizzativoField.FIELD_ENTE, JoinType.INNER);

				criteriaQuery_CodiceTipologiaEnte.select(join_PianoOrganizzativo_Ente.get(EnteField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_CODICE));
				criteriaQuery_CodiceTipologiaEnte.where(
					criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo)
				);

				String codiceTipologiaEnte = session.createQuery(criteriaQuery_CodiceTipologiaEnte).getSingleResult();

				Subquery<String> subQuery_UnitaOrganizzativaSource = criteriaQuery.subquery(String.class);
				Root<UnitaOrganizzativaSource> root_UnitaOrganizzativaSource = subQuery_UnitaOrganizzativaSource.from(UnitaOrganizzativaSource.class);

				subQuery_UnitaOrganizzativaSource.select(root_UnitaOrganizzativaSource.get(UnitaOrganizzativaSourceField.FIELD_UNITA_ORGANIZZATIVA_SOURCE_PK).get(UnitaOrganizzativaSourcePKField.FIELD_CODICE)).distinct(true);
				subQuery_UnitaOrganizzativaSource.where(
					criteriaBuilder.equal(root_UnitaOrganizzativaSource.get(UnitaOrganizzativaSourceField.FIELD_UNITA_ORGANIZZATIVA_SOURCE_PK).get(UnitaOrganizzativaSourcePKField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_CODICE), codiceTipologiaEnte),
					criteriaBuilder.equal(root_UnitaOrganizzativaSource.get(UnitaOrganizzativaSourceField.FIELD_FLAG_DISTRETTO), GenericConstants.FLAG_Y),
					criteriaBuilder.between(
						criteriaBuilder.literal(new Date(dataInserimento.getTime())),
						root_UnitaOrganizzativaSource.get(UnitaOrganizzativaSourceField.FIELD_UNITA_ORGANIZZATIVA_SOURCE_PK).get(UnitaOrganizzativaSourcePKField.FIELD_DATA_INIZIO_VALIDITA),
						root_UnitaOrganizzativaSource.get(UnitaOrganizzativaSourceField.FIELD_UNITA_ORGANIZZATIVA_SOURCE_PK).get(UnitaOrganizzativaSourcePKField.FIELD_DATA_FINE_VALIDITA)
					)
				);

				predicates.add(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_UNITA_ORGANIZZATIVA_SOURCE).get(UnitaOrganizzativaSourceField.FIELD_UNITA_ORGANIZZATIVA_SOURCE_PK).get(UnitaOrganizzativaSourcePKField.FIELD_CODICE).in(subQuery_UnitaOrganizzativaSource));
			}

			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_CODICE_DIPARTIMENTO_GESTIONALE)),
				criteriaBuilder.asc(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public UnitaOrganizzativa getUnitaOrganizzativaByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<UnitaOrganizzativa> criteriaQuery = criteriaBuilder.createQuery(UnitaOrganizzativa.class);

			Root<UnitaOrganizzativa> root_UnitaOrganizzativa = criteriaQuery.from(UnitaOrganizzativa.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_KEY), key)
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
	public UnitaOrganizzativa getUnitaOrganizzativaByNaturalId(String keyPianoOrganizzativo, String codiceUnitaOrganizzativa, String codicePresidio) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<UnitaOrganizzativa> criteriaQuery = criteriaBuilder.createQuery(UnitaOrganizzativa.class);

			Root<UnitaOrganizzativa> root_UnitaOrganizzativa = criteriaQuery.from(UnitaOrganizzativa.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo),
				criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_CODICE), codiceUnitaOrganizzativa),
				criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_PRESIDIO_SOURCE).get(PresidioSourceField.FIELD_PRESIDIO_SOURCE_PK).get(PresidioSourcePKField.FIELD_CODICE), codicePresidio)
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
	public UnitaOrganizzativa getUnitaOrganizzativaPreviousByNaturalId(String keyPianoOrganizzativo, String codiceUnitaOrganizzativa, String codicePresidio) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<UnitaOrganizzativa> criteriaQuery = criteriaBuilder.createQuery(UnitaOrganizzativa.class);

			Query query = session.createNativeQuery(PianoOrganizzativoSql.SQL_QUERY_PIANO_ORGANIZZATIVO_PREVIOUS_BY_KEY_PIANO_ORGANIZZATIVO);
			query.setParameter(PianoOrganizzativoParameter.PARAMETER_KEY_PIANO_ORGANIZZATIVO, keyPianoOrganizzativo);
			
			Root<UnitaOrganizzativa> root_UnitaOrganizzativa = criteriaQuery.from(UnitaOrganizzativa.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), (String) query.getSingleResult()),
				criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_CODICE), codiceUnitaOrganizzativa),
				criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_PRESIDIO_SOURCE).get(PresidioSourceField.FIELD_PRESIDIO_SOURCE_PK).get(PresidioSourcePKField.FIELD_CODICE), codicePresidio)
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
	public String generateProgressivo(String keyPianoOrganizzativo, String codicePresidio, String codiceUnitaOrganizzativa) throws ApplicationException, DaoException {
		try {
			SimpleJdbcCall simpleJdbcCall = new SimpleJdbcCall(dataSource);
			simpleJdbcCall
				.withFunctionName("PS_PROGRESSIVO_UORG_F")
				.declareParameters(
					new SqlOutParameter("RETURN", OracleTypes.VARCHAR),
					new SqlParameter("PARAM_POAS_KEY", OracleTypes.VARCHAR),
					new SqlParameter("PARAM_STRUTTURA_COD", OracleTypes.VARCHAR),
					new SqlParameter("PARAM_PRESIDIO_COD", OracleTypes.VARCHAR)
				)
				.withoutProcedureColumnMetaDataAccess();

			MapSqlParameterSource sqlParameterSource = new MapSqlParameterSource();
			sqlParameterSource
				.addValue("PARAM_POAS_KEY", keyPianoOrganizzativo)
				.addValue("PARAM_STRUTTURA_COD", codiceUnitaOrganizzativa)
				.addValue("PARAM_PRESIDIO_COD", codicePresidio);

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
			CriteriaUpdate<UnitaOrganizzativa> criteriaUpdate = criteriaBuilder.createCriteriaUpdate(UnitaOrganizzativa.class);

			Root<UnitaOrganizzativa> root_UnitaOrganizzativa = criteriaUpdate.from(UnitaOrganizzativa.class);

			CriteriaBuilder.SimpleCase<String, String> flagApprovazioneDataAttuazioneCase = criteriaBuilder.selectCase(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_FLAG_APPROVAZIONE_DATA_ATTUAZIONE));
			CriteriaBuilder.SimpleCase<String, Date> dataAttuazioneCase = criteriaBuilder.selectCase(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_FLAG_APPROVAZIONE_DATA_ATTUAZIONE));
			CriteriaBuilder.SimpleCase<String, String> flagApprovazioneDataTermineCase = criteriaBuilder.selectCase(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_FLAG_APPROVAZIONE_DATA_TERMINE));
			CriteriaBuilder.SimpleCase<String, Date> dataTermineCase = criteriaBuilder.selectCase(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_FLAG_APPROVAZIONE_DATA_TERMINE));

			Expression<String> flagApprovazioneDataAttuazioneExpression = flagApprovazioneDataAttuazioneCase.when(GenericConstants.FLAG_Y, criteriaBuilder.nullLiteral(String.class)).otherwise(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_FLAG_APPROVAZIONE_DATA_ATTUAZIONE));
			Expression<Date> dataAttuazioneExpression =
					dataAttuazioneCase.when(GenericConstants.FLAG_Y, DateUtils.parseDate(dataApprovazione, GenericConstants.FORMAT_DATE_DEFAULT))
					.otherwise(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_DATA_ATTUAZIONE));
			Expression<String> flagApprovazioneDataTermineExpression = flagApprovazioneDataTermineCase.when(GenericConstants.FLAG_Y, criteriaBuilder.nullLiteral(String.class)).otherwise(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_FLAG_APPROVAZIONE_DATA_TERMINE));
			Expression<Date> dataTermineExpression =
					dataTermineCase.when(GenericConstants.FLAG_Y, DateUtils.parseDate(dataApprovazione, GenericConstants.FORMAT_DATE_DEFAULT))
					.otherwise(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_DATA_TERMINE));

			Path<String> flagApprovazioneDataAttuazionePath = root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_FLAG_APPROVAZIONE_DATA_ATTUAZIONE);
			Path<Date> dataAttuazionePath = root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_DATA_ATTUAZIONE);
			Path<String> flagApprovazioneDataTerminePath = root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_FLAG_APPROVAZIONE_DATA_TERMINE);
			Path<Date> dataTerminePath = root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_DATA_TERMINE);

			criteriaUpdate.set(flagApprovazioneDataAttuazionePath , flagApprovazioneDataAttuazioneExpression);
			criteriaUpdate.set(dataAttuazionePath, dataAttuazioneExpression);
			criteriaUpdate.set(flagApprovazioneDataTerminePath , flagApprovazioneDataTermineExpression);
			criteriaUpdate.set(dataTerminePath, dataTermineExpression);
			criteriaUpdate.where(
				criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo)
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
	public void changeUnitaOrganizzativaLivello2ByUnitaOrganizzativaLivello1(String keyUnitaOrganizzativaLivello1, String codiceDipartimentoGestionale, String username) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaUpdate<UnitaOrganizzativa> criteriaUpdate = criteriaBuilder.createCriteriaUpdate(UnitaOrganizzativa.class);

			CriteriaQuery<String> criteriaQuery = criteriaBuilder.createQuery(String.class);
			Subquery<String> subQuery_UnitaOrganizzativaRel = criteriaQuery.subquery(String.class);
			
			Root<UnitaOrganizzativaRel> root_UnitaOrganizzativaRel = subQuery_UnitaOrganizzativaRel.from(UnitaOrganizzativaRel.class);
			subQuery_UnitaOrganizzativaRel.select(root_UnitaOrganizzativaRel.get(UnitaOrganizzativaRelField.FIELD_UNITA_ORGANIZZATIVA_LIVELLO_2).get(UnitaOrganizzativaField.FIELD_KEY));
			subQuery_UnitaOrganizzativaRel.where(
				criteriaBuilder.equal(root_UnitaOrganizzativaRel.get(UnitaOrganizzativaRelField.FIELD_UNITA_ORGANIZZATIVA_LIVELLO_1).get(UnitaOrganizzativaField.FIELD_KEY), keyUnitaOrganizzativaLivello1)
			);
			
			Root<UnitaOrganizzativa> root_UnitaOrganizzativa = criteriaUpdate.from(UnitaOrganizzativa.class);
			criteriaUpdate.set(UnitaOrganizzativaField.FIELD_CODICE_DIPARTIMENTO_GESTIONALE , codiceDipartimentoGestionale);
			criteriaUpdate.set(UnitaOrganizzativaField.FIELD_UTENTE_MODIFICA , username);
			criteriaUpdate.where(
				criteriaBuilder.in(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_KEY)).value(subQuery_UnitaOrganizzativaRel)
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
	public void insert(UnitaOrganizzativa unitaOrganizzativa) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.save(unitaOrganizzativa);
			session.flush();
			session.clear();
		} catch (PersistenceException exception) {
			if (exception.getCause() instanceof ConstraintViolationException) {
				throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_ERROR_ENTITY_FEMALE_FOUND, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_STRUTTURA)}));
			}
			throw new DaoException(exception.getMessage(), exception.getCause());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void modify(UnitaOrganizzativa unitaOrganizzativa) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			unitaOrganizzativa = (UnitaOrganizzativa) session.merge(unitaOrganizzativa);

			session.saveOrUpdate(unitaOrganizzativa);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void delete(UnitaOrganizzativa unitaOrganizzativa) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.remove(unitaOrganizzativa);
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
			CriteriaQuery<UnitaOrganizzativa> criteriaQuery = criteriaBuilder.createQuery(UnitaOrganizzativa.class);

			Root<UnitaOrganizzativa> root_UnitaOrganizzativa = criteriaQuery.from(UnitaOrganizzativa.class);
			criteriaQuery.select(root_UnitaOrganizzativa);
			criteriaQuery.where(
				criteriaBuilder.equal(root_UnitaOrganizzativa.get(UnitaOrganizzativaField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo)
			);

			List<UnitaOrganizzativa> unitaOrganizzative = session.createQuery(criteriaQuery).getResultList();
	        if (!CollectionUtils.isEmpty(unitaOrganizzative)) {
	        	for (UnitaOrganizzativa unitaOrganizzativa : unitaOrganizzative) {
	        		session.delete(unitaOrganizzativa);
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