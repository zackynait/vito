package it.ariaspa.poas.model.dao.impl;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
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
import it.ariaspa.poas.model.dao.IMonitoraggioProtocolloViewDao;
import it.ariaspa.poas.model.entities.MonitoraggioControlloView;
import it.ariaspa.poas.model.entities.MonitoraggioProtocolloView;
import it.ariaspa.poas.model.entities.PianoOrganizzativo;
import it.ariaspa.poas.model.generals.fields.EnteField;
import it.ariaspa.poas.model.generals.fields.MonitoraggioControlloViewField;
import it.ariaspa.poas.model.generals.fields.MonitoraggioProtocolloViewField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.StatoControlloField;
import it.ariaspa.poas.model.generals.fields.StatoField;
import it.ariaspa.poas.model.generals.fields.TempoField;
import it.ariaspa.poas.model.generals.fields.TipologiaEnteField;
import it.ariaspa.poas.model.generals.fields.VersioneField;

@Repository
public class MonitoraggioProtocolloViewDao extends GenericDao implements IMonitoraggioProtocolloViewDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Long getMonitoraggioProtocolliByFiltriCount(String keyTempoFilter, String keyVersioneFilter, String keyTipologiaEnteFilter, String keyEnteFilter, String keyStatoFilter, String keyStatoControlloFilter) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<MonitoraggioProtocolloView> root_MonitoraggioProtocolloView = criteriaQuery.from(MonitoraggioProtocolloView.class);
			Join<MonitoraggioProtocolloView, PianoOrganizzativo> root_PianoOrganizzativo = root_MonitoraggioProtocolloView.join(MonitoraggioProtocolloViewField.FIELD_PIANO_ORGANIZZATIVO, JoinType.INNER);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(keyTempoFilter))
				predicates.add(criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_TEMPO).get(TempoField.FIELD_KEY), keyTempoFilter));
			if (StringUtils.isNotEmpty(keyVersioneFilter))
				predicates.add(criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_VERSIONE).get(VersioneField.FIELD_KEY), keyVersioneFilter));
			if (StringUtils.isNotEmpty(keyTipologiaEnteFilter))
				predicates.add(criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_KEY), keyTipologiaEnteFilter));
			if (StringUtils.isNotEmpty(keyEnteFilter))
				predicates.add(criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnteFilter));
			if (StringUtils.isNotEmpty(keyStatoFilter))
				predicates.add(criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_STATO).get(StatoField.FIELD_KEY), keyStatoFilter));
			if (StringUtils.isNotEmpty(keyStatoControlloFilter)) {
				Subquery<String> subQuery_MonitoraggioControlloView = criteriaQuery.subquery(String.class);
				
				Root<MonitoraggioControlloView> root_MonitoraggioControlloView = subQuery_MonitoraggioControlloView.from(MonitoraggioControlloView.class);
				subQuery_MonitoraggioControlloView.select(root_MonitoraggioControlloView.get(MonitoraggioControlloViewField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY)).distinct(true);
				subQuery_MonitoraggioControlloView.where(
					criteriaBuilder.equal(root_MonitoraggioControlloView.get(MonitoraggioControlloViewField.FIELD_FLAG_ULTIMO_CONTROLLO), GenericConstants.FLAG_Y),
					criteriaBuilder.equal(root_MonitoraggioControlloView.get(MonitoraggioControlloViewField.FIELD_STATO_CONTROLLO).get(StatoControlloField.FIELD_KEY), keyStatoControlloFilter)
				);
				
				predicates.add(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_KEY).in(subQuery_MonitoraggioControlloView));
			}

			criteriaQuery.select(criteriaBuilder.count(root_MonitoraggioProtocolloView));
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
	public Set<MonitoraggioProtocolloView> getMonitoraggioProtocolliByFiltri(String keyTempoFilter, String keyVersioneFilter, String keyTipologiaEnteFilter, String keyEnteFilter, String keyStatoFilter, String keyStatoControlloFilter, Long currentPage) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<MonitoraggioProtocolloView> criteriaQuery = criteriaBuilder.createQuery(MonitoraggioProtocolloView.class);

			Root<MonitoraggioProtocolloView> root_MonitoraggioProtocolloView = criteriaQuery.from(MonitoraggioProtocolloView.class);
			Join<MonitoraggioProtocolloView, PianoOrganizzativo> root_PianoOrganizzativo = root_MonitoraggioProtocolloView.join(MonitoraggioProtocolloViewField.FIELD_PIANO_ORGANIZZATIVO, JoinType.INNER);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(keyTempoFilter))
				predicates.add(criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_TEMPO).get(TempoField.FIELD_KEY), keyTempoFilter));
			if (StringUtils.isNotEmpty(keyVersioneFilter))
				predicates.add(criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_VERSIONE).get(VersioneField.FIELD_KEY), keyVersioneFilter));
			if (StringUtils.isNotEmpty(keyTipologiaEnteFilter))
				predicates.add(criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_KEY), keyTipologiaEnteFilter));
			if (StringUtils.isNotEmpty(keyEnteFilter))
				predicates.add(criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnteFilter));
			if (StringUtils.isNotEmpty(keyStatoFilter))
				predicates.add(criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_STATO).get(StatoField.FIELD_KEY), keyStatoFilter));
			if (StringUtils.isNotEmpty(keyStatoControlloFilter)) {
				Subquery<String> subQuery_MonitoraggioControlloView = criteriaQuery.subquery(String.class);
				
				Root<MonitoraggioControlloView> root_MonitoraggioControlloView = subQuery_MonitoraggioControlloView.from(MonitoraggioControlloView.class);
				subQuery_MonitoraggioControlloView.select(root_MonitoraggioControlloView.get(MonitoraggioControlloViewField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY)).distinct(true);
				subQuery_MonitoraggioControlloView.where(
					criteriaBuilder.equal(root_MonitoraggioControlloView.get(MonitoraggioControlloViewField.FIELD_FLAG_ULTIMO_CONTROLLO), GenericConstants.FLAG_Y),
					criteriaBuilder.equal(root_MonitoraggioControlloView.get(MonitoraggioControlloViewField.FIELD_STATO_CONTROLLO).get(StatoControlloField.FIELD_KEY), keyStatoControlloFilter)
				);
				
				predicates.add(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_KEY).in(subQuery_MonitoraggioControlloView));
			}

			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.asc(
					criteriaBuilder.selectCase()
						.when(criteriaBuilder.equal(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_FLAG_ENTE_REALE), GenericConstants.FLAG_Y), 0)
						.otherwise(1)
				),
				criteriaBuilder.asc(root_MonitoraggioProtocolloView.get(MonitoraggioProtocolloViewField.FIELD_ORDINE)),
				criteriaBuilder.desc(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_TEMPO).get(TempoField.FIELD_PERIODO_DA)),
				criteriaBuilder.asc(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_CODICE)),
				criteriaBuilder.asc(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_CODICE))
			);

			TypedQuery<MonitoraggioProtocolloView> typedQuery = session.createQuery(criteriaQuery);
			typedQuery.setFirstResult((currentPage.intValue()-1)*Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)).intValue());
			typedQuery.setMaxResults(Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)));

			return new LinkedHashSet<>(typedQuery.getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}