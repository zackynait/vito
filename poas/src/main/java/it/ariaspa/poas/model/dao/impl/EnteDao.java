package it.ariaspa.poas.model.dao.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.persistence.criteria.SetJoin;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.model.dao.IEnteDao;
import it.ariaspa.poas.model.entities.Direzione;
import it.ariaspa.poas.model.entities.DirezioneTipologiaEnte;
import it.ariaspa.poas.model.entities.Ente;
import it.ariaspa.poas.model.entities.RilevazionePianoOrganizzativo;
import it.ariaspa.poas.model.entities.Tempo;
import it.ariaspa.poas.model.entities.TipologiaEnte;
import it.ariaspa.poas.model.generals.fields.DirezioneField;
import it.ariaspa.poas.model.generals.fields.DirezioneTipologiaEnteField;
import it.ariaspa.poas.model.generals.fields.DirezioneTipologiaEntePKField;
import it.ariaspa.poas.model.generals.fields.EnteField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.RilevazioneField;
import it.ariaspa.poas.model.generals.fields.RilevazionePianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.TempoField;
import it.ariaspa.poas.model.generals.fields.TipologiaEnteField;
import it.ariaspa.poas.model.generals.queries.EnteSql;
import it.ariaspa.poas.model.generals.queries.parameters.EnteParameter;

@Repository
public class EnteDao extends GenericDao implements IEnteDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<Ente> getEnti() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Ente> criteriaQuery = criteriaBuilder.createQuery(Ente.class);

			Root<Ente> root_Ente = criteriaQuery.from(Ente.class);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_Ente.get(EnteField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<Ente> getEntiValidiByCriteria(Integer periodoDa, Integer periodoA) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Ente> criteriaQuery = criteriaBuilder.createQuery(Ente.class);

			Root<Ente> root_Ente = criteriaQuery.from(Ente.class);
			criteriaQuery.where(
				criteriaBuilder.between(
					criteriaBuilder.literal(new GregorianCalendar(periodoDa, 11, 31).getTime()),
					criteriaBuilder.function("TRUNC", Date.class, root_Ente.get(EnteField.FIELD_DATA_INIZIO_VALIDITA)),
					criteriaBuilder.function("TRUNC", Date.class, root_Ente.get(EnteField.FIELD_DATA_FINE_VALIDITA))
				),
				criteriaBuilder.between(
					criteriaBuilder.literal(new GregorianCalendar(periodoA, 11, 31).getTime()),
					criteriaBuilder.function("TRUNC", Date.class, root_Ente.get(EnteField.FIELD_DATA_INIZIO_VALIDITA)),
					criteriaBuilder.function("TRUNC", Date.class, root_Ente.get(EnteField.FIELD_DATA_FINE_VALIDITA))
				)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_Ente.get(EnteField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<Ente> getEntiValidiByCriteria(String keyTempo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			
			CriteriaQuery<Tempo> criteriaQuery_Tempo = criteriaBuilder.createQuery(Tempo.class);
			Root<Tempo> root_Tempo = criteriaQuery_Tempo.from(Tempo.class);
			criteriaQuery_Tempo.where(
				criteriaBuilder.equal(root_Tempo.get(TempoField.FIELD_KEY), keyTempo)
			);
			
			Tempo tempo = session.createQuery(criteriaQuery_Tempo).getSingleResult();
			
			Set<Ente> result = new LinkedHashSet<>();
			if (Objects.nonNull(tempo)) {
				Integer periodoDa = tempo.getPeriodoDa();
				Integer periodoA = tempo.getPeriodoA();
				
				CriteriaQuery<Ente> criteriaQuery_Ente = criteriaBuilder.createQuery(Ente.class);
				Root<Ente> root_Ente = criteriaQuery_Ente.from(Ente.class);
				criteriaQuery_Ente.where(
					criteriaBuilder.between(
						criteriaBuilder.literal(new GregorianCalendar(periodoDa, 11, 31).getTime()),
						criteriaBuilder.function("TRUNC", Date.class, root_Ente.get(EnteField.FIELD_DATA_INIZIO_VALIDITA)),
						criteriaBuilder.function("TRUNC", Date.class, root_Ente.get(EnteField.FIELD_DATA_FINE_VALIDITA))
					),
					criteriaBuilder.between(
						criteriaBuilder.literal(new GregorianCalendar(periodoA, 11, 31).getTime()),
						criteriaBuilder.function("TRUNC", Date.class, root_Ente.get(EnteField.FIELD_DATA_INIZIO_VALIDITA)),
						criteriaBuilder.function("TRUNC", Date.class, root_Ente.get(EnteField.FIELD_DATA_FINE_VALIDITA))
					)
				);
				criteriaQuery_Ente.orderBy(
					criteriaBuilder.asc(root_Ente.get(EnteField.FIELD_CODICE))
				);
	
				result.addAll(session.createQuery(criteriaQuery_Ente).getResultList());
			}
			
			return result;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<Ente> getEntiAssociatiByCriteria(String keyDirezione, String flagReale) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Ente> criteriaQuery = criteriaBuilder.createQuery(Ente.class);

			Root<DirezioneTipologiaEnte> root_DirezioneTipologiaEnte = criteriaQuery.from(DirezioneTipologiaEnte.class);
			Join<DirezioneTipologiaEnte, Direzione> root_DirezioneTipologiaEnte_Direzione = root_DirezioneTipologiaEnte.join(DirezioneTipologiaEnteField.FIELD_DIREZIONE_TIPOLOGIA_ENTE_PK).join(DirezioneTipologiaEntePKField.FIELD_DIREZIONE, JoinType.INNER);
			Join<Direzione, TipologiaEnte> root_Direzione_TipologiaEnte = root_DirezioneTipologiaEnte.join(DirezioneTipologiaEnteField.FIELD_DIREZIONE_TIPOLOGIA_ENTE_PK).join(DirezioneTipologiaEntePKField.FIELD_TIPOLOGIA_ENTE, JoinType.INNER);
			SetJoin<TipologiaEnte, Ente> root_TipologiaEnte_Ente = root_Direzione_TipologiaEnte.joinSet(TipologiaEnteField.FIELD_ENTI, JoinType.INNER);

			criteriaQuery.select(root_TipologiaEnte_Ente);
			criteriaQuery.where(
				criteriaBuilder.equal(root_TipologiaEnte_Ente.get(EnteField.FIELD_FLAG_ENTE_REALE), flagReale),
				criteriaBuilder.equal(root_DirezioneTipologiaEnte_Direzione.get(DirezioneField.FIELD_KEY), keyDirezione)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_TipologiaEnte_Ente.get(EnteField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<Ente> getEntiByCriteria(String keyTipologiaEnte) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Ente> criteriaQuery = criteriaBuilder.createQuery(Ente.class);

			Root<Ente> root_Ente = criteriaQuery.from(Ente.class);

			List<Predicate> predicates = new ArrayList<>();
			predicates.add(criteriaBuilder.equal(root_Ente.get(EnteField.FIELD_FLAG_ENTE_REALE), GenericConstants.FLAG_Y));
			predicates.add(criteriaBuilder.equal(root_Ente.get(EnteField.FIELD_FLAG_ENTE_LOMBARDO), GenericConstants.FLAG_Y));
			if (StringUtils.isNotEmpty(keyTipologiaEnte) && !StringUtils.equals(keyTipologiaEnte, environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_VALUE_RL)))
				predicates.add(criteriaBuilder.equal(root_Ente.get(EnteField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_KEY), keyTipologiaEnte));
			predicates.add(
				criteriaBuilder.between(
					criteriaBuilder.literal(new Timestamp(System.currentTimeMillis())),
					criteriaBuilder.function("TRUNC", Date.class, root_Ente.get(EnteField.FIELD_DATA_INIZIO_VALIDITA)),
					criteriaBuilder.function("TRUNC", Date.class, root_Ente.get(EnteField.FIELD_DATA_FINE_VALIDITA))
				)
			);

			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_Ente.get(EnteField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public Set<Ente> getEntiByCriteria(String keyStatoIniziale, String keyTipologiaEnte) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			Query query = session.createNativeQuery(EnteSql.SQL_QUERY_ULTIMO_PIANO_ORGANIZZATIVO_BY_CRITERIA, Ente.class);
			query.setParameter(EnteParameter.PARAMETER_KEY_STATO_INIZIALE, keyStatoIniziale);
			query.setParameter(EnteParameter.PARAMETER_KEY_TIPOLOGIA_ENTE, keyTipologiaEnte);

			return new LinkedHashSet<>(query.getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<Ente> getRilevazioniEntiByCriteria(String keyTempo, String keyRilevazione, String keyTipologiaEnte) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Ente> criteriaQuery = criteriaBuilder.createQuery(Ente.class);

			Root<RilevazionePianoOrganizzativo> root_RilevazionePianoOrganizzativo = criteriaQuery.from(RilevazionePianoOrganizzativo.class);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(keyTempo) && !StringUtils.equals(keyTempo, environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_VALUE_VALID_LAST_POAS)))
				predicates.add(criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_TEMPO).get(TempoField.FIELD_KEY), keyTempo));
			predicates.add(criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_RILEVAZIONE).get(RilevazioneField.FIELD_KEY), keyRilevazione));
			if (StringUtils.isNotEmpty(keyTipologiaEnte) && !StringUtils.equals(keyTipologiaEnte, environment.getProperty(PropertyConstants.PROPERTY_LABEL_OPTION_VALUE_RL)))
				predicates.add(criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_KEY), keyTipologiaEnte));
			predicates.add(criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_FLAG_ENTE_REALE), GenericConstants.FLAG_Y));
			predicates.add(criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_FLAG_ENTE_LOMBARDO), GenericConstants.FLAG_Y));

			criteriaQuery.select(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_ENTE));
			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Ente getEnteByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Ente> criteriaQuery = criteriaBuilder.createQuery(Ente.class);

			Root<Ente> root_Ente = criteriaQuery.from(Ente.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Ente.get(EnteField.FIELD_KEY), key)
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
	public Ente getEnteValidoByCodice(String codiceEnte) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Ente> criteriaQuery = criteriaBuilder.createQuery(Ente.class);

			Root<Ente> root_Ente = criteriaQuery.from(Ente.class);
			criteriaQuery.where(
				criteriaBuilder.between(
					criteriaBuilder.literal(new GregorianCalendar().getTime()),
					criteriaBuilder.function("TRUNC", Date.class, root_Ente.get(EnteField.FIELD_DATA_INIZIO_VALIDITA)),
					criteriaBuilder.function("TRUNC", Date.class, root_Ente.get(EnteField.FIELD_DATA_FINE_VALIDITA))
				),
				criteriaBuilder.equal(root_Ente.get(EnteField.FIELD_CODICE), codiceEnte)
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