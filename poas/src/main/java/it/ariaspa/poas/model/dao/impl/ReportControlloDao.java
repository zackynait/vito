package it.ariaspa.poas.model.dao.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaDelete;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.persistence.criteria.Subquery;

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
import it.ariaspa.poas.model.dao.IReportControlloDao;
import it.ariaspa.poas.model.entities.PianoOrganizzativo;
import it.ariaspa.poas.model.entities.ReportControllo;
import it.ariaspa.poas.model.generals.fields.ControlloField;
import it.ariaspa.poas.model.generals.fields.EsitoField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.ReportControlloField;
import it.ariaspa.poas.model.generals.queries.ReportControlloSql;
import it.ariaspa.poas.model.generals.queries.parameters.ReportControlloParameter;

@Repository
public class ReportControlloDao extends GenericDao implements IReportControlloDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Long getReportControlliNonGiustificatiCount(String keyPianoOrganizzativo, String codiceProcesso) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<ReportControllo> root_ReportControllo = criteriaQuery.from(ReportControllo.class);
			criteriaQuery.select(criteriaBuilder.count(root_ReportControllo));
			criteriaQuery.where(
				criteriaBuilder.equal(root_ReportControllo.get(ReportControlloField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo),
				criteriaBuilder.equal(root_ReportControllo.get(ReportControlloField.FIELD_CODICE_PROCESSO), codiceProcesso),
				criteriaBuilder.equal(root_ReportControllo.get(ReportControlloField.FIELD_ESITO).get(EsitoField.FIELD_PRIORITA), 2),
				criteriaBuilder.isNull(root_ReportControllo.get(ReportControlloField.FIELD_DESCRIZIONE_GIUSTIFICAZIONE))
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
	public Long getReportControlliDaGiustificareByFilterCount(String keyPianoOrganizzativo, String codiceProcesso, String codiceFilter, String descrizioneFilter) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<ReportControllo> root_ReportControllo = criteriaQuery.from(ReportControllo.class);
			
			List<Predicate> predicates = new ArrayList<>();
			predicates.add(criteriaBuilder.equal(root_ReportControllo.get(ReportControlloField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo));
			predicates.add(criteriaBuilder.equal(root_ReportControllo.get(ReportControlloField.FIELD_CODICE_PROCESSO), codiceProcesso));
			predicates.add(criteriaBuilder.in(root_ReportControllo.get(ReportControlloField.FIELD_ESITO).get(EsitoField.FIELD_PRIORITA)).value(Arrays.asList(new Integer[] {-1, 1, 2})));
			if (StringUtils.isNotEmpty(codiceFilter)) predicates.add(criteriaBuilder.like(root_ReportControllo.get(ReportControlloField.FIELD_CONTROLLO).get(ControlloField.FIELD_CODICE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(codiceFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(descrizioneFilter)) predicates.add(criteriaBuilder.like(criteriaBuilder.upper(root_ReportControllo.get(ReportControlloField.FIELD_CONTROLLO).get(ControlloField.FIELD_DESCRIZIONE)), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(descrizioneFilter), GenericConstants.FLAG_PERCENTAGE)));
			
			criteriaQuery.select(criteriaBuilder.count(root_ReportControllo));
			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));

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
	public Set<ReportControllo> getReportControlliDaGiustificareByFilter(String keyPianoOrganizzativo, String codiceProcesso, String codiceFilter, String descrizioneFilter, Long currentPage) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<ReportControllo> criteriaQuery = criteriaBuilder.createQuery(ReportControllo.class);

			Root<ReportControllo> root_ReportControllo = criteriaQuery.from(ReportControllo.class);
			
			List<Predicate> predicates = new ArrayList<>();
			predicates.add(criteriaBuilder.equal(root_ReportControllo.get(ReportControlloField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo));
			predicates.add(criteriaBuilder.equal(root_ReportControllo.get(ReportControlloField.FIELD_CODICE_PROCESSO), codiceProcesso));
			predicates.add(criteriaBuilder.in(root_ReportControllo.get(ReportControlloField.FIELD_ESITO).get(EsitoField.FIELD_PRIORITA)).value(Arrays.asList(new Integer[] {-1, 1, 2})));
			if (StringUtils.isNotEmpty(codiceFilter)) predicates.add(criteriaBuilder.like(root_ReportControllo.get(ReportControlloField.FIELD_CONTROLLO).get(ControlloField.FIELD_CODICE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(codiceFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(descrizioneFilter)) predicates.add(criteriaBuilder.like(criteriaBuilder.upper(root_ReportControllo.get(ReportControlloField.FIELD_CONTROLLO).get(ControlloField.FIELD_DESCRIZIONE)), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(descrizioneFilter), GenericConstants.FLAG_PERCENTAGE)));
			
			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_ReportControllo.get(ReportControlloField.FIELD_CONTROLLO).get(ControlloField.FIELD_CODICE)),
				criteriaBuilder.asc(root_ReportControllo.get(ReportControlloField.FIELD_CODICE_GIUSTIFICAZIONE))
			);

			TypedQuery<ReportControllo> typedQuery = session.createQuery(criteriaQuery);
			typedQuery.setFirstResult((currentPage.intValue()-1)*Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)).intValue());
			typedQuery.setMaxResults(Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)));

			return new LinkedHashSet<>(typedQuery.getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<ReportControllo> getReportControlliByFilter(String keyPianoOrganizzativo, String codiceProcesso, String codiceControlloFilter, String descrizioneControlloFilter) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<ReportControllo> criteriaQuery = criteriaBuilder.createQuery(ReportControllo.class);

			Root<ReportControllo> root_ReportControllo = criteriaQuery.from(ReportControllo.class);
			
			List<Predicate> predicates = new ArrayList<>();
			predicates.add(criteriaBuilder.equal(root_ReportControllo.get(ReportControlloField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo));
			predicates.add(criteriaBuilder.equal(root_ReportControllo.get(ReportControlloField.FIELD_CODICE_PROCESSO), codiceProcesso));
			predicates.add(criteriaBuilder.in(root_ReportControllo.get(ReportControlloField.FIELD_ESITO).get(EsitoField.FIELD_PRIORITA)).value(Arrays.asList(new Integer[] {-1, 1, 2, 3})));
			if (StringUtils.isNotEmpty(codiceControlloFilter)) predicates.add(criteriaBuilder.like(root_ReportControllo.get(ReportControlloField.FIELD_CONTROLLO).get(ControlloField.FIELD_CODICE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(codiceControlloFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(descrizioneControlloFilter)) predicates.add(criteriaBuilder.like(root_ReportControllo.get(ReportControlloField.FIELD_CONTROLLO).get(ControlloField.FIELD_DESCRIZIONE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(descrizioneControlloFilter), GenericConstants.FLAG_PERCENTAGE)));
			
			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_ReportControllo.get(ReportControlloField.FIELD_CONTROLLO).get(ControlloField.FIELD_CODICE)),
				criteriaBuilder.asc(root_ReportControllo.get(ReportControlloField.FIELD_CODICE_GIUSTIFICAZIONE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public ReportControllo getReportControlloByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<ReportControllo> criteriaQuery = criteriaBuilder.createQuery(ReportControllo.class);

			Root<ReportControllo> root_ReportControllo = criteriaQuery.from(ReportControllo.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_ReportControllo.get(ReportControlloField.FIELD_KEY), key),
				criteriaBuilder.in(root_ReportControllo.get(ReportControlloField.FIELD_ESITO).get(EsitoField.FIELD_PRIORITA)).value(Arrays.asList(new Integer[] {-1, 1, 2}))
			);

			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void updateGiustificazione(ReportControllo reportControllo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.saveOrUpdate(reportControllo);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void updateStatoByFilter(String keyPianoOrganizzativo, String codiceProcesso, String username) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			Query query = session.createNativeQuery(ReportControlloSql.SQL_UPDATE_STATO);
			query.setParameter(ReportControlloParameter.PARAMETER_CODICE_PROCESSO_NEW, UUID.randomUUID().toString());
			query.setParameter(ReportControlloParameter.PARAMETER_USERNAME, username);
			query.setParameter(ReportControlloParameter.PARAMETER_KEY_PIANO_ORGANIZZATIVO, keyPianoOrganizzativo);
			query.setParameter(ReportControlloParameter.PARAMETER_CODICE_PROCESSO, codiceProcesso);
			query.executeUpdate();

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
			CriteriaDelete<ReportControllo> criteriaDelete = criteriaBuilder.createCriteriaDelete(ReportControllo.class);

			Root<ReportControllo> root_ReportControllo = criteriaDelete.from(ReportControllo.class);

			Subquery<String> subQuery_PianoOrganizzativo = criteriaDelete.subquery(String.class);
			Root<PianoOrganizzativo> root_PianoOrganizzativo = subQuery_PianoOrganizzativo.from(PianoOrganizzativo.class);

			subQuery_PianoOrganizzativo.select(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_KEY));
			subQuery_PianoOrganizzativo.where(
				criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo),
				criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_KEY), root_ReportControllo.get(ReportControlloField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY))
			);

			criteriaDelete.where(
				criteriaBuilder.exists(subQuery_PianoOrganizzativo)
			);

			session.createQuery(criteriaDelete).executeUpdate();
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}