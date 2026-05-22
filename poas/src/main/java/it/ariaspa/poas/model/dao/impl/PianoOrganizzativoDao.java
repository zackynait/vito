package it.ariaspa.poas.model.dao.impl;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Struct;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.CriteriaUpdate;
import javax.persistence.criteria.Path;
import javax.persistence.criteria.Root;
import javax.sql.DataSource;

import org.apache.commons.collections.Closure;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.jdbc.core.support.AbstractSqlTypeValue;
import org.springframework.stereotype.Repository;

import com.google.common.collect.Multimap;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.ModelConstants;
import it.ariaspa.poas.model.dao.IPianoOrganizzativoDao;
import it.ariaspa.poas.model.entities.PianoOrganizzativo;
import it.ariaspa.poas.model.generals.fields.EnteField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.StatoField;
import it.ariaspa.poas.model.generals.fields.TempoField;
import it.ariaspa.poas.model.generals.fields.VersioneField;
import it.ariaspa.poas.model.generals.procedures.PianoOrganizzativoProcedure;
import it.ariaspa.poas.model.generals.queries.PianoOrganizzativoSql;
import it.ariaspa.poas.model.generals.queries.parameters.PianoOrganizzativoParameter;
import oracle.jdbc.OracleConnection;
import oracle.jdbc.OracleTypes;

@Repository
public class PianoOrganizzativoDao extends GenericDao implements IPianoOrganizzativoDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
	private DataSource dataSource;

	@Override
	public Set<PianoOrganizzativo> getPianiOrganizzativiByKeyEnte(String keyEnte) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<PianoOrganizzativo> criteriaQuery = criteriaBuilder.createQuery(PianoOrganizzativo.class);

			Root<PianoOrganizzativo> root_PianoOrganizzativo = criteriaQuery.from(PianoOrganizzativo.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnte)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.desc(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_TEMPO).get(TempoField.FIELD_PERIODO_DA)),
				criteriaBuilder.desc(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_VERSIONE).get(VersioneField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public PianoOrganizzativo getPianoOrganizzativoByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<PianoOrganizzativo> criteriaQuery = criteriaBuilder.createQuery(PianoOrganizzativo.class);

			Root<PianoOrganizzativo> root_PianoOrganizzativo = criteriaQuery.from(PianoOrganizzativo.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_KEY), key)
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
	public PianoOrganizzativo getLastPianoOrganizzativoByKeyEnte(String keyEnte) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			Query query = session.createNativeQuery(PianoOrganizzativoSql.SQL_QUERY_ULTIMO_PIANO_ORGANIZZATIVO_BY_KEY_ENTE);
			query.setParameter(PianoOrganizzativoParameter.PARAMETER_KEY_ENTE, keyEnte);

			return getPianoOrganizzativoByKey((String) query.getSingleResult());
		} catch (NoResultException exception) {
			logger.warn(exception.getMessage());
			return null;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public PianoOrganizzativo getLastPianoOrganizzativoByCriteria(String keyEnte, String keyStatoIniziale) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<PianoOrganizzativo> criteriaQuery = criteriaBuilder.createQuery(PianoOrganizzativo.class);

			Root<PianoOrganizzativo> root_PianoOrganizzativo = criteriaQuery.from(PianoOrganizzativo.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnte),
				criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_STATO).get(StatoField.FIELD_KEY), keyStatoIniziale)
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
	public Long controlPianoOrganizzativo(String keyPianoOrganizzativo, String codiceProcesso, String username) throws ApplicationException, DaoException {
		try {
			SimpleJdbcCall simpleJdbcCall = new SimpleJdbcCall(dataSource);
			simpleJdbcCall
				.withProcedureName(PianoOrganizzativoProcedure.PROCEDURE_CONTROLLO_PIANO_ORGANIZZATIVO)
				.declareParameters(
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_POAS_KEY, OracleTypes.VARCHAR),
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_CTRL_UUID, OracleTypes.VARCHAR),
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_DATETIME, OracleTypes.TIMESTAMP),
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_USERNAME, OracleTypes.VARCHAR),
					new SqlOutParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_RESULT_VALUE, OracleTypes.BIGINT)
				)
				.withoutProcedureColumnMetaDataAccess();

			MapSqlParameterSource sqlParameterSource = new MapSqlParameterSource();
			sqlParameterSource
				.addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_POAS_KEY, keyPianoOrganizzativo)
				.addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_CTRL_UUID, codiceProcesso)
				.addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_DATETIME, new Timestamp(System.currentTimeMillis()))
				.addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_USERNAME, username);

			logger.info("[LOG CONFERMA PIANO ORGANIZZATIVO] Parametri procedura controllo - Key POAS: " + keyPianoOrganizzativo + ", Codice Processo: " + codiceProcesso + ", Username: " + username + ", Timestamp: " + new Timestamp(System.currentTimeMillis()));

			Long result = simpleJdbcCall.executeObject(Long.class, sqlParameterSource);
			logger.info("La procedura di controllo ha restituito il codice: " + result);

			return result;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void changeStatusPianiOrganizzativi(String keyPianoOrganizzativo, String keyStato, String username) throws ApplicationException, DaoException {
		try {
			logger.info("[LOG CONFERMA PIANO ORGANIZZATIVO] Inizio cambio stato - Key Piano: " + keyPianoOrganizzativo + ", Nuovo Stato: " + keyStato + ", Username: " + username);
			
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaUpdate<PianoOrganizzativo> criteriaUpdate = criteriaBuilder.createCriteriaUpdate(PianoOrganizzativo.class);

			Root<PianoOrganizzativo> root_PianoOrganizzativo = criteriaUpdate.from(PianoOrganizzativo.class);

			Path<String> statoPath = root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_STATO).get(StatoField.FIELD_KEY);
			Path<Timestamp> dataModificaPath = root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_DATA_MODIFICA);
			Path<String> utenteModificaPath = root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_UTENTE_MODIFICA);

			criteriaUpdate.set(statoPath , keyStato);
			criteriaUpdate.set(dataModificaPath , new Timestamp(System.currentTimeMillis()));
			criteriaUpdate.set(utenteModificaPath , username);
			criteriaUpdate.where(
				criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo)
			);

			session.createQuery(criteriaUpdate).executeUpdate();
		    session.flush();
		    session.clear();
		    
		    logger.info("[LOG CONFERMA PIANO ORGANIZZATIVO] Cambio stato completato - Key Piano: " + keyPianoOrganizzativo + ", Nuovo Stato: " + keyStato);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void changeStatusPianiOrganizzativi(String keyPianoOrganizzativo, String keyStato, String dataApprovazione, String codiceProcessoDelibera, String numeroDelibera, String username) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaUpdate<PianoOrganizzativo> criteriaUpdate = criteriaBuilder.createCriteriaUpdate(PianoOrganizzativo.class);

			Root<PianoOrganizzativo> root_PianoOrganizzativo = criteriaUpdate.from(PianoOrganizzativo.class);

			Path<String> statoPath = root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_STATO).get(StatoField.FIELD_KEY);
			Path<String> statoApprovazionePath = root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_STATO_APPROVAZIONE).get(StatoField.FIELD_KEY);
			Path<Date> dataApprovazionePath = root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_DATA_APPROVAZIONE);
			Path<String> uuidDeliberaPath = root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_CODICE_PROCESSO_DELIBERA);
			Path<String> numeroDeliberaPath = root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_NUMERO_DELIBERA);
			Path<Timestamp> dataModificaPath = root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_DATA_MODIFICA);
			Path<String> utenteModificaPath = root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_UTENTE_MODIFICA);

			criteriaUpdate.set(statoPath , keyStato);
			criteriaUpdate.set(statoApprovazionePath , keyStato);
			criteriaUpdate.set(dataApprovazionePath , DateUtils.parseDate(dataApprovazione, GenericConstants.FORMAT_DATE_DEFAULT));
			criteriaUpdate.set(uuidDeliberaPath , codiceProcessoDelibera);
			criteriaUpdate.set(numeroDeliberaPath , numeroDelibera);
			criteriaUpdate.set(dataModificaPath , new Timestamp(System.currentTimeMillis()));
			criteriaUpdate.set(utenteModificaPath , username);
			criteriaUpdate.where(
				criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo)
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
	public Long insert(Integer scelta, Integer periodoDa, Integer periodoA, String keyTempo, String dataInizioValidita, String dataFineValidita, String dataInizioProtocollazione, String dataFineProtocollazione, String isSimplified, Multimap<String, String> mapDocumentoEnte, String codiceProcesso, String username) throws ApplicationException, DaoException {
		try {
			SimpleJdbcCall simpleJdbcCall = new SimpleJdbcCall(dataSource);
			simpleJdbcCall
				.withProcedureName(PianoOrganizzativoProcedure.PROCEDURE_CREA_PIANO_ORGANIZZATIVO)
				.declareParameters(
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_SCELTA, OracleTypes.INTEGER),
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_PERIODO_DA, OracleTypes.INTEGER),
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_PERIODO_A, OracleTypes.INTEGER),
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_TEMPO_KEY, OracleTypes.VARCHAR),
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_DATA_INIZIO_VALIDITA, OracleTypes.VARCHAR),
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_DATA_FINE_VALIDITA, OracleTypes.VARCHAR),
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_DATA_INIZIO_PROTOCOLLAZIONE, OracleTypes.VARCHAR),
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_DATA_FINE_PROTOCOLLAZIONE, OracleTypes.VARCHAR),
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_IS_SEMPLIFICATO, OracleTypes.VARCHAR),
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_DOCUMENTI_ENTI, Types.ARRAY, ModelConstants.TYPE_DOCUMENTI_ENTI),
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_UUID, OracleTypes.VARCHAR),
					new SqlParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_USERNAME, OracleTypes.VARCHAR),
					new SqlOutParameter(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_RESULT_VALUE, OracleTypes.BIGINT)
				)
				.withoutProcedureColumnMetaDataAccess();

			MapSqlParameterSource sqlParameterSource = new MapSqlParameterSource();
			sqlParameterSource
				.addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_SCELTA, scelta)
				.addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_PERIODO_DA, periodoDa)
				.addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_PERIODO_A, periodoA)
				.addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_TEMPO_KEY, keyTempo)
				.addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_DATA_INIZIO_VALIDITA, dataInizioValidita)
				.addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_DATA_FINE_VALIDITA, dataFineValidita)
				.addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_DATA_INIZIO_PROTOCOLLAZIONE, dataInizioProtocollazione)
				.addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_DATA_FINE_PROTOCOLLAZIONE, dataFineProtocollazione)
				.addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_IS_SEMPLIFICATO, isSimplified)
				.addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_DOCUMENTI_ENTI, new AbstractSqlTypeValue() {
				
                @Override
                protected Object createTypeValue(Connection connection, int sqlType, String typeName) throws SQLException {
                    OracleConnection oracleConnection = connection.unwrap(OracleConnection.class);

                    List<Struct> listDocumentoEnte = new ArrayList<>();
                    CollectionUtils.forAllDo(mapDocumentoEnte.entries(), new Closure() {
                        @Override
                        public void execute(Object input) {
                            Map.Entry<?, ?> documentoEnte = (Map.Entry<?, ?>) input;

                            String keyDocumento = (String) documentoEnte.getKey();
                            String keyEnte = (String) documentoEnte.getValue();

                            try {
                                listDocumentoEnte.add(oracleConnection.createStruct(ModelConstants.TYPE_DOCUMENTO_ENTE, new Object[] {keyDocumento, keyEnte}));
                            } catch (Exception exception) {
                                logger.warn("Non è stato possibile aggiungere il documento " + keyDocumento + " e l'ente " + keyEnte);
                            }
                        }
                    });

                    Object[] arrayDocumentoEnte = new Object[mapDocumentoEnte.size()];
                    listDocumentoEnte.toArray(arrayDocumentoEnte);

                    return oracleConnection.createOracleArray(ModelConstants.TYPE_DOCUMENTI_ENTI, arrayDocumentoEnte);
                }
            })
            .addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_UUID, codiceProcesso)
            .addValue(it.ariaspa.poas.model.generals.procedures.parameters.PianoOrganizzativoParameter.PROCEDURE_PARAMETER_USERNAME, username);

        Long result = simpleJdbcCall.executeObject(Long.class, sqlParameterSource);
        logger.info("La procedura di creazione nuovo piano organizzativo ha restituito il codice: " + result);
		return result;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void modify(PianoOrganizzativo pianoOrganizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			pianoOrganizzativo = (PianoOrganizzativo) session.merge(pianoOrganizzativo);

			session.saveOrUpdate(pianoOrganizzativo);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void delete(PianoOrganizzativo pianoOrganizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.remove(pianoOrganizzativo);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}